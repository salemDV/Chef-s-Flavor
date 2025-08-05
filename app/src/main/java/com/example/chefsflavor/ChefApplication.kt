package com.example.chefsflavor

import UserPreferencesRepository
import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.example.chefsflavor.data.AppContainer
import com.example.chefsflavor.data.DefaultAppContainer

class ChefApplication :Application() {
    lateinit var userPreferencesRepository: UserPreferencesRepository
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
        userPreferencesRepository= UserPreferencesRepository(dataStore = applicationContext.dataStore )
    }


}


//تعديل مفترح ان اخلي هذا الكود في ملف منفصل
    private const val LIKE = "like"
    private val Context.dataStore: DataStore<Preferences> by
    preferencesDataStore(
        name = LIKE
    )