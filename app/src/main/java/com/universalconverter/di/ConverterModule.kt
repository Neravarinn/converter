package com.universalconverter.di

import com.universalconverter.converter.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ConverterModule {
    
    @Provides
    @Singleton
    @LengthConverter
    fun provideLengthConverter(): UnitConverter = com.universalconverter.converter.LengthConverter()
    
    @Provides
    @Singleton
    @MassConverter
    fun provideMassConverter(): UnitConverter = com.universalconverter.converter.MassConverter()
    
    @Provides
    @Singleton
    @VolumeConverter
    fun provideVolumeConverter(): UnitConverter = com.universalconverter.converter.VolumeConverter()
    
    @Provides
    @Singleton
    @TemperatureConverter
    fun provideTemperatureConverter(): UnitConverter = com.universalconverter.converter.TemperatureConverter()
    
    @Provides
    @Singleton
    @AreaConverter
    fun provideAreaConverter(): UnitConverter = com.universalconverter.converter.AreaConverter()
    
    @Provides
    @Singleton
    @TimeConverter
    fun provideTimeConverter(): UnitConverter = com.universalconverter.converter.TimeConverter()
    
    @Provides
    @Singleton
    @SpeedConverter
    fun provideSpeedConverter(): UnitConverter = com.universalconverter.converter.SpeedConverter()
    
    @Provides
    @Singleton
    @PressureConverter
    fun providePressureConverter(): UnitConverter = com.universalconverter.converter.PressureConverter()
    
    @Provides
    @Singleton
    @EnergyConverter
    fun provideEnergyConverter(): UnitConverter = com.universalconverter.converter.EnergyConverter()
    
    @Provides
    @Singleton
    @PowerConverter
    fun providePowerConverter(): UnitConverter = com.universalconverter.converter.PowerConverter()
}
