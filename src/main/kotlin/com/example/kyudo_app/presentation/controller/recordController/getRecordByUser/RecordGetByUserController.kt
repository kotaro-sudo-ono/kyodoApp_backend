package com.example.kyudo_app.presentation.controller.recordController.getRecordByUser

import com.example.kyudo_app.application.useCase.recordUseCase.recordGetByUser.RecordGetByUserUseCase
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException
import java.time.YearMonth

@RestController
@RequestMapping("/api/record")
@CrossOrigin(origins = ["http://localhost:5173"])
class RecordGetByUserController(
    private val recordGetByUserUseCase: RecordGetByUserUseCase
) {

    @GetMapping("/user/{userId}")
    fun getRecordsByUserId(
        @PathVariable userId: String,
        @RequestParam(required = false) months: List<YearMonth>?
    ): ResponseEntity<List<RecordGetByUserResponse>> {
        val dtos = recordGetByUserUseCase.getRecordsByUserId(userId, months)
        return ResponseEntity.ok(dtos.map { RecordGetByUserResponse.from(it) })
    }

    // months が yyyy-MM として解釈できない場合
    @ExceptionHandler(MethodArgumentTypeMismatchException::class)
    fun handleInvalidParameter(): ResponseEntity<Void> = ResponseEntity.badRequest().build()
}
