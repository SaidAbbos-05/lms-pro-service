package uz.said.lmsproservice.course;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import uz.said.lmsproservice.course.dto.CourseCreateRequest;
import uz.said.lmsproservice.course.dto.CourseDto;
import uz.said.lmsproservice.course.dto.CourseUpdateRequest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Slf4j
@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    public List<CourseDto> getAllCourses() {
        return courseRepository.findAllActives().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public Optional<CourseDto> getCourseById(Long id) {
        return courseRepository.findById(id).map(this::toDto);
    }

    public CourseDto createCourse(CourseCreateRequest request) {
        Course course = Course.builder()
                .name(request.getName())
                .description(request.getDescription())
                .duration(request.getDuration())
                .active(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        Course saved = courseRepository.save(course);
        return toDto(saved);
    }

    public CourseDto updateCourse(Long id, CourseUpdateRequest request) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        if (request.getName() != null) {
            course.setName(request.getName());
        }
        if (request.getDescription() != null) {
            course.setDescription(request.getDescription());
        }
        if (request.getActive() != null) {
            course.setActive(request.getActive());
        }
        if (request.getDuration() != null) {
            course.setDuration(request.getDuration());
        }
        course.setUpdatedAt(LocalDateTime.now());
        Course updated = courseRepository.save(course);
        return toDto(updated);
    }

    public void deleteCourse(Long id) {
        courseRepository.removeById(id);
    }

    private CourseDto toDto(Course course) {
        return CourseDto.builder()
                .id(course.getId())
                .name(course.getName())
                .description(course.getDescription())
                .active(course.isActive())
                .createdAt(course.getCreatedAt())
                .updatedAt(course.getUpdatedAt())
                .build();
    }
}
