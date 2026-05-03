package com.fml.devices

import retrofit2.http.GET

interface DeviceService {
    @GET(Constants.OBJECTS_PATH)
    suspend fun getAllDevices(): List<Device>

    @GET(Constants.OBJECTS_PATH + Constants.OBJECTS_PATH2)
    suspend fun getAllDevicesByID(): Device
}