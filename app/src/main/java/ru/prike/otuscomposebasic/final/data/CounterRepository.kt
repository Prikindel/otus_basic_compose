package ru.prike.otuscomposebasic.solution.data

interface CounterRepository {
    suspend fun getInitialCount(): Int
    suspend fun saveCount(value: Int)
    suspend fun clear()
}
