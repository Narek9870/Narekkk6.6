package com.example.narekkk.di

import com.example.narekkk.data.LaureateRepositoryImpl
import com.example.narekkk.data.NetworkModule
import com.example.narekkk.domain.GetLaureatesUseCase
import com.example.narekkk.presentation.LaureatesViewModelFactory

object AppModule {
    // Ktor клиент из NetworkModule
    private val client = NetworkModule.client

    // Репозиторий
    private val repository = LaureateRepositoryImpl(client)

    // UseCase для ViewModel
    val getLaureatesUseCase = GetLaureatesUseCase(repository)

    // Фабрику мы создадим на следующем шаге в папке presentation
    val viewModelFactory = LaureatesViewModelFactory(getLaureatesUseCase)
}