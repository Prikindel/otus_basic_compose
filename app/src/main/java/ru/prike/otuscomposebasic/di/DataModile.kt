package ru.prike.otuscomposebasic.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ru.prike.otuscomposebasic.data.CounterRepositoryOld
import ru.prike.otuscomposebasic.data.InMemoryCounterRepository
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class DataModile {

    @Binds
    @Singleton
    abstract fun bindCounterRepository(
        impl: InMemoryCounterRepository
    ): CounterRepositoryOld
}