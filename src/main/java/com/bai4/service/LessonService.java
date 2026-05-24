package com.bai4.service;

import com.bai4.entity.LessonVideo;
import com.bai4.exception.AccessDeniedException;
import com.bai4.exception.ResourceNotFoundException;
import com.bai4.repository.LessonVideoRepository;
import org.springframework.stereotype.Service;

@Service
public class LessonService {

    private final LessonVideoRepository lessonVideoRepository;

    public LessonService(LessonVideoRepository lessonVideoRepository) {
        this.lessonVideoRepository = lessonVideoRepository;
    }

    public String watchLesson(Long lessonId, String username) {

        LessonVideo lesson = lessonVideoRepository.findById(lessonId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Lesson video not found"));

        if (!lesson.getIsFree()) {

            boolean purchased = checkPurchased(username, lesson.getCourseId());

            if (!purchased) {
                throw new AccessDeniedException(
                        "You have not purchased this course yet.");
            }
        }

        return lesson.getVideoUrl();
    }

    private boolean checkPurchased(String username, Long courseId) {

        return true;
    }
}
