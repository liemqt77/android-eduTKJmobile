package com.example.edutkjmobile

import androidx.room.*

@Dao
interface ModulDao {
    @Query("SELECT * FROM modul WHERE kelas = :kelas")
    fun getModulByKelas(kelas: String): List<Modul>

    @Query("SELECT * FROM modul WHERE id = :id")
    fun getModulById(id: Int): Modul?

    @Insert
    fun insert(modul: Modul)

    @Update
    fun update(modul: Modul)

    @Delete
    fun delete(modul: Modul)
}