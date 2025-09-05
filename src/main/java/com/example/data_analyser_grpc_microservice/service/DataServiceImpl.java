package com.example.data_analyser_grpc_microservice.service;

import com.example.data_analyser_grpc_microservice.model.Data;
import com.example.data_analyser_grpc_microservice.repository.DataRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class DataServiceImpl implements DataService {

    private final DataRepository dataRepository;

    @Override
    public void handle(Data data) {
        log.info("Data object {} was saved", data);
        dataRepository.save(data);
    }

    @Override
    @Transactional
    public List<Data> getWithBatch(long batchSize) {
        List<Data> data = dataRepository.findAllWithOffset(batchSize);
        // увеличиваем смещение принятых данных
        if (data.size() > 0) {
            dataRepository.incrementOffset(Long.min(batchSize, data.size()));
        }
        return data;
    }
}
