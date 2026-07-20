package com.example.kyudo_app.presentation.controller.recordController.updateRecord

import com.example.kyudo_app.application.useCase.recordUseCase.recordUpdate.RecordUpdateUseCase
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/record")
@CrossOrigin(origins = ["http://localhost:5173"])
class RecordUpdateController(
    private val recordUpdateUseCase: RecordUpdateUseCase
) {
    @PutMapping("/{recordId}")
    fun updateRecord(
        @PathVariable recordId: String,
        @RequestBody request: RecordUpdateRequest
    ): ResponseEntity<RecordUpdateResponse> {
        val command = request.toCommand(recordId)
        val dto = recordUpdateUseCase.updateRecord(command)
        return ResponseEntity.ok(RecordUpdateResponse.from(dto))
    }
}
