package com.example.karflex

import android.content.Context
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley

object VehicleApi {

    const val VEHICLE_URL =
        "https://gist.githubusercontent.com/axelkrnwn/01c506ac60735f553af951e550634b59/raw/08489b2ff76e1356a6df38d09948716628024195/karflex.json"

    fun fetchVehicles(
        context: Context,
        onSuccess: (List<Vehicle>) -> Unit,
        onError: (String) -> Unit
    ) {
        val queue = Volley.newRequestQueue(context.applicationContext)

        val request = JsonArrayRequest(
            Request.Method.GET,
            VEHICLE_URL,
            null,
            { response ->
                try {
                    val vehicles = mutableListOf<Vehicle>()

                    for (i in 0 until response.length()) {
                        val o = response.getJSONObject(i)

                        vehicles.add(
                            Vehicle(
                                id = o.getInt("id"),
                                modelName = o.getString("model_name"),
                                type = o.getString("type"),
                                brand = o.getString("brand"),
                                pricePerDay = o.getInt("price_per_day"),
                                transmission = o.getString("transmission"),
                                image = o.getString("image_url"),
                                description = o.getString("description")
                            )
                        )
                    }

                    onSuccess(vehicles)
                } catch (e: Exception) {
                    onError("Invalid vehicle data.")
                }
            },
            { error ->
                onError(error.message ?: "Unable to load vehicles.")
            }
        )

        queue.add(request)
    }
}