# RocketSim

Уеб приложение за проектиране на ракети с 1 до 3 степени и симулиране на изстрелването им.
Георги Желев, 11Б, №7.

## Стартиране

Нужен е само Docker Desktop. Java и Maven се използват вътре в контейнера.

```
docker compose up --build
```

Приложението е на http://localhost:8080, а MySQL е на порт 3306 (база `rocketsim`).
Таблиците се създават автоматично от `src/main/resources/schema.sql`.
