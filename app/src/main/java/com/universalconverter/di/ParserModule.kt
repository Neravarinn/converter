package com.universalconverter.di

import com.universalconverter.parser.SmartInputParser
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ParserModule {
    
    @Provides
    @Singleton
    fun provideSmartInputParser(): SmartInputParser = SmartInputParser()
}
