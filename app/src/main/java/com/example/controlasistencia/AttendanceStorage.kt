package com.example.controlasistencia

import android.content.Context
import android.util.Log
import org.json.JSONArray
import org.json.JSONObject

/**
 * Persists completed attendance records locally on the device.
 *
 * This storage is intended for the academic demo. SharedPreferences are not
 * encrypted; do not use this implementation for real employee records.
 */
class AttendanceStorage(context: Context) {
    private val preferences = context.getSharedPreferences(
        PREFERENCES_NAME,
        Context.MODE_PRIVATE
    )

    fun loadRecords(): List<RegistroAsistencia> {
        val serialized = preferences.getString(KEY_RECORDS, null) ?: return emptyList()

        return try {
            val json = JSONArray(serialized)
            buildList {
                for (index in 0 until json.length()) {
                    val item = json.optJSONObject(index) ?: continue
                    val date = item.optString("fecha")
                    val entry = item.optString("entrada")
                    val exit = item.optString("salida")

                    if (date.isNotBlank() && entry.isNotBlank() && exit.isNotBlank()) {
                        add(RegistroAsistencia(date, entry, exit))
                    }
                }
            }
        } catch (exception: Exception) {
            Log.w(TAG, "No fue posible leer el historial local de asistencia.", exception)
            emptyList()
        }
    }

    fun saveRecords(records: List<RegistroAsistencia>) {
        val json = JSONArray()
        records.forEach { record ->
            json.put(
                JSONObject()
                    .put("fecha", record.fecha)
                    .put("entrada", record.entrada)
                    .put("salida", record.salida)
            )
        }

        preferences.edit()
            .putString(KEY_RECORDS, json.toString())
            .apply()
    }

    private companion object {
        const val TAG = "AttendanceStorage"
        const val PREFERENCES_NAME = "control_asistencia"
        const val KEY_RECORDS = "completed_records"
    }
}
