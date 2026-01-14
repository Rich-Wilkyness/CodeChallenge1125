package com.tc.users.di

import com.tc.network.di.UserRetrofit
import com.tc.users.data.UserRepositoryImpl
import com.tc.users.data.local.post.PostDao
import com.tc.users.data.remote.UserService
import com.tc.users.domain.UserRepository
import com.tc.users.domain.usecase.GetPostsPagingUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UserNetworkModule {

    // Retrofit is provided by core:network; we just bind the UserService

    @Provides
    @Singleton
    fun provideUserApi(
        @UserRetrofit retrofit: Retrofit
    ): UserService = retrofit.create(UserService::class.java)

    @Provides
    @Singleton
    fun provideUserRepository(
        userService: UserService,
        postDao: PostDao
    ): UserRepository =
        UserRepositoryImpl(userService, postDao)

    @Provides
    @Singleton
    fun providePostsLoadPagingUseCase(userRepository: UserRepository): GetPostsPagingUseCase {
        return GetPostsPagingUseCase(userRepository)
    }

    // Note: PostDao is provided by core:database's DatabaseModule, so we don't re-provide it here.
}