package com.example.my.view.route

import com.example.my.R
import com.example.my.view.route.DestinasiNavigasi

object DestinasiEdit: DestinasiNavigasi{
    override val route = "item_edit"
    override val titleRes = R.string.edit_siswa
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}