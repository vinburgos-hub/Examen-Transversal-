module cl.duoc.umitashouse {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;

    opens cl.duoc.umitashouse to javafx.fxml;
    opens cl.duoc.umitashouse.controller to javafx.fxml;
    opens cl.duoc.umitashouse.model to javafx.base;
    exports cl.duoc.umitashouse;
}