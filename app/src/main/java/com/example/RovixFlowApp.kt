package com.example

import android.app.Application
import com.example.data.local.RovixDatabase
import com.example.data.repository.WallpaperRepository

class RovixFlowApp : Application() {
    val database: RovixDatabase by lazy { RovixDatabase.getInstance(this) }
    val repository: WallpaperRepository by lazy { WallpaperRepository(database.wallpaperDao()) }
}
