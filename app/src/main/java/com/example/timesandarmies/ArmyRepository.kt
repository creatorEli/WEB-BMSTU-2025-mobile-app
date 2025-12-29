package com.example.timesandarmies

import kotlinx.coroutines.flow.Flow

interface ArmyRepository {
    fun getAllArmies(searchNameArmy: String? = null): Flow<List<Army>>
}