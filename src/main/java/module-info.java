module com.example.revisiondevoir {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires java.persistence;
    requires static lombok;
    requires org.hibernate.orm.core;
    requires java.sql;
//    requires com.github.librepdf.openpdf;
//    requires jakarta.mail;

    opens com.example.revisiondevoir.model to org.hibernate.orm.core, java.persistence, javafx.base;

    opens com.example.revisiondevoir.controller to javafx.fxml;

    opens com.example.revisiondevoir to javafx.fxml;
    exports com.example.revisiondevoir;
}