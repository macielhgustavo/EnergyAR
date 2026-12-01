package com.ifpr.androidapptemplatear.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SharedModelViewModel : ViewModel() {
    val selectedModel = MutableLiveData("sensor.glb")
    private var progress = CollectionProgress()
    private val _collection = MutableLiveData(progress.collected)
    val collection: LiveData<Set<String>> = _collection
    private val _lives = MutableLiveData(STARTING_LIVES)
    val lives: LiveData<Int> = _lives
    val gameOver: Boolean get() = _lives.value == 0
    var soundEnabled = true

    fun selectModel(modelPath: String) {
        if (!gameOver) selectedModel.value = modelPath
    }

    fun collect(path: String): Boolean {
        if (gameOver) return false
        val next = progress.collect(path)
        if (next == progress) return false
        progress = next
        _collection.value = progress.collected
        return true
    }

    fun loseLife() {
        if (gameOver || progress.collected.size == CollectionProgress.targets.size) return
        _lives.value = (_lives.value ?: STARTING_LIVES) - 1
    }

    fun resetCollection() {
        progress = CollectionProgress()
        _collection.value = progress.collected
        _lives.value = STARTING_LIVES
    }

    private companion object {
        const val STARTING_LIVES = 3
    }
}
