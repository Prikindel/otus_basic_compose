package ru.prike.otuscomposebasic.data

interface CounterRepositoryOld {
    suspend fun getInitialCount(): Int
    suspend fun saveCount(value: Int)
    suspend fun clear()
}
