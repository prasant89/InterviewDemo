package com.prasant.interviewdemo.product.di

import com.prasant.interviewdemo.product.data.remote.ProductApi
import com.prasant.interviewdemo.product.data.remote.RetrofitClient
import com.prasant.interviewdemo.product.data.repository.ProductRepositoryImpl
import com.prasant.interviewdemo.product.domain.repository.ProductRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ProductModule {

    @Provides
    @Singleton
    fun provideProductApi(): ProductApi {
        return RetrofitClient.productApi
    }

    @Provides
    @Singleton
    fun provideProductRepository(api: ProductApi): ProductRepository {
        return ProductRepositoryImpl(api)
    }
}
