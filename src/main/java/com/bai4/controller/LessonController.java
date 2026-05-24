package com.bai4.controller;

import com.bai4.service.LessonService;
import jakarta.validation.constraints.Min;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lessons")
@Validated
public class LessonController {

    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    @GetMapping("/watch")
    public String watchLesson(
            @RequestHeader("X-User") String username,

            @RequestParam
            @Min(value = 1, message = "lessonId must be greater than 0")
            Long lessonId) {

        return lessonService.watchLesson(lessonId, username);
    }
}
