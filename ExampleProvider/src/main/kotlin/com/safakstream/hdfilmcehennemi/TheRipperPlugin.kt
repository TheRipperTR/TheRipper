package com.safakstream.hdfilmcehennemi

import com.lagradost.cloudstream3.plugins.CloudstreamPlugin
import com.lagradost.cloudstream3.plugins.Plugin

@CloudstreamPlugin
class TheRipperPlugin : Plugin() {
    override fun load() {
        registerMainAPI(Hdfilmcehennemi())
    }
}
