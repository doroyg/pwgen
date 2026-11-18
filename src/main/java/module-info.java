module com.pakt.pwgen {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.pakt.pwgen to javafx.fxml;
    exports com.pakt.pwgen;
    exports com.pakt.pwgen.controller;
    opens com.pakt.pwgen.controller to javafx.fxml;
}