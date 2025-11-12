package com.example.universityapp.di

import android.content.Context
import androidx.room.Room
import com.example.universityapp.data.local.AppDatabase
import com.example.universityapp.data.local.CourseDao
import com.example.universityapp.data.local.StudentDao
import com.example.universityapp.data.local.SubscribeDao
import com.example.universityapp.data.local.TeacherDao
import com.example.universityapp.data.repository.AuthRepository
import com.example.universityapp.data.repository.StudentRepository
import com.example.universityapp.data.repository.TeacherRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "app-db").build()

    // --- DAO Providers ---
    @Provides
    @Singleton
    fun provideStudentDao(db: AppDatabase): StudentDao = db.studentDao()

    @Provides
    @Singleton
    fun provideTeacherDao(db: AppDatabase): TeacherDao = db.teacherDao()

    @Provides
    @Singleton
    fun provideCourseDao(db: AppDatabase): CourseDao = db.courseDao()

    @Provides
    @Singleton
    fun provideSubscribeDao(db: AppDatabase): SubscribeDao = db.subscribeDao()

    // --- Repository Providers ---
    @Provides
    @Singleton
    fun provideAuthRepository(studentDao: StudentDao, teacherDao: TeacherDao): AuthRepository =
        AuthRepository(studentDao, teacherDao)

    @Provides
    @Singleton
    fun provideStudentRepository(courseDao: CourseDao, subscribeDao: SubscribeDao): StudentRepository =
        StudentRepository(courseDao, subscribeDao)

    @Provides
    @Singleton
    fun provideTeacherRepository(courseDao: CourseDao, subscribeDao: SubscribeDao): TeacherRepository =
        TeacherRepository(courseDao, subscribeDao)
}