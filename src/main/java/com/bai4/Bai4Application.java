package com.bai4;

import com.bai4.entity.Course;
import com.bai4.entity.LessonVideo;
import com.bai4.repository.CourseRepository;
import com.bai4.repository.LessonVideoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@EnableAspectJAutoProxy
@SpringBootApplication
public class Bai4Application {

    public static void main(String[] args) {
        SpringApplication.run(Bai4Application.class, args);
    }
    @Bean
    CommandLineRunner initData(
            CourseRepository courseRepository,
            LessonVideoRepository lessonVideoRepository) {

        return args -> {

            Course course = new Course();
            course.setTitle("Spring Boot Master");

            courseRepository.save(course);

            LessonVideo lesson = new LessonVideo();

            lesson.setCourseId(course.getId());
            lesson.setVideoUrl("https://video.com/lesson1");
            lesson.setIsFree(false);

            lessonVideoRepository.save(lesson);
        };
    }
}
