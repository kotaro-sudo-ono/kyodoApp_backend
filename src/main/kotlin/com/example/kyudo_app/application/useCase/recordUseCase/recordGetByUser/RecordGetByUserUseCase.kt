package com.example.kyudo_app.application.useCase.recordUseCase.recordGetByUser

import java.time.YearMonth

interface RecordGetByUserUseCase {
    fun getRecordsByUserId(userId: String, months: List<YearMonth>? = null): List<RecordGetByUserDto>
}
