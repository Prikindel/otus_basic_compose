package ru.prike.otuscomposebasic.solution.data

import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryCounterRepository @Inject constructor() : CounterRepository {
    private var storedCount: Int = 0

    override suspend fun getInitialCount(): Int {
        delay(500)
        return storedCount
    }

    override suspend fun saveCount(value: Int) {
        delay(300)
        storedCount = value
    }

    override suspend fun clear() {
        delay(300)
        storedCount = 0
    }
}
