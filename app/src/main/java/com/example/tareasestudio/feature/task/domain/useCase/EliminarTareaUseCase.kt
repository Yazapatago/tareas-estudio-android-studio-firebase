package com.example.tareasestudio.feature.task.domain.useCase

import com.example.tareasestudio.feature.task.domain.repository.TareaRepository
import javax.inject.Inject

class EliminarTareaUseCase @Inject constructor(
    private val repository: TareaRepository
) {
    suspend operator fun invoke(id: String) = repository.eliminar(id)
}