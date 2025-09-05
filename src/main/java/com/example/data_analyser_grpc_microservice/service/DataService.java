package com.example.data_analyser_grpc_microservice.service;

import com.example.data_analyser_grpc_microservice.model.Data;

import java.util.List;

public interface DataService {

    // что делаем с данными перед тем как сохранить, но после того, как получит данные
    void handle(Data data);

    // запрашивает список данных от 3-го микросервиса
    List<Data> getWithBatch(long batchSize);
}
