package com.example.todoapp.di

import android.app.Application
import com.example.todoapp.presenter.create.CreateTaskFragment
import com.example.todoapp.di.viewModel.ViewModelModule
import com.example.todoapp.presenter.MainFragment
import dagger.BindsInstance
import dagger.Component
import dagger.Module
import javax.inject.Singleton

@Component(
    modules = [AppModule::class]
)
@Singleton
abstract class AppComponent {

    abstract fun inject(fragment: MainFragment)
    abstract fun inject(fragment: CreateTaskFragment)

    @Component.Builder
    interface Builder {
        @BindsInstance
        fun application(app: Application): Builder
        fun build(): AppComponent
    }
}

@Module(
    includes = [
        AppBindsModule::class,
        ViewModelModule::class
    ]
)
class AppModule