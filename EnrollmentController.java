package Controllers;

import DAO.EnrollmentDAO;
import Models.Enrollment;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class EnrollmentController {

    @FXML private TextField studentIdField;
    @FXML private TextField courseIdField;
    @FXML private DatePicker datePicker;
    @FXML private TableView<Enrollment> table;
    @FXML private TableColumn<Enrollment, Integer> colId;
    @FXML private TableColumn<Enrollment, String> colStudent;
    @FXML private TableColumn<Enrollment, String> colCourse;
    @FXML private TableColumn<Enrollment, java.time.LocalDate> colDate;

    ObservableList<Enrollment> list = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // ربط الأعمدة بالبيانات
        colId.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getId()));
        colStudent.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getStudentId()));
        colCourse.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCourseId()));
        colDate.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getEnrollmentDate()));

        // تحميل البيانات عند بدء التشغيل
        loadEnrollments();
        
        // عند اختيار صف من الجدول، ضع بياناته في الحقول للتعديل
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                studentIdField.setText(newVal.getStudentId());
                courseIdField.setText(newVal.getCourseId());
                datePicker.setValue(newVal.getEnrollmentDate());
            }
        });
    }

    // ➕ إضافة تسجيل (مع التحقق من الحقول)
    @FXML
    public void addEnrollment() {
        if (studentIdField.getText().isEmpty() || courseIdField.getText().isEmpty() || datePicker.getValue() == null) {
            showAlert("خطأ في الإدخال", "يرجى ملء جميع الحقول واختيار التاريخ بشكل صحيح!");
            return;
        }

        Enrollment e = new Enrollment(0, studentIdField.getText(), courseIdField.getText(), datePicker.getValue());
        if (EnrollmentDAO.addEnrollment(e)) {
            loadEnrollments();
        } else {
            showAlert("خطأ", "لم يتم الإضافة، تأكد من البيانات أو أن الطالب ليس مسجلاً مسبقاً.");
        }
    }

    // ❌ حذف تسجيل
    @FXML
    public void deleteEnrollment() {
        Enrollment selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            EnrollmentDAO.deleteEnrollment(selected.getId());
            loadEnrollments();
        } else {
            showAlert("تنبيه", "يرجى اختيار سجل من الجدول لحذفه.");
        }
    }

    // 🔄 تحديث تسجيل
    @FXML
    public void updateEnrollment() {
        Enrollment selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            if (studentIdField.getText().isEmpty() || courseIdField.getText().isEmpty() || datePicker.getValue() == null) {
                showAlert("خطأ", "لا يمكن ترك الحقول فارغة عند التحديث!");
                return;
            }
            
            Enrollment updatedE = new Enrollment(selected.getId(), studentIdField.getText(), courseIdField.getText(), datePicker.getValue());
            if (EnrollmentDAO.updateEnrollment(updatedE)) {
                loadEnrollments();
            }
        } else {
            showAlert("تنبيه", "يرجى اختيار سجل من الجدول لتحديثه.");
        }
    }

    // 📥 تحميل البيانات للجدول
    @FXML
    public void loadEnrollments() {
        list.clear();
        list.addAll(EnrollmentDAO.getAllEnrollments());
        table.setItems(list);
    }

    // دالة مساعدة لإظهار رسائل التنبيه للمستخدم
    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}