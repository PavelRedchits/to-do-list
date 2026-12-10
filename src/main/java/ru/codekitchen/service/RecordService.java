package ru.codekitchen.service;

import org.springframework.data.domain.Sort;
import ru.codekitchen.entity.User;
import ru.codekitchen.repository.RecordRepository;
import ru.codekitchen.entity.Record;
import ru.codekitchen.entity.RecordStatus;
import ru.codekitchen.entity.dto.RecordsContainerDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

@Service
@Transactional
public class RecordService {

    private final UserService userService;
    private final RecordRepository recordRepository;

    @Autowired
    public RecordService(UserService userService, RecordRepository recordRepository) {
        this.userService = userService;
        this.recordRepository = recordRepository;
    }

    @Transactional(readOnly = true)
    public RecordsContainerDto findAllRecords(String filterMode) {
        User user = userService.getCurrentUser();
        List<Record> allRecords = user.getRecords().stream()
                .sorted(Comparator.comparingInt(Record::getId))
                .toList();
        int numberOfDoneRecords = (int) allRecords.stream().filter(r -> r.getStatus().equals(RecordStatus.DONE)).count();
        int numberOfActiveRecords = (int) allRecords.stream().filter(r -> r.getStatus().equals(RecordStatus.ACTIVE)).count();
        if (filterMode == null || filterMode.isBlank()) {
            return new RecordsContainerDto(allRecords, numberOfDoneRecords, numberOfActiveRecords, user.getName());
        }

        List<String> allowedFilterModes = Arrays.stream(RecordStatus.values())
                .map(Enum::name)
                .toList();
        String filterModeInUpperCase = filterMode.toUpperCase();
        if (!allowedFilterModes.contains(filterModeInUpperCase)) {
            return new RecordsContainerDto(allRecords, numberOfDoneRecords, numberOfActiveRecords, user.getName());
        }

        List<Record> filterRecords = allRecords.stream()
                .filter(record -> record.getStatus() == RecordStatus.valueOf(filterModeInUpperCase))
                .toList();

        return new RecordsContainerDto(filterRecords, numberOfDoneRecords, numberOfActiveRecords, user.getName());
    }

    public void saveRecord(String title) {
        if (title != null && !title.isBlank()) {
            recordRepository.save(new Record(title, userService.getCurrentUser()));
        }
    }

    public void updateRecordStatus(int id, RecordStatus newStatus) {
        recordRepository.update(id, newStatus);
    }

    public void deleteRecord(int id) {
        recordRepository.deleteById(id);
    }
}
