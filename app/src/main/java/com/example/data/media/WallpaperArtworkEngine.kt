package com.example.data.media

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.BlurMaskFilter
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.SweepGradient
import android.util.LruCache
import com.example.data.model.ArtworkStyle
import com.example.data.model.WallpaperItem
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin
import kotlin.random.Random

/**
 * Deterministic offline HD+/4K wallpaper synthesizer with an in-memory LRU cache
 * for silky 60fps grid scrolling and crisp high-resolution exports.
 */
object WallpaperArtworkEngine {

    private val maxMemoryKb = (Runtime.getRuntime().maxMemory() / 1024L).toInt()
    private val cacheSizeKb = (maxMemoryKb / 8).coerceIn(8 * 1024, 32 * 1024)

    private val bitmapCache = object : LruCache<String, Bitmap>(cacheSizeKb) {
        override fun sizeOf(key: String, value: Bitmap): Int = value.byteCount / 1024
    }

    fun getCachedThumbnail(item: WallpaperItem, width: Int, height: Int): Bitmap? =
        bitmapCache.get("${item.id}_${width}x${height}")

    fun renderWallpaper(
        context: Context,
        item: WallpaperItem,
        width: Int,
        height: Int,
        useCache: Boolean = true,
    ): Bitmap {
        val key = "${item.id}_${width}x${height}"
        if (useCache) {
            bitmapCache.get(key)?.let { if (!it.isRecycled) return it }
        }

        val bitmap = if (item.bundledDrawableRes != null) {
            decodeCenterCropDrawable(context, item.bundledDrawableRes, width, height)
        } else {
            synthesizeArtwork(item, width, height)
        }

        if (useCache && width <= 1080) {
            bitmapCache.put(key, bitmap)
        }
        return bitmap
    }

    fun clearCache() {
        bitmapCache.evictAll()
    }

