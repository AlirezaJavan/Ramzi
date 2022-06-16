package com.javan.ramzi.core.notifications.di

import com.javan.ramzi.core.notifications.SmsServiceManager
import com.javan.ramzi.core.notifications.SmsServiceManagerImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NotificationsModule {
    @Binds
    @Singleton
    abstract fun bindSmsServiceManager(impl: SmsServiceManagerImpl): SmsServiceManager
}
