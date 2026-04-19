package uz.said.lmsproservice.schedule;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.said.lmsproservice.common.constants.AppConstants;
import uz.said.lmsproservice.schedule.dto.ScheduleCreateRequest;
import uz.said.lmsproservice.schedule.dto.ScheduleDto;
import uz.said.lmsproservice.schedule.dto.ScheduleUpdateRequest;

import java.time.DayOfWeek;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppConstants.API_VERSION + "/schedules")
public class ScheduleController {
    private final ScheduleService scheduleService;

    @GetMapping
    public ResponseEntity<List<ScheduleDto>> getAllSchedules() {
        return ResponseEntity.ok(scheduleService.getAllSchedules());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ScheduleDto> getScheduleById(@PathVariable Long id) {
        return scheduleService.getScheduleById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/by-group/{groupId}")
    public ResponseEntity<List<ScheduleDto>> getSchedulesByGroupId(@PathVariable Long groupId) {
        return ResponseEntity.ok(scheduleService.getSchedulesByGroupId(groupId));
    }

    @GetMapping("/by-user/{teacherId}")
    public ResponseEntity<List<ScheduleDto>> getSchedulesByUserId(@PathVariable Long teacherId) {
        return ResponseEntity.ok(scheduleService.getSchedulesByUserId(teacherId));
    }

    @GetMapping("/by-room/{roomId}")
    public ResponseEntity<List<ScheduleDto>> getSchedulesByRoomId(@PathVariable Long roomId) {
        return ResponseEntity.ok(scheduleService.getSchedulesByRoomId(roomId));
    }

    @GetMapping("/by-day/{dayOfWeek}")
    public ResponseEntity<List<ScheduleDto>> getSchedulesByDayOfWeek(@PathVariable DayOfWeek dayOfWeek) {
        return ResponseEntity.ok(scheduleService.getSchedulesByDayOfWeek(dayOfWeek));
    }

    @PostMapping
    public ResponseEntity<ScheduleDto> createSchedule(@RequestBody ScheduleCreateRequest request) {
        return ResponseEntity.ok(scheduleService.createSchedule(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ScheduleDto> updateSchedule(@PathVariable Long id, @RequestBody ScheduleUpdateRequest request) {
        return ResponseEntity.ok(scheduleService.updateSchedule(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSchedule(@PathVariable Long id) {
        scheduleService.deleteSchedule(id);
        return ResponseEntity.noContent().build();
    }
}

