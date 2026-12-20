package com.example

import android.content.Context
import com.lagradost.cloudstream3.plugins.Plugin
import com.lagradost.cloudstream3.plugins.PluginManager
import com.lagradost.cloudstream3.plugins.CloudstreamPlugin

@CloudstreamPlugin
class TheRipperPlugin : Plugin() {
    override fun load(context: Context) {
        registerMainAPI(ExampleProvider())
    }
}
