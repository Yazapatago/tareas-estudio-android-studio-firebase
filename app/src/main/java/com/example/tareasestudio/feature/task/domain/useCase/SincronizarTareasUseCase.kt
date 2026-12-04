package com.example.tareasestudio.feature.task.domain.useCase

import com.example.tareasestudio.feature.task.domain.model.ResultadoSync
import com.example.tareasestudio.feature.task.domain.repository.TareaRepository
import javax.inject.Inject

class SincronizarTareasUseCase @Inject constructor(
    private val repository: TareaRepository
) {
    suspend operator fun invoke(): ResultadoSync = repository.sincronizar()
}