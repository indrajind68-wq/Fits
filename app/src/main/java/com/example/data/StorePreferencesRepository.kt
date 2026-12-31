package com.example.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.dataStore by preferencesDataStore(name = "fww_store_prefs")

data class PersistedCartEntry(
    val productId: Int,
    val variant: String,
    val colorName: String?,
    val qty: Int
)

class StorePreferencesRepository(private val context: Context) {

    private val cartKey = stringPreferencesKey("fww_cart")
    private val wishKey = stringPreferencesKey("fww_wish")

    val cartEntriesFlow: Flow<List<PersistedCartEntry>> = context.dataStore.data.map { prefs ->
        val raw = prefs[cartKey] ?: "[]"
        runCatching {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    add(
                        PersistedCartEntry(
                            productId = obj.getInt("productId"),
                            variant = obj.getString("variant"),
                            colorName = obj.optString("colorName").takeIf { it.isNotBlank() },
                            qty = obj.getInt("qty").coerceAtLeast(1)
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    val wishlistIdsFlow: Flow<Set<Int>> = context.dataStore.data.map { prefs ->
        val raw = prefs[wishKey] ?: "[]"
        runCatching {
            val array = JSONArray(raw)
            buildSet {
                for (i in 0 until array.length()) {
                    add(array.getInt(i))
                }
            }
        }.getOrDefault(emptySet())
    }

    suspend fun saveCart(entries: List<PersistedCartEntry>) {
        val array = JSONArray()
        entries.forEach { entry ->
            array.put(
                JSONObject().apply {
                    put("productId", entry.productId)
                    put("variant", entry.variant)
                    put("colorName", entry.colorName ?: "")
                    put("qty", entry.qty)
                }
            )
        }
        context.dataStore.edit { prefs ->
            prefs[cartKey] = array.toString()
        }
    }

    suspend fun saveWishlist(ids: Set<Int>) {
        val array = JSONArray()
        ids.forEach { array.put(it) }
        context.dataStore.edit { prefs ->
            prefs[wishKey] = array.toString()
        }
    }
}
