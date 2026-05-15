package com.mindrawan008.asses2mopro1.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class RentalMobil(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val nama: String,
    val pemakaian: String,
    val referensi: String,
    val unit: String,
    val tanggalSewa: String,
    val waktuSewa: String,
    val tujuan: String,
    val keterangan: String,
    val payment: String,
    val pengantaran: String,
    val menitipkan: String
)