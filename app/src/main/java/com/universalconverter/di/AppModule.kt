package com.universalconverter.di

import com.universalconverter.converter.CurrencyConverter
import com.universalconverter.converter.LengthConverter
import com.universalconverter.converter.MassConverter
import com.universalconverter.converter.VolumeConverter
import com.universalconverter.converter.TemperatureConverter
import com.universalconverter.converter.AreaConverter
import com.universalconverter.converter.TimeConverter
import com.universalconverter.converter.SpeedConverter
import com.universalconverter.converter.PressureConverter
import com.universalconverter.converter.EnergyConverter
import com.universalconverter.converter.PowerConverter
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    
    @Provides
    @Singleton
    fun provideLengthConverter(): LengthConverter = LengthConverter()
    
    @Provides
    @Singleton
    fun provideMassConverter(): MassConverter = MassConverter()
    
    @Provides
    @Singleton
    fun provideVolumeConverter(): VolumeConverter = VolumeConverter()
    
    @Provides
    @Singleton
    fun provideTemperatureConverter(): TemperatureConverter = TemperatureConverter()
    
    @Provides
    @Singleton
    fun provideAreaConverter(): AreaConverter = AreaConverter()
    
    @Provides
    @Singleton
    fun provideTimeConverter(): TimeConverter = TimeConverter()
    
    @Provides
    @Singleton
    fun provideSpeedConverter(): SpeedConverter = SpeedConverter()
    
    @Provides
    @Singleton
    fun providePressureConverter(): PressureConverter = PressureConverter()
    
    @Provides
    @Singleton
    fun provideEnergyConverter(): EnergyConverter = EnergyConverter()
    
    @Provides
    @Singleton
    fun providePowerConverter(): PowerConverter = PowerConverter()
}
