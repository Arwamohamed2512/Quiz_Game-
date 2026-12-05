module com.example {
    requires javafx.controls;
    opens com.example to javafx.graphics;
    exports com.example;
}
