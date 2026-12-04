package com.example.tareasestudio.feature.task.domain.useCase

import com.example.tareasestudio.feature.task.domain.model.TareaModel
import com.example.tareasestudio.feature.task.domain.repository.TareaRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObtenerTareasUseCase @Inject constructor(
    private val repository: TareaRepository
) {
    operator fun invoke(): Flow<List<TareaModel>> = repository.observarTareas()
}