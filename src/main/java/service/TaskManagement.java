package service;

import database.DBConnection;
import model.Task;

import java.sql.*;

public class TaskManagement {
    public void addTask(
            String taskName,
            String status
    ) {

        String sql = "CALL add_task(?, ?)";

        try (
                Connection conn =
                        DBConnection.getConnection();

                CallableStatement cs =
                        conn.prepareCall(sql)
        ) {

            cs.setString(1, taskName);
            cs.setString(2, status);

            cs.execute();

            System.out.println("Thêm thành công!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void listTasks() {

        String sql = "SELECT * FROM list_tasks()";

        try (
                Connection conn =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql);

                ResultSet rs = ps.executeQuery()
        ) {

            while(rs.next()){

                Task task = new Task(
                        rs.getInt("task_id"),
                        rs.getString("task_name"),
                        rs.getString("task_status")
                );

                System.out.println(task);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateTaskStatus(
            int taskId,
            String status
    ) {

        String sql =
                "CALL update_task_status(?, ?)";

        try (
                Connection conn =
                        DBConnection.getConnection();

                CallableStatement cs =
                        conn.prepareCall(sql)
        ) {

            cs.setInt(1, taskId);
            cs.setString(2, status);

            cs.execute();

            System.out.println("Cập nhật thành công!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteTask(int taskId) {

        String sql = "CALL delete_task(?)";

        try (
                Connection conn =
                        DBConnection.getConnection();

                CallableStatement cs =
                        conn.prepareCall(sql)
        ) {

            cs.setInt(1, taskId);

            cs.execute();

            System.out.println("Xóa thành công!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void searchTaskByName(
            String taskName
    ) {

        String sql =
                "SELECT * FROM search_task_by_name(?)";

        try (
                Connection conn =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setString(1, taskName);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("task_id")
                                + " | "
                                + rs.getString("task_name")
                                + " | "
                                + rs.getString("task_status")
                );
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void taskStatistics() {

        String sql =
                "SELECT * FROM task_statistics()";

        try (
                Connection conn =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            if (rs.next()) {

                System.out.println(
                        "Đã hoàn thành: "
                                + rs.getLong("completed")
                );

                System.out.println(
                        "Chưa hoàn thành: "
                                + rs.getLong("not_completed")
                );
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

}