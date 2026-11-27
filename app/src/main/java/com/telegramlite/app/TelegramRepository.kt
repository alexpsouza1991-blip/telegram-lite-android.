package com.telegramlite.app

class TelegramRepository {

    private var initialized = false

    fun isInitialized(): Boolean {
        return initialized
    }

    fun getConnectionStatus(): String {
        return if (initialized) {
            "Conectado"
        } else {
            "Aguardando conexão"
        }
    }

    fun close() {
        initialized = false
    }
}
