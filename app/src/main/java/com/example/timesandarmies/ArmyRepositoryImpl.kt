package com.example.timesandarmies

import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.channels.trySendBlocking
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow

class ArmyRepositoryImpl: ArmyRepository {
    override fun getAllArmies(searchNameArmy: String?): Flow<List<Army>> =
        flow {
//            trySendBlocking(
//                val response = TimesAndArmiesApi.api.getAllArmies()
//                emit(response.armies) // ← вот здесь достаем список из "Armies"
//            )
//            awaitClose()
            try {
                // Получаем ArmyResponse и извлекаем список армий
                val response = TimesAndArmiesApi.api.getAllArmies(searchNameArmy)
                val transformedArmies = response.armies.map { army ->
                    army.copy(
                        ImageArmyUrl = army.ImageArmyUrl
                            .replace("127.0.0.1", "192.168.1.187")
                    )
                }

                //println(response.armies)
                    //emit(response.armies) // ← вот здесь достаем список из "Armies"
                emit(transformedArmies) // ← вот здесь достаем список из "Armies"
            } catch (e: Exception) {
                // Обработка ошибок
                println("Repository error: ${e.message}")
                emit(emptyList()) // Возвращаем пустой список при ошибке
            }
        }
}