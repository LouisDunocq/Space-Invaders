module fr.univartois.butinfo.qdev.spaceinvaders {
    exports fr.univartois.butinfo.qdev.spaceinvaders;
    exports fr.univartois.butinfo.qdev.spaceinvaders.view;

    opens fr.univartois.butinfo.qdev.spaceinvaders to javafx.fxml;
    opens fr.univartois.butinfo.qdev.spaceinvaders.view to javafx.fxml;
    opens fr.univartois.butinfo.qdev.spaceinvaders.controller to javafx.fxml;

    requires javafx.fxml;
    requires javafx.graphics;
    requires transitive javafx.controls;
    requires fr.univartois.dpprocessor;
}