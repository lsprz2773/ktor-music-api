package com.luisperez.infraestructure.database

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction

object DatabaseFactory {

    fun init(){
        val config = HikariConfig().apply {
            //esto debe cambiarse dependiendo el usuario que este haciendo uso de la API
            jdbcUrl = "jdbc:postgresql://localhost:5432/musicdb"
            username = "postgres"
            password = "Lsprz3981###"
            maximumPoolSize = 10
            isAutoCommit = false
            transactionIsolation = "TRANSACTION_REPEATABLE_READ"
            validate()
        }
        Database.connect(HikariDataSource(config))
    }

    suspend fun <T> dbQuery(block: suspend () -> T):T = newSuspendedTransaction { block() }
}