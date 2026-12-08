package com.example.kyudo_app.application.useCase.recordUseCase.recordGetById

import com.example.kyudo_app.application.useCase.recordUseCase.recordGetByUser.RecordGetByUserDto
import com.example.kyudo_app.domain.service.RecordDomainService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class RecordGetByIdApplicationService(
    private val recordDomainService: RecordDomainService
) : RecordGetByIdUseCase {

    @Transactional(readOnly = true)
    override fun getRecordById(recordId: String, userId: String): RecordGetByUserDto? =
        recordDomainService.getRecordById(recordId, userId)?.let { RecordGetByUserDto.from(it) }
}
