module cl.duoc.umitashouse {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;

    opens cl.duoc.umitashouse to javafx.fxml;
    exports cl.duoc.umitashouse;
}