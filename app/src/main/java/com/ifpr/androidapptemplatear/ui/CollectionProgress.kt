package com.ifpr.androidapptemplatear.ui

/** Each mission model can be discovered and collected once per round. */
data class CollectionProgress(
    val collected: Set<String> = emptySet(),
    val discovered: Set<String> = emptySet()
) {
    val score: Int get() = discovered.size * POINTS_PER_MODEL

    fun discover(path: String): CollectionProgress =
        if (path in targets) copy(discovered = discovered + path) else this

    fun collect(path: String): CollectionProgress =
        if (path in discovered) copy(collected = collected + path) else this

    companion object {
        const val POINTS_PER_MODEL = 10
        val targets = setOf("sensor.glb", "filtro.glb", "bateria.glb")
    }
}
