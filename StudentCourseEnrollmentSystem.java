package App;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class StudentCourseEnrollmentSystem extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        Parent root = FXMLLoader.load(
                getClass().getResource("/Views/EnrollmentView.fxml")
        );

        Scene scene = new Scene(root);

        // هذا هو السطر الذي يربط ملف الستايل (CSS) بالواجهة
        // تأكدي أن مسار الملف في مشروعك هو /Styles/style.css
        scene.getStylesheets().add(getClass().getResource("/Styles/style.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("Student Course Enrollment System");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}