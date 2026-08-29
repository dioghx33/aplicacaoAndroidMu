package com.example.myapplication.data.repository

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Executa uma chamada de rede em [Dispatchers.IO] e devolve o resultado
 * embrulhado em [Result], propagando apenas o cancelamento de coroutine.
 */
internal suspend fun <T> apiCall(block: suspend () -> T): Result<T> =
    withContext(Dispatchers.IO) {
        try {
            Result.success(block())
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            Result.failure(e)
        }
    }
