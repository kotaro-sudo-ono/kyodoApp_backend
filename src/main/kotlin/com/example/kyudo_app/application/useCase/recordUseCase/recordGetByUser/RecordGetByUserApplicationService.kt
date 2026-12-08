package com.example.kyudo_app.application.useCase.recordUseCase.recordGetByUser

import com.example.kyudo_app.domain.service.RecordDomainService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.YearMonth

@Service
class RecordGetByUserApplicationService(
    private val recordDomainService: RecordDomainService
) : RecordGetByUserUseCase {

    @Transactional(readOnly = true)
    override fun getRecordsByUserId(userId: String, months: List<YearMonth>?): List<RecordGetByUserDto> =
        recordDomainService.getRecordsByUserId(userId, months).map { RecordGetByUserDto.from(it) }
}
