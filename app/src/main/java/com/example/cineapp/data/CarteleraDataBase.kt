package com.example.cineapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Pelicula::class], version = 1, exportSchema = false)
abstract class CarteleraDataBase: RoomDatabase() {
    abstract fun peliculaDao(): PeliculaDao
    companion object{

        @Volatile
        private var Instance: CarteleraDataBase? = null

        fun getDataBase(context: Context): CarteleraDataBase{
            return Instance ?: synchronized(this){
                Room.databaseBuilder(context, CarteleraDataBase::class.java, "cartelera_database")
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}