module org.petproj.budgettracker {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens org.petproj.budgettracker to javafx.fxml;
    exports org.petproj.budgettracker;
}