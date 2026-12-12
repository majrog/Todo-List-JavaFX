module com.example.todolist {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.maja.todolist to javafx.fxml;
    exports com.maja.todolist;
}