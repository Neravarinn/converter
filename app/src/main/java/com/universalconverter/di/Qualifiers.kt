package com.universalconverter.di

import javax.inject.Qualifier

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class LengthConverter

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class MassConverter

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class VolumeConverter

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class TemperatureConverter

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class AreaConverter

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class TimeConverter

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class SpeedConverter

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class PressureConverter

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class EnergyConverter

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class PowerConverter
