package uz.said.lmsproservice.room;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.said.lmsproservice.room.dto.RoomCreateRequest;
import uz.said.lmsproservice.room.dto.RoomDto;
import uz.said.lmsproservice.room.dto.RoomUpdateRequest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;

    public List<RoomDto> getAllRooms() {
        return StreamSupport.stream(roomRepository.findAll().spliterator(), false)
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public Optional<RoomDto> getRoomById(Long id) {
        return roomRepository.findById(id).map(this::toDto);
    }

    public RoomDto createRoom(RoomCreateRequest request) {
        Room room = Room.builder()
                .name(request.getName())
                .number(request.getNumber())
                .description(request.getDescription())
                .enabled(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        Room saved = roomRepository.save(room);
        return toDto(saved);
    }

    public RoomDto updateRoom(Long id, RoomUpdateRequest request) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        if (request.getName() != null) {
            room.setName(request.getName());
        }
        if (request.getNumber() != null) {
            room.setNumber(request.getNumber());
        }
        if (request.getDescription() != null) {
            room.setDescription(request.getDescription());
        }
        if (request.getEnabled() != null) {
            room.setEnabled(request.getEnabled());
        }
        room.setUpdatedAt(LocalDateTime.now());
        Room updated = roomRepository.save(room);
        return toDto(updated);
    }

    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
    }

    private RoomDto toDto(Room room) {
        return RoomDto.builder()
                .id(room.getId())
                .name(room.getName())
                .number(room.getNumber())
                .description(room.getDescription())
                .enabled(room.getEnabled())
                .createdAt(room.getCreatedAt())
                .updatedAt(room.getUpdatedAt())
                .build();
    }
}
