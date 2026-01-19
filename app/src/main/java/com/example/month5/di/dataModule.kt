package com.example.month5.di

import com.example.month5.data.datasource.CharacterApi
import com.example.month5.data.datasource.EpisodeApi
import com.example.month5.data.datasource.LocationApi
import com.example.month5.data.repository.CharacterRepositoryImplementation
import com.example.month5.data.repository.EpisodeRepositoryImplementation
import com.example.month5.data.repository.LocationRepositoryImplementation
import com.example.month5.domain.repository.CharacterRepository
import com.example.month5.domain.repository.EpisodeRepository
import com.example.month5.domain.repository.LocationRepository
import kotlinx.serialization.json.Json
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlin.coroutines.EmptyCoroutineContext.get

private val json = Json {
    ignoreUnknownKeys = true
    coerceInputValues = true
}

private const val BASE_URL = "https://rickandmortyapi.com/api/"

val dataModule = module {

    single {
        json.asConverterFactory("application/json".toMediaType())
    }

    single<Interceptor> {
        HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    single {
        OkHttpClient.Builder()
            .addInterceptor(get<Interceptor>())
            .build()
    }

    // Single Retrofit instance for all APIs
    single {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(get())
            .addConverterFactory(get())
            .build()
    }

    // Api
    single<CharacterApi> {
        get<Retrofit>().create(CharacterApi::class.java)
    }

    single<LocationApi> {
        get<Retrofit>().create(LocationApi::class.java)
    }

    single<EpisodeApi> {
        get<Retrofit>().create(EpisodeApi::class.java)
    }

    // Repositories
    single<CharacterRepository> {
        CharacterRepositoryImplementation(get())
    }

    single<LocationRepository> {
        LocationRepositoryImplementation(get())
    }

    single<EpisodeRepository> {
        EpisodeRepositoryImplementation(get())
    }
}
