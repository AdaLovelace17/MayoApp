package com.example.rahaApp.DataPackage

data class ServiceData(
    val servicesId:String?="",
    val userId:String?="",
    val pictureService: String?="",
    val title: String?="",
    val description: String?="",
    val category: String?="",
    val wilaya: String?="",
    val price: Double? =0.0,
    val likes:Int?=0,
    val rating:Double?=0.0
)
