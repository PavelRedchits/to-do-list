package ru.codekitchen.entity.dto;


import ru.codekitchen.entity.Record;

import java.util.List;

public class RecordsContainerDto {

    private final List<Record> records;
    private final int numberOfDoneRecords;
    private final int numberOfActiveRecords;
    private final String userName;

    public RecordsContainerDto(List<Record> records, int numberOfDoneRecords, int numberOfActiveRecords, String userName) {
        this.records = records;
        this.numberOfDoneRecords = numberOfDoneRecords;
        this.numberOfActiveRecords = numberOfActiveRecords;
        this.userName = userName;
    }

    public List<Record> getRecords() {
        return records;
    }

    public int getNumberOfDoneRecords() {
        return numberOfDoneRecords;
    }

    public int getNumberOfActiveRecords() {
        return numberOfActiveRecords;
    }

    public String getUserName() {
        return userName;
    }
}
