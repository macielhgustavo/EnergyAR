package com.ifpr.androidapptemplatear

import com.ifpr.androidapptemplatear.ui.CollectionProgress
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CollectionProgressTest {
    @Test fun repeatedDiscoveryDoesNotScoreTwice() {
        val progress = CollectionProgress().discover("sensor.glb").discover("sensor.glb")
        assertEquals(10, progress.score)
        assertEquals(setOf("sensor.glb"), progress.discovered)
    }

    @Test fun onlyGpsDiscoveriesOfMissionObjectsScoreAndUnlockCollecting() {
        val start = CollectionProgress().collect("sensor.glb").discover("sofa.glb")
        assertEquals(0, start.score)
        assertTrue(start.collected.isEmpty())

        val progress = CollectionProgress.targets.fold(start) { round, model ->
            round.discover(model).collect(model)
        }
        assertEquals(30, progress.score)
        assertEquals(CollectionProgress.targets, progress.collected)
    }
}
