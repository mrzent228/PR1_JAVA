module order.model {
    requires static lombok;
    requires javafaker;
    requires java.sql;

    exports com.example.order.model;
    exports com.example.order.model.exception;
}
