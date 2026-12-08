package com.example.kyudo_app.presentation.controller.recordController.getRecordById

import com.example.kyudo_app.application.useCase.recordUseCase.recordGetById.RecordGetByIdUseCase
import com.example.kyudo_app.presentation.controller.recordController.getRecordByUser.RecordGetByUserResponse
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/record")
@CrossOrigin(origins = ["http://localhost:5173"])
class RecordGetByIdController(
    private val recordGetByIdUseCase: RecordGetByIdUseCase
) {

    @GetMapping("/{recordId}")
    fun getRecordById(
        @PathVariable recordId: String,
        @AuthenticationPrincipal(expression = "userId") userId: String
    ): ResponseEntity<RecordGetByUserResponse> {
        val dto = recordGetByIdUseCase.getRecordById(recordId, userId) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(RecordGetByUserResponse.from(dto))
    }
}
