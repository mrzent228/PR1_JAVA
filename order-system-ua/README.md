# Order System (Java 17+, Maven, JPMS)

Запуск: `run.sh` (Linux/macOS) або `run.bat` (Windows). Потрібні JDK 17+ та Maven 3.8+.
Вручну: `mvn clean package` → `java -p order-app/target/mods -m order.app/com.example.order.app.Main`

## Модулі
| Модуль | Призначення | Експортує |
|---|---|---|
| order.model | Product, Electronics, Clothing (Lombok @Builder), Order<T extends Product>, ProductFactory (JavaFaker), виключення | model, model.exception |
| order.storage | OrderRepository, OrderRepositories | storage (пакет `internal` приховано) |
| order.processing | OrderProcessor<T extends Product>, OrderFilters | processing; `processing.internal` -> лише order.threads |
| order.threads | OrderDispatcher (пул потоків, CompletableFuture) | threads |
| order.app | Main | - |

Залежності: app → threads → processing → storage → model.
