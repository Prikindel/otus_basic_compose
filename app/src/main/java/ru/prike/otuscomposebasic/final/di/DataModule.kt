package ru.prike.otuscomposebasic.solution.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ru.prike.otuscomposebasic.solution.data.CounterRepository
import ru.prike.otuscomposebasic.solution.data.InMemoryCounterRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {

    @Binds
    @Singleton
    abstract fun bindCounterRepository(
        impl: InMemoryCounterRepository
    ): CounterRepository
}