    private fun decodeCenterCropDrawable(
        context: Context,
        resId: Int,
        targetW: Int,
        targetH: Int,
    ): Bitmap {
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeResource(context.resources, resId, bounds)
        var sample = 1
        while (bounds.outWidth / sample >= targetW * 2 && bounds.outHeight / sample >= targetH * 2) {
            sample *= 2
        }
        val opts = BitmapFactory.Options().apply {
            inSampleSize = sample
            inPreferredConfig = Bitmap.Config.ARGB_8888
        }
        val decoded = BitmapFactory.decodeResource(context.resources, resId, opts)
            ?: return Bitmap.createBitmap(targetW, targetH, Bitmap.Config.ARGB_8888)

        val out = Bitmap.createBitmap(targetW, targetH, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(out)
        val scale = maxOf(
            targetW.toFloat() / decoded.width.toFloat(),
            targetH.toFloat() / decoded.height.toFloat(),
        )
        val dx = (targetW - decoded.width * scale) / 2f
        val dy = (targetH - decoded.height * scale) / 2f
        val matrix = Matrix().apply {
            postScale(scale, scale)
            postTranslate(dx, dy)
        }
        val paint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
        canvas.drawBitmap(decoded, matrix, paint)
        if (decoded !== out) decoded.recycle()
        return out
    }

    private fun synthesizeArtwork(item: WallpaperItem, w: Int, h: Int): Bitmap {
        val bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        val rng = Random(item.seed)

        val base = item.baseColor.toInt()
        val mid = item.midColor.toInt()
        val accent = item.accentColor.toInt()
        val highlight = item.highlightColor.toInt()

        // Atmospheric backdrop gradient
        val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = if (item.isAmoledTrueBlack) {
                LinearGradient(0f, 0f, 0f, h.toFloat(), Color.BLACK, Color.BLACK, Shader.TileMode.CLAMP)
            } else {
                LinearGradient(
                    rng.nextFloat() * w * 0.4f,
                    0f,
                    w * (0.6f + rng.nextFloat() * 0.4f),
                    h.toFloat(),
                    intArrayOf(base, mid, base),
                    floatArrayOf(0f, 0.45f + rng.nextFloat() * 0.2f, 1f),
                    Shader.TileMode.CLAMP,
                )
            }
        }
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), bgPaint)

        when (item.style) {
            ArtworkStyle.ALPINE_HORIZON -> drawAlpineHorizon(canvas, w, h, rng, base, mid, accent, highlight)
            ArtworkStyle.OCEAN_AURORA -> drawOceanAurora(canvas, w, h, rng, base, mid, accent, highlight)
            ArtworkStyle.DESERT_DUNES -> drawDesertDunes(canvas, w, h, rng, base, mid, accent, highlight)
            ArtworkStyle.FOREST_MIST -> drawForestMist(canvas, w, h, rng, base, mid, accent, highlight)
            ArtworkStyle.HYPER_SPEED -> drawHyperSpeed(canvas, w, h, rng, base, mid, accent, highlight)
            ArtworkStyle.CARBON_AERO -> drawCarbonAero(canvas, w, h, rng, base, mid, accent, highlight)
            ArtworkStyle.TUNNEL_WARP -> drawTunnelWarp(canvas, w, h, rng, base, mid, accent, highlight)
            ArtworkStyle.OBSIDIAN_MARBLE -> drawObsidianMarble(canvas, w, h, rng, base, mid, accent, highlight)
            ArtworkStyle.FACET_LUXURY -> drawFacetLuxury(canvas, w, h, rng, base, mid, accent, highlight)
            ArtworkStyle.ROYAL_SILK -> drawRoyalSilk(canvas, w, h, rng, base, mid, accent, highlight)
            ArtworkStyle.CYBER_GRID -> drawCyberGrid(canvas, w, h, rng, base, mid, accent, highlight)
            ArtworkStyle.NEURAL_MESH -> drawNeuralMesh(canvas, w, h, rng, base, mid, accent, highlight)
            ArtworkStyle.FLUID_BLOOM -> drawFluidBloom(canvas, w, h, rng, base, mid, accent, highlight)
            ArtworkStyle.AMOLED_OPTIC -> drawAmoledOptic(canvas, w, h, rng, item.seed, accent, highlight)
        }

        // Subtle cinematic vignette on non-AMOLED art
        if (!item.isAmoledTrueBlack) {
            val vignette = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                shader = RadialGradient(
                    w * 0.5f,
                    h * 0.48f,
                    maxOf(w, h) * 0.72f,
                    intArrayOf(Color.TRANSPARENT, Color.argb(120, 0, 0, 0)),
                    floatArrayOf(0.55f, 1f),
                    Shader.TileMode.CLAMP,
                )
            }
            canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), vignette)
        }

        return bitmap
    }

    private fun drawStarfield(canvas: Canvas, w: Int, h: Int, rng: Random, count: Int, maxYFraction: Float) {
        val p = Paint(Paint.ANTI_ALIAS_FLAG)
        for (i in 0 until count) {
            val x = rng.nextFloat() * w
            val y = rng.nextFloat() * h * maxYFraction
            val r = (0.6f + rng.nextFloat() * 1.9f) * (w / 540f).coerceAtLeast(0.7f)
            val alpha = 70 + rng.nextInt(175)
            p.color = Color.argb(alpha, 220, 240, 255)
            canvas.drawCircle(x, y, r, p)
        }
    }

    private fun withAlpha(color: Int, alpha: Int): Int =
        Color.argb(alpha.coerceIn(0, 255), Color.red(color), Color.green(color), Color.blue(color))

    private fun blend(c1: Int, c2: Int, t: Float): Int {
        val f = t.coerceIn(0f, 1f)
        return Color.rgb(
            (Color.red(c1) + (Color.red(c2) - Color.red(c1)) * f).toInt(),
            (Color.green(c1) + (Color.green(c2) - Color.green(c1)) * f).toInt(),
            (Color.blue(c1) + (Color.blue(c2) - Color.blue(c1)) * f).toInt(),
        )
    }

    private fun drawAlpineHorizon(
        canvas: Canvas,
        w: Int,
        h: Int,
        rng: Random,
        base: Int,
        mid: Int,
        accent: Int,
        highlight: Int,
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val horizonY = hf * (0.58f + rng.nextFloat() * 0.08f)

        // Glowing horizon sky bloom
        val skyGlow = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = RadialGradient(
                wf * (0.28f + rng.nextFloat() * 0.44f),
                horizonY * 0.96f,
                wf * 0.85f,
                intArrayOf(withAlpha(highlight, 200), withAlpha(accent, 130), Color.TRANSPARENT),
                floatArrayOf(0f, 0.42f, 1f),
                Shader.TileMode.CLAMP,
            )
        }
        canvas.drawRect(0f, 0f, wf, horizonY * 1.1f, skyGlow)
        drawStarfield(canvas, w, h, rng, 95, 0.46f)

        // Layered mountain ridges
        val layers = 4
        for (layer in 0 until layers) {
            val progress = layer.toFloat() / (layers - 1)
            val baseHeight = horizonY - hf * (0.24f - progress * 0.16f)
            val path = Path().apply { moveTo(0f, horizonY) }
            val segments = 12 + layer * 4
            for (i in 0..segments) {
                val x = (i.toFloat() / segments) * wf
                val peak = sin(i * (1.2 + layer * 0.65) + rng.nextFloat() * 1.6).toFloat()
                val jitter = (rng.nextFloat() - 0.5f) * hf * (0.11f - progress * 0.05f)
                val y = (baseHeight + peak * hf * 0.06f + jitter).coerceIn(hf * 0.18f, horizonY - 8f)
                path.lineTo(x, y)
            }
            path.lineTo(wf, horizonY + 4f)
            path.close()

            val ridgeColor = blend(accent, base, 0.35f + progress * 0.58f)
            val ridgePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                shader = LinearGradient(
                    0f, baseHeight - hf * 0.09f, 0f, horizonY,
                    blend(ridgeColor, highlight, 0.25f * (1f - progress)),
                    blend(base, mid, 0.2f),
                    Shader.TileMode.CLAMP,
                )
            }
            canvas.drawPath(path, ridgePaint)

            // Mirror lake reflection below horizon
            if (layer == 1 || layer == 2) {
                canvas.save()
                canvas.scale(1f, -0.58f, wf / 2f, horizonY)
                ridgePaint.alpha = 115
                canvas.drawPath(path, ridgePaint)
                canvas.restore()
            }
        }

        // Reflective water veil
        val waterPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(
                0f, horizonY, 0f, hf,
                intArrayOf(withAlpha(accent, 110), withAlpha(mid, 180), base),
                floatArrayOf(0f, 0.35f, 1f),
                Shader.TileMode.CLAMP,
            )
        }
        canvas.drawRect(0f, horizonY, wf, hf, waterPaint)

        // Rippling horizon shimmer lines
        val ripplePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = withAlpha(highlight, 85)
            strokeCap = Paint.Cap.ROUND
        }
        for (i in 0 until 28) {
            val t = i / 28f
            val y = horizonY + t * t * (hf - horizonY) * 0.9f
            val halfSpan = wf * (0.08f + rng.nextFloat() * 0.24f)
            val cx = wf * (0.25f + rng.nextFloat() * 0.5f)
            ripplePaint.strokeWidth = (1.2f + t * 3.5f) * (w / 540f)
            ripplePaint.alpha = (110 * (1f - t * 0.7f)).toInt()
            canvas.drawLine(cx - halfSpan, y, cx + halfSpan, y, ripplePaint)
        }
    }

    private fun drawOceanAurora(
        canvas: Canvas,
        w: Int,
        h: Int,
        rng: Random,
        base: Int,
        mid: Int,
        accent: Int,
        highlight: Int,
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val horizonY = hf * 0.64f
        drawStarfield(canvas, w, h, rng, 110, 0.58f)

        // Sweeping aurora curtains
        val curtainCount = 4
        for (c in 0 until curtainCount) {
            val yStart = hf * (0.14f + c * 0.085f)
            val amp = hf * (0.055f + rng.nextFloat() * 0.045f)
            val freq = 1.6f + rng.nextFloat() * 1.4f
            val phase = rng.nextFloat() * PI.toFloat() * 2f
            val path = Path()
            path.moveTo(0f, yStart + sin(phase) * amp)
            val steps = 36
            for (i in 1..steps) {
                val tx = i.toFloat() / steps
                val y = yStart + sin(tx * freq * PI.toFloat() + phase) * amp
                path.lineTo(tx * wf, y)
            }
            for (i in steps downTo 0) {
                val tx = i.toFloat() / steps
                val y = yStart + sin(tx * freq * PI.toFloat() + phase) * amp + hf * (0.16f + rng.nextFloat() * 0.04f)
                path.lineTo(tx * wf, y)
            }
            path.close()

            val col = if (c % 2 == 0) accent else highlight
            val auroraPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                shader = LinearGradient(
                    0f, yStart - amp, 0f, yStart + hf * 0.22f,
                    intArrayOf(Color.TRANSPARENT, withAlpha(col, 140), withAlpha(accent, 45), Color.TRANSPARENT),
                    floatArrayOf(0f, 0.28f, 0.7f, 1f),
                    Shader.TileMode.CLAMP,
                )
            }
            canvas.drawPath(path, auroraPaint)
        }

        // Sea surface with aurora reflection
        val seaPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(
                0f, horizonY, 0f, hf,
                intArrayOf(withAlpha(accent, 115), mid, base),
                floatArrayOf(0f, 0.4f, 1f),
                Shader.TileMode.CLAMP,
            )
        }
        canvas.drawRect(0f, horizonY, wf, hf, seaPaint)

        // Coastal silhouette headland
        val cliff = Path().apply {
            moveTo(0f, horizonY + hf * 0.02f)
            lineTo(wf * 0.16f, horizonY - hf * 0.09f)
            lineTo(wf * 0.34f, horizonY - hf * 0.03f)
            lineTo(wf * 0.48f, horizonY + hf * 0.02f)
            lineTo(wf * 0.65f, horizonY - hf * 0.05f)
            lineTo(wf * 0.85f, horizonY - hf * 0.11f)
            lineTo(wf, horizonY - hf * 0.04f)
            lineTo(wf, horizonY + hf * 0.05f)
            lineTo(0f, horizonY + hf * 0.05f)
            close()
        }
        canvas.drawPath(cliff, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = withAlpha(base, 240) })

        val wavePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            strokeCap = Paint.Cap.ROUND
            color = withAlpha(highlight, 90)
        }
        for (i in 0 until 24) {
            val t = i / 24f
            val y = horizonY + t * (hf - horizonY) * 0.92f
            val x1 = rng.nextFloat() * wf * 0.6f
            val len = wf * (0.12f + rng.nextFloat() * 0.3f)
            wavePaint.strokeWidth = (1f + t * 2.6f) * (w / 540f)
            wavePaint.alpha = (95 * (1f - t * 0.6f)).toInt()
            canvas.drawLine(x1, y, x1 + len, y, wavePaint)
        }
    }

    private fun drawDesertDunes(
        canvas: Canvas,
        w: Int,
        h: Int,
        rng: Random,
        base: Int,
        mid: Int,
        accent: Int,
        highlight: Int,
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        drawStarfield(canvas, w, h, rng, 85, 0.48f)

        // Glowing celestial moon disc
        val moonX = wf * (0.28f + rng.nextFloat() * 0.44f)
        val moonY = hf * (0.22f + rng.nextFloat() * 0.08f)
        val moonR = wf * 0.085f
        val moonGlow = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = RadialGradient(
                moonX, moonY, moonR * 4.2f,
                intArrayOf(withAlpha(highlight, 120), withAlpha(accent, 45), Color.TRANSPARENT),
                floatArrayOf(0f, 0.45f, 1f),
                Shader.TileMode.CLAMP,
            )
        }
        canvas.drawCircle(moonX, moonY, moonR * 4.2f, moonGlow)
        canvas.drawCircle(moonX, moonY, moonR, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = withAlpha(highlight, 225) })

        // Layered sculptural S-curve dunes
        val duneCount = 6
        for (i in 0 until duneCount) {
            val t = i.toFloat() / (duneCount - 1)
            val yBase = hf * (0.42f + t * 0.46f)
            val leftY = yBase + (rng.nextFloat() - 0.5f) * hf * 0.09f
            val rightY = yBase + (rng.nextFloat() - 0.5f) * hf * 0.09f
            val c1y = yBase - hf * (0.06f + rng.nextFloat() * 0.07f)
            val c2y = yBase + hf * (0.04f + rng.nextFloat() * 0.05f)
            val path = Path().apply {
                moveTo(0f, leftY)
                cubicTo(wf * 0.34f, c1y, wf * 0.68f, c2y, wf, rightY)
                lineTo(wf, hf)
                lineTo(0f, hf)
                close()
            }
            val topColor = blend(highlight, accent, 0.5f + t * 0.35f)
            val dunePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                shader = LinearGradient(
                    0f, min(leftY, c1y), 0f, hf,
                    blend(topColor, base, 0.35f + t * 0.45f),
                    base,
                    Shader.TileMode.CLAMP,
                )
            }
            canvas.drawPath(path, dunePaint)

            // Crisp sunlit rim ridge
            val rimPath = Path().apply {
                moveTo(0f, leftY)
                cubicTo(wf * 0.34f, c1y, wf * 0.68f, c2y, wf, rightY)
            }
            canvas.drawPath(
                rimPath,
                Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    style = Paint.Style.STROKE
                    strokeWidth = (1.6f + t * 1.4f) * (w / 540f)
                    color = withAlpha(highlight, (165 - t * 65).toInt())
                },
            )
        }
    }

    private fun drawForestMist(
        canvas: Canvas,
        w: Int,
        h: Int,
        rng: Random,
        base: Int,
        mid: Int,
        accent: Int,
        highlight: Int,
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()

        // Volumetric moonbeam shafts
        val shaftX = wf * (0.3f + rng.nextFloat() * 0.4f)
        val glow = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = RadialGradient(
                shaftX, hf * 0.32f, wf * 0.95f,
                intArrayOf(withAlpha(highlight, 130), withAlpha(accent, 90), Color.TRANSPARENT),
                floatArrayOf(0f, 0.45f, 1f),
                Shader.TileMode.CLAMP,
            )
        }
        canvas.drawRect(0f, 0f, wf, hf, glow)

        val layers = 4
        for (layer in 0 until layers) {
            val t = layer.toFloat() / (layers - 1)
            val groundY = hf * (0.56f + t * 0.32f)
            val treeColor = blend(accent, base, 0.45f + t * 0.52f)
            val treePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = treeColor }

            // Ground slope
            canvas.drawRect(0f, groundY, wf, hf, treePaint)

            // Conifer silhouettes
            val count = 14 + layer * 2
            for (i in 0 until count) {
                val tx = (i / count.toFloat()) * wf + (rng.nextFloat() - 0.5f) * wf * 0.05f
                val th = hf * (0.14f + t * 0.1f + rng.nextFloat() * 0.09f)
                val tw = wf * (0.045f + t * 0.025f)
                val p = Path().apply {
                    moveTo(tx, groundY - th)
                    lineTo(tx - tw, groundY + 4f)
                    lineTo(tx + tw, groundY + 4f)
                    close()
                }
                canvas.drawPath(p, treePaint)
            }

            // Atmospheric mist band between layers
            val mistPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                shader = LinearGradient(
                    0f, groundY - hf * 0.14f, 0f, groundY + hf * 0.08f,
                    intArrayOf(Color.TRANSPARENT, withAlpha(highlight, (58 - t * 24).toInt()), Color.TRANSPARENT),
                    floatArrayOf(0f, 0.55f, 1f),
                    Shader.TileMode.CLAMP,
                )
            }
            canvas.drawRect(0f, groundY - hf * 0.14f, wf, groundY + hf * 0.08f, mistPaint)
        }

        // Glowing firefly motes
        val mote = Paint(Paint.ANTI_ALIAS_FLAG)
        for (i in 0 until 26) {
            val x = rng.nextFloat() * wf
            val y = hf * (0.35f + rng.nextFloat() * 0.52f)
            val r = (1.6f + rng.nextFloat() * 3.2f) * (w / 540f)
            mote.color = withAlpha(highlight, 55)
            canvas.drawCircle(x, y, r * 2.8f, mote)
            mote.color = withAlpha(highlight, 220)
            canvas.drawCircle(x, y, r, mote)
        }
    }

    private fun drawHyperSpeed(
        canvas: Canvas,
        w: Int,
        h: Int,
        rng: Random,
        base: Int,
        mid: Int,
        accent: Int,
        highlight: Int,
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val vanishX = wf * (0.45f + rng.nextFloat() * 0.1f)
        val vanishY = hf * 0.52f

        // Atmospheric horizon burst
        val burst = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = RadialGradient(
                vanishX, vanishY, wf * 0.9f,
                intArrayOf(withAlpha(highlight, 150), withAlpha(accent, 95), Color.TRANSPARENT),
                floatArrayOf(0f, 0.35f, 1f),
                Shader.TileMode.CLAMP,
            )
        }
        canvas.drawRect(0f, 0f, wf, hf, burst)

        // Wet asphalt reflection plane
        val roadPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(
                0f, vanishY, 0f, hf,
                intArrayOf(mid, base, Color.BLACK),
                floatArrayOf(0f, 0.45f, 1f),
                Shader.TileMode.CLAMP,
            )
        }
        canvas.drawRect(0f, vanishY, wf, hf, roadPaint)

        // High-speed converging light ribbons
        val streakPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
        }
        for (i in 0 until 26) {
            val side = if (i % 2 == 0) -1f else 1f
            val spread = 0.08f + rng.nextFloat() * 0.95f
            val endX = vanishX + side * wf * spread
            val endY = vanishY + hf * (0.18f + rng.nextFloat() * 0.42f)
            val color = if (i % 3 == 0) highlight else accent
            streakPaint.color = withAlpha(color, 180)
            streakPaint.strokeWidth = (1.8f + rng.nextFloat() * 5.2f) * (w / 540f)
            val path = Path().apply {
                moveTo(vanishX, vanishY)
                quadTo(vanishX + side * wf * spread * 0.3f, vanishY + hf * 0.06f, endX, endY)
            }
            canvas.drawPath(path, streakPaint)
        }

        // Sleek aerodynamic silhouette & glowing headlight blades
        val carW = wf * 0.72f
        val carBottom = vanishY + hf * 0.14f
        val body = Path().apply {
            moveTo(wf * 0.5f - carW * 0.48f, carBottom)
            cubicTo(wf * 0.5f - carW * 0.42f, carBottom - hf * 0.09f, wf * 0.5f - carW * 0.18f, carBottom - hf * 0.13f, wf * 0.5f, carBottom - hf * 0.13f)
            cubicTo(wf * 0.5f + carW * 0.18f, carBottom - hf * 0.13f, wf * 0.5f + carW * 0.42f, carBottom - hf * 0.09f, wf * 0.5f + carW * 0.48f, carBottom)
            close()
        }
        canvas.drawPath(body, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.argb(235, 3, 6, 12) })
        canvas.drawPath(
            body,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                style = Paint.Style.STROKE
                strokeWidth = 2.4f * (w / 540f)
                color = withAlpha(highlight, 175)
            },
        )

        // Glowing twin LED headlight blades
        val ledPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
            strokeWidth = 4.2f * (w / 540f)
            color = highlight
        }
        val glowLed = Paint(ledPaint).apply {
            strokeWidth = 14f * (w / 540f)
            color = withAlpha(accent, 110)
        }
        for (dir in listOf(-1f, 1f)) {
            val sx = wf * 0.5f + dir * carW * 0.18f
            val ex = wf * 0.5f + dir * carW * 0.42f
            val sy = carBottom - hf * 0.032f
            val ey = carBottom - hf * 0.046f
            canvas.drawLine(sx, sy, ex, ey, glowLed)
            canvas.drawLine(sx, sy, ex, ey, ledPaint)
        }
    }

    private fun drawCarbonAero(
        canvas: Canvas,
        w: Int,
        h: Int,
        rng: Random,
        base: Int,
        mid: Int,
        accent: Int,
        highlight: Int,
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()

        // Diagonal forged carbon weave pattern
        val step = (18f * (w / 540f)).coerceAtLeast(10f)
        val p1 = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = withAlpha(mid, 165) }
        val p2 = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = withAlpha(accent, 34) }
        var row = 0
        var y = 0f
        while (y < hf + step) {
            var x = if (row % 2 == 0) 0f else -step
            while (x < wf + step) {
                canvas.drawRect(x, y, x + step * 0.85f, y + step * 0.42f, p1)
                canvas.drawRect(x + step * 0.42f, y + step * 0.46f, x + step * 1.1f, y + step * 0.88f, p2)
                x += step * 1.6f
            }
            y += step * 1.05f
            row++
        }

        // Sculpted aero gloss blades slicing diagonally
        val bladeCount = 3
        for (i in 0 until bladeCount) {
            val offset = (i - 1) * hf * 0.18f + rng.nextFloat() * hf * 0.05f
            val path = Path().apply {
                moveTo(-wf * 0.1f, hf * 0.52f + offset)
                cubicTo(wf * 0.3f, hf * 0.35f + offset, wf * 0.7f, hf * 0.62f + offset, wf * 1.1f, hf * 0.34f + offset)
            }
            canvas.drawPath(
                path,
                Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    style = Paint.Style.STROKE
                    strokeWidth = (28f + i * 10f) * (w / 540f)
                    color = withAlpha(accent, 52)
                },
            )
            canvas.drawPath(
                path,
                Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    style = Paint.Style.STROKE
                    strokeWidth = (3f + i * 0.8f) * (w / 540f)
                    color = withAlpha(highlight, 220)
                },
            )
        }
    }

    private fun drawTunnelWarp(
        canvas: Canvas,
        w: Int,
        h: Int,
        rng: Random,
        base: Int,
        mid: Int,
        accent: Int,
        highlight: Int,
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val cx = wf * (0.48f + rng.nextFloat() * 0.04f)
        val cy = hf * (0.46f + rng.nextFloat() * 0.06f)

        // Core flare
        val flare = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = RadialGradient(
                cx, cy, wf * 0.9f,
                intArrayOf(withAlpha(highlight, 225), withAlpha(accent, 115), Color.TRANSPARENT),
                floatArrayOf(0f, 0.25f, 1f),
                Shader.TileMode.CLAMP,
            )
        }
        canvas.drawRect(0f, 0f, wf, hf, flare)

        // Concentric perspective speed rings
        val ringPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE }
        for (i in 1..14) {
            val t = i / 14f
            val r = (t * t) * maxOf(wf, hf) * 0.78f
            val rect = RectF(cx - r * 0.75f, cy - r * 1.15f, cx + r * 0.75f, cy + r * 1.15f)
            ringPaint.color = withAlpha(if (i % 2 == 0) highlight else accent, (45 + t * 185).toInt())
            ringPaint.strokeWidth = (1.5f + t * 5.2f) * (w / 540f)
            canvas.drawOval(rect, ringPaint)
        }

        // Radial warp streaks
        val streak = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
        }
        for (i in 0 until 40) {
            val angle = (i / 40.0) * 2.0 * PI + rng.nextDouble() * 0.08
            val r1 = wf * (0.06f + rng.nextFloat() * 0.22f)
            val r2 = r1 + wf * (0.28f + rng.nextFloat() * 0.45f)
            streak.strokeWidth = (1.2f + rng.nextFloat() * 2.6f) * (w / 540f)
            streak.color = withAlpha(if (i % 3 == 0) highlight else accent, 165)
            canvas.drawLine(
                cx + (cos(angle) * r1).toFloat(),
                cy + (sin(angle) * r1).toFloat(),
                cx + (cos(angle) * r2).toFloat(),
                cy + (sin(angle) * r2).toFloat(),
                streak,
            )
        }
    }

    private fun drawObsidianMarble(
        canvas: Canvas,
        w: Int,
        h: Int,
        rng: Random,
        base: Int,
        mid: Int,
        accent: Int,
        highlight: Int,
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()

        // Clouded stone wash layers
        val wash = Paint(Paint.ANTI_ALIAS_FLAG)
        for (i in 0 until 8) {
            val rx = rng.nextFloat() * wf
            val ry = rng.nextFloat() * hf
            val rad = wf * (0.4f + rng.nextFloat() * 0.6f)
            wash.shader = RadialGradient(
                rx, ry, rad,
                intArrayOf(withAlpha(if (i % 2 == 0) mid else accent, 70), Color.TRANSPARENT),
                floatArrayOf(0f, 1f),
                Shader.TileMode.CLAMP,
            )
            canvas.drawCircle(rx, ry, rad, wash)
        }

        // Organic fractured mineral veins
        val veinGlow = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
        }
        val veinCore = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
        }
        val veins = 7
        for (v in 0 until veins) {
            var x = rng.nextFloat() * wf * 0.35f - wf * 0.05f
            var y = (v.toFloat() / veins) * hf * 1.1f
            val path = Path().apply { moveTo(x, y) }
            val segments = 18
            for (s in 0 until segments) {
                x += wf / segments * (0.9f + rng.nextFloat() * 0.7f)
                y += (rng.nextFloat() - 0.42f) * hf * 0.14f
                path.lineTo(x, y)
            }
            val color = if (v % 3 == 0) highlight else accent
            veinGlow.color = withAlpha(color, 55)
            veinGlow.strokeWidth = (9f + rng.nextFloat() * 14f) * (w / 540f)
            canvas.drawPath(path, veinGlow)

            veinCore.color = withAlpha(color, 210)
            veinCore.strokeWidth = (1.3f + rng.nextFloat() * 2.1f) * (w / 540f)
            canvas.drawPath(path, veinCore)
        }
    }

    private fun drawFacetLuxury(
        canvas: Canvas,
        w: Int,
        h: Int,
        rng: Random,
        base: Int,
        mid: Int,
        accent: Int,
        highlight: Int,
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val cols = 5
        val rows = 9
        val pts = Array(rows + 1) { r ->
            Array(cols + 1) { c ->
                val bx = (c.toFloat() / cols) * wf
                val by = (r.toFloat() / rows) * hf
                val jx = if (c == 0 || c == cols) 0f else (rng.nextFloat() - 0.5f) * (wf / cols) * 0.75f
                val jy = if (r == 0 || r == rows) 0f else (rng.nextFloat() - 0.5f) * (hf / rows) * 0.75f
                Pair(bx + jx, by + jy)
            }
        }

        val triPaint = Paint(Paint.ANTI_ALIAS_FLAG)
        val edgePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 1.1f * (w / 540f)
            color = withAlpha(highlight, 55)
        }
        for (r in 0 until rows) {
            for (c in 0 until cols) {
                val p00 = pts[r][c]
                val p10 = pts[r][c + 1]
                val p01 = pts[r + 1][c]
                val p11 = pts[r + 1][c + 1]
                val tris = listOf(
                    Triple(p00, p10, p11),
                    Triple(p00, p11, p01),
                )
                for (tri in tris) {
                    val path = Path().apply {
                        moveTo(tri.first.first, tri.first.second)
                        lineTo(tri.second.first, tri.second.second)
                        lineTo(tri.third.first, tri.third.second)
                        close()
                    }
                    val light = rng.nextFloat()
                    triPaint.color = when {
                        light > 0.85f -> blend(accent, highlight, 0.55f)
                        light > 0.5f -> blend(mid, accent, 0.35f)
                        else -> blend(base, mid, light * 0.8f)
                    }
                    canvas.drawPath(path, triPaint)
                    canvas.drawPath(path, edgePaint)
                }
            }
        }
    }

    private fun drawRoyalSilk(
        canvas: Canvas,
        w: Int,
        h: Int,
        rng: Random,
        base: Int,
        mid: Int,
        accent: Int,
        highlight: Int,
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val ribbons = 7
        for (i in 0 until ribbons) {
            val t = i.toFloat() / ribbons
            val y1 = hf * (0.12f + t * 0.72f)
            val c1x = wf * (0.25f + rng.nextFloat() * 0.25f)
            val c1y = y1 - hf * (0.18f + rng.nextFloat() * 0.14f)
            val c2x = wf * (0.55f + rng.nextFloat() * 0.3f)
            val c2y = y1 + hf * (0.16f + rng.nextFloat() * 0.14f)
            val y2 = y1 + (rng.nextFloat() - 0.5f) * hf * 0.22f
            val path = Path().apply {
                moveTo(-wf * 0.05f, y1)
                cubicTo(c1x, c1y, c2x, c2y, wf * 1.05f, y2)
                lineTo(wf * 1.05f, hf + 10f)
                lineTo(-wf * 0.05f, hf + 10f)
                close()
            }
            val silkPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                shader = LinearGradient(
                    0f, min(y1, c1y), wf, y2 + hf * 0.25f,
                    intArrayOf(
                        withAlpha(blend(accent, highlight, t * 0.45f), 190),
                        withAlpha(blend(mid, base, 0.35f), 220),
                        base,
                    ),
                    floatArrayOf(0f, 0.42f, 1f),
                    Shader.TileMode.CLAMP,
                )
            }
            canvas.drawPath(path, silkPaint)

            // Crisp satin specular rim
            val rim = Path().apply {
                moveTo(-wf * 0.05f, y1)
                cubicTo(c1x, c1y, c2x, c2y, wf * 1.05f, y2)
            }
            canvas.drawPath(
                rim,
                Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    style = Paint.Style.STROKE
                    strokeWidth = 2.0f * (w / 540f)
                    color = withAlpha(highlight, (150 - t * 60).toInt())
                },
            )
        }
    }

    private fun drawCyberGrid(
        canvas: Canvas,
        w: Int,
        h: Int,
        rng: Random,
        base: Int,
        mid: Int,
        accent: Int,
        highlight: Int,
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val horizonY = hf * 0.54f
        drawStarfield(canvas, w, h, rng, 70, 0.48f)

        // Holographic horizon sun disc
        val sunR = wf * 0.24f
        val sunGlow = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = RadialGradient(
                wf * 0.5f, horizonY, sunR * 2.2f,
                intArrayOf(withAlpha(highlight, 180), withAlpha(accent, 90), Color.TRANSPARENT),
                floatArrayOf(0f, 0.45f, 1f),
                Shader.TileMode.CLAMP,
            )
        }
        canvas.drawCircle(wf * 0.5f, horizonY, sunR * 2.2f, sunGlow)

        val sunPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(
                0f, horizonY - sunR, 0f, horizonY + sunR * 0.2f,
                highlight, accent, Shader.TileMode.CLAMP,
            )
        }
        canvas.drawCircle(wf * 0.5f, horizonY - sunR * 0.1f, sunR, sunPaint)

        // Cover bottom below horizon
        canvas.drawRect(0f, horizonY, wf, hf, Paint().apply {
            shader = LinearGradient(0f, horizonY, 0f, hf, mid, base, Shader.TileMode.CLAMP)
        })

        // Perspective grid lines
        val gridPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 1.6f * (w / 540f)
            color = withAlpha(accent, 190)
        }
        for (i in 0..14) {
            val t = i / 14f
            val y = horizonY + (t * t) * (hf - horizonY)
            gridPaint.alpha = (60 + t * 185).toInt()
            canvas.drawLine(0f, y, wf, y, gridPaint)
        }
        val cols = 12
        for (c in -cols..cols) {
            val bottomX = wf * 0.5f + c * (wf * 0.18f)
            gridPaint.alpha = 140
            canvas.drawLine(wf * 0.5f, horizonY, bottomX, hf, gridPaint)
        }

        // Crisp glowing horizon seam
        canvas.drawLine(
            0f, horizonY, wf, horizonY,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = highlight
                strokeWidth = 3.2f * (w / 540f)
            },
        )
    }

    private fun drawNeuralMesh(
        canvas: Canvas,
        w: Int,
        h: Int,
        rng: Random,
        base: Int,
        mid: Int,
        accent: Int,
        highlight: Int,
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()

        // Central quantum glow
        val core = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = RadialGradient(
                wf * 0.5f, hf * 0.48f, wf * 0.8f,
                intArrayOf(withAlpha(accent, 130), withAlpha(mid, 65), Color.TRANSPARENT),
                floatArrayOf(0f, 0.5f, 1f),
                Shader.TileMode.CLAMP,
            )
        }
        canvas.drawRect(0f, 0f, wf, hf, core)

        // Generate constellation nodes
        val nodeCount = 34
        val xs = FloatArray(nodeCount) { rng.nextFloat() * wf }
        val ys = FloatArray(nodeCount) { rng.nextFloat() * hf }
        val threshold = wf * 0.36f

        val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { strokeWidth = 1.4f * (w / 540f) }
        for (i in 0 until nodeCount) {
            for (j in i + 1 until nodeCount) {
                val dx = xs[i] - xs[j]
                val dy = ys[i] - ys[j]
                val d = kotlin.math.sqrt(dx * dx + dy * dy)
                if (d < threshold) {
                    val alpha = ((1f - d / threshold) * 190).toInt()
                    linePaint.color = withAlpha(accent, alpha)
                    canvas.drawLine(xs[i], ys[i], xs[j], ys[j], linePaint)
                }
            }
        }

        // Draw luminous nodes
        val nodePaint = Paint(Paint.ANTI_ALIAS_FLAG)
        for (i in 0 until nodeCount) {
            val r = (3f + rng.nextFloat() * 4.5f) * (w / 540f)
            nodePaint.color = withAlpha(accent, 80)
            canvas.drawCircle(xs[i], ys[i], r * 3.2f, nodePaint)
            nodePaint.color = if (i % 3 == 0) highlight else accent
            canvas.drawCircle(xs[i], ys[i], r, nodePaint)
        }
    }

    private fun drawFluidBloom(
        canvas: Canvas,
        w: Int,
        h: Int,
        rng: Random,
        base: Int,
        mid: Int,
        accent: Int,
        highlight: Int,
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val p = Paint(Paint.ANTI_ALIAS_FLAG)

        // Layered glowing fluid bokeh orbs
        val orbCount = 9
        for (i in 0 until orbCount) {
            val cx = wf * (0.1f + rng.nextFloat() * 0.8f)
            val cy = hf * (0.12f + rng.nextFloat() * 0.76f)
            val r = wf * (0.28f + rng.nextFloat() * 0.42f)
            val col = when (i % 3) {
                0 -> accent
                1 -> highlight
                else -> mid
            }
            p.shader = RadialGradient(
                cx, cy, r,
                intArrayOf(withAlpha(col, 155), withAlpha(col, 40), Color.TRANSPARENT),
                floatArrayOf(0f, 0.55f, 1f),
                Shader.TileMode.CLAMP,
            )
            canvas.drawCircle(cx, cy, r, p)
        }

        // Delicate luminous fluid rings
        val arcPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 2.2f * (w / 540f)
        }
        for (i in 0 until 4) {
            val cy = hf * (0.28f + i * 0.14f)
            val path = Path().apply {
                moveTo(-wf * 0.1f, cy)
                cubicTo(wf * 0.3f, cy - hf * 0.12f, wf * 0.7f, cy + hf * 0.12f, wf * 1.1f, cy - hf * 0.04f)
            }
            arcPaint.color = withAlpha(highlight, 130)
            canvas.drawPath(path, arcPaint)
        }
    }

    private fun drawAmoledOptic(
        canvas: Canvas,
        w: Int,
        h: Int,
        rng: Random,
        seed: Long,
        accent: Int,
        highlight: Int,
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val cx = wf * 0.5f
        val cy = hf * 0.5f
        val variant = (seed % 5L).toInt()

        // Pure pitch-black AMOLED canvas guaranteed
        canvas.drawColor(Color.BLACK)

        val glowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
        }
        val crispPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
            color = highlight
        }

        when (variant) {
            0 -> {
                // Eclipse ring halo
                val r = wf * 0.31f
                canvas.drawCircle(
                    cx, cy, r * 1.45f,
                    Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        shader = RadialGradient(
                            cx, cy, r * 1.45f,
                            intArrayOf(Color.TRANSPARENT, withAlpha(accent, 90), Color.TRANSPARENT),
                            floatArrayOf(0.56f, 0.7f, 1f),
                            Shader.TileMode.CLAMP,
                        )
                    },
                )
                glowPaint.strokeWidth = 18f * (w / 540f)
                glowPaint.color = withAlpha(accent, 115)
                canvas.drawCircle(cx, cy, r, glowPaint)
                crispPaint.strokeWidth = 3.2f * (w / 540f)
                canvas.drawCircle(cx, cy, r, crispPaint)
            }
            1 -> {
                // Razor-sharp flowing wave ribbon
                val path = Path().apply {
                    moveTo(-wf * 0.05f, cy)
                    cubicTo(wf * 0.28f, cy - hf * 0.14f, wf * 0.72f, cy + hf * 0.14f, wf * 1.05f, cy - hf * 0.02f)
                }
                glowPaint.strokeWidth = 28f * (w / 540f)
                glowPaint.color = withAlpha(accent, 80)
                canvas.drawPath(path, glowPaint)
                glowPaint.strokeWidth = 10f * (w / 540f)
                glowPaint.color = withAlpha(accent, 165)
                canvas.drawPath(path, glowPaint)
                crispPaint.strokeWidth = 2.8f * (w / 540f)
                canvas.drawPath(path, crispPaint)
            }
            2 -> {
                // Concentric precision radar orbits
                for (i in 1..3) {
                    val r = wf * (0.14f + i * 0.095f)
                    val rect = RectF(cx - r, cy - r * 1.45f, cx + r, cy + r * 1.45f)
                    canvas.save()
                    canvas.rotate((i * 38f) - 25f, cx, cy)
                    glowPaint.strokeWidth = 10f * (w / 540f)
                    glowPaint.color = withAlpha(accent, 85)
                    canvas.drawOval(rect, glowPaint)
                    crispPaint.strokeWidth = 2.1f * (w / 540f)
                    canvas.drawOval(rect, crispPaint)
                    canvas.restore()
                }
            }
            3 -> {
                // Minimal prism diamond outline
                val r = wf * 0.28f
                val path = Path().apply {
                    moveTo(cx, cy - r * 1.25f)
                    lineTo(cx + r, cy)
                    lineTo(cx, cy + r * 1.25f)
                    lineTo(cx - r, cy)
                    close()
                }
                glowPaint.strokeWidth = 20f * (w / 540f)
                glowPaint.color = withAlpha(accent, 95)
                canvas.drawPath(path, glowPaint)
                crispPaint.strokeWidth = 3f * (w / 540f)
                canvas.drawPath(path, crispPaint)
            }
            else -> {
                // Thin glowing horizon & micro starfield
                drawStarfield(canvas, w, h, rng, 36, 0.45f)
                glowPaint.strokeWidth = 22f * (w / 540f)
                glowPaint.color = withAlpha(accent, 95)
                canvas.drawLine(0f, cy, wf, cy, glowPaint)
                crispPaint.strokeWidth = 2.8f * (w / 540f)
                canvas.drawLine(0f, cy, wf, cy, crispPaint)
            }
        }
    }
}
