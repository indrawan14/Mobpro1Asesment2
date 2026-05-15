package com.mindrawan008.asses2mopro1.ui.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindrawan008.asses2mopro1.database.RentalMobilDao
import com.mindrawan008.asses2mopro1.model.RentalMobil
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DetailViewModel(
    private val dao: RentalMobilDao
) : ViewModel() {

    suspend fun getRentalById(id: Long): RentalMobil? {
        return dao.getRentalById(id)
    }

    fun insert(
        nama: String,
        pemakaian: String,
        referensi: String,
        unit: String,
        tanggalSewa: String,
        waktuSewa: String,
        tujuan: String,
        keterangan: String,
        payment: String,
        pengantaran: String,
        menitipkan: String
    ) {

        val data = RentalMobil(
            nama = nama,
            pemakaian = pemakaian,
            referensi = referensi,
            unit = unit,
            tanggalSewa = tanggalSewa,
            waktuSewa = waktuSewa,
            tujuan = tujuan,
            keterangan = keterangan,
            payment = payment,
            pengantaran = pengantaran,
            menitipkan = menitipkan
        )

        viewModelScope.launch(Dispatchers.IO) {
            dao.insert(data)
        }
    }

    fun update(
        id: Long,
        nama: String,
        pemakaian: String,
        referensi: String,
        unit: String,
        tanggalSewa: String,
        waktuSewa: String,
        tujuan: String,
        keterangan: String,
        payment: String,
        pengantaran: String,
        menitipkan: String
    ) {

        val data = RentalMobil(
            id = id,
            nama = nama,
            pemakaian = pemakaian,
            referensi = referensi,
            unit = unit,
            tanggalSewa = tanggalSewa,
            waktuSewa = waktuSewa,
            tujuan = tujuan,
            keterangan = keterangan,
            payment = payment,
            pengantaran = pengantaran,
            menitipkan = menitipkan
        )

        viewModelScope.launch(Dispatchers.IO) {
            dao.update(data)
        }
    }

    fun delete(rentalMobil: RentalMobil) {

        viewModelScope.launch(Dispatchers.IO) {
            dao.delete(rentalMobil)
        }
    }
}