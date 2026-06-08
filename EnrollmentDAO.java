package DAO;

import Config.DBConnection;
import Models.Enrollment;
import java.sql.*;
import java.util.ArrayList;

public class EnrollmentDAO {

    // ✅ 1. إضافة تسجيل جديد مع التحقق
    public static boolean addEnrollment(Enrollment e) {
        String sql = "INSERT INTO enrollment(student_id, course_id, enrollment_date) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, e.getStudentId());
            ps.setString(2, e.getCourseId());
            ps.setDate(3, Date.valueOf(e.getEnrollmentDate()));
            
            ps.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException ex) {
            System.out.println("⚠ الطالب مسجل مسبقًا في هذا المساق");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

    // ✅ 2. عرض كل التسجيلات
    public static ArrayList<Enrollment> getAllEnrollments() {
        ArrayList<Enrollment> list = new ArrayList<>();
        String sql = "SELECT * FROM enrollment";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            while (rs.next()) {
                list.add(new Enrollment(
                        rs.getInt("id"),
                        rs.getString("student_id"),
                        rs.getString("course_id"),
                        rs.getDate("enrollment_date").toLocalDate()
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ✅ 3. حذف تسجيل
    public static void deleteEnrollment(int id) {
        String sql = "DELETE FROM enrollment WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ 4. تحديث تسجيل موجود
    public static boolean updateEnrollment(Enrollment e) {
        String sql = "UPDATE enrollment SET student_id = ?, course_id = ?, enrollment_date = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, e.getStudentId());
            ps.setString(2, e.getCourseId());
            ps.setDate(3, Date.valueOf(e.getEnrollmentDate()));
            ps.setInt(4, e.getId());
            
            return ps.executeUpdate() > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }
}