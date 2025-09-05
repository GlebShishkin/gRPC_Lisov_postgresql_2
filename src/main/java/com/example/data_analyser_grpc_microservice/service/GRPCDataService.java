package com.example.data_analyser_grpc_microservice.service;

import com.example.data_analyser_grpc_microservice.model.Data;
import com.example.grpccommon.DataServerGrpc;
import com.example.grpccommon.GRPCData;
import com.google.protobuf.Empty;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
@RequiredArgsConstructor
// com.example.grpccommon.DataServerGrpc.DataServerImplBase - это сгенерированный (при компиляции protobuf)
// сервер в папке "target". Мы будем расширять сгенерированный сервер.
public class GRPCDataService extends DataServerGrpc.DataServerImplBase {
    private final DataService dataService;

    @Override
    // получаем данные из генератора, кот нужно сохранить (responseObserver из 1-го микросервиса)
    public void addData(GRPCData request, StreamObserver<Empty> responseObserver) {
        Data data = new Data(request);
        dataService.handle(data);   // передаем на обработку данные сервису для сохранения в бд
        // обязательная обратная связь с 1-ым микомервисом генерирующим данные
        responseObserver.onNext(Empty.newBuilder().build());    // отвечаем responseObserver из первого микросервиса
        responseObserver.onCompleted(); // обработка закончилась
    }

    @Override
    public StreamObserver<GRPCData> addStreamOfData(StreamObserver<Empty> responseObserver) {
        return new StreamObserver<GRPCData>() {
            @Override
            public void onNext(GRPCData grpcData) {
                Data data = new Data(grpcData);
                dataService.handle(data);
            }

            @Override
            public void onError(Throwable throwable) {

            }

            @Override
            public void onCompleted() {
                responseObserver.onNext(Empty.newBuilder().build());
                responseObserver.onCompleted();
            }
        };
    }
}
