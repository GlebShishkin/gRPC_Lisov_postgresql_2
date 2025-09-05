https://www.youtube.com/watch?v=VnBVVyM50Bk&t=1s
Сервис, который записывает в или извлекает из бд postgresql

При обращении к данному сервису других сервисов:

1) при обращении через grpc из сервиса "data_generator_grpc_microservice", передаюся данные и сохраняются в бд
    два варианта передачи:
    a) dto
    b) пачка опред. размерности
    https://www.youtube.com/watch?v=EAefjuWc8Mk&t=1991s
    см. репозиторий gRPC_Lisov_generator_1

2) при обращении через grpc из сервиса "data_store_grpc_microservice", извлекаются данные из бд и передается через
    асинхронный стаб, после чего "data_store_grpc_microservice" кладет их в Redis
    https://www.youtube.com/watch?v=TCEq53i_1dk&t=1466s
    см. репозиторий gRPC_Lisov_redis_3

PS. Для компиляции классов GRPCDataService и GRPCAnalyticsService требуется компиляция "common.proto"