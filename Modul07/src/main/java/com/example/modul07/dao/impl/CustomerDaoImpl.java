package com.example.modul07.dao.impl;

import com.example.modul07.config.DatabaseConnection;
import com.example.modul07.dao.CustomerDao;
import com.example.modul07.model.Customer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CustomerDaoImpl {
    @Override
    public ObservableList<Customer> findAllCustomers() {
        ObservableList<Customer> list = FXCollections.observableArrayList();
        String query = "SELECT * FROM customers";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                list.add(new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;}}
//    }

//    public class CustomerDaoImpl implements CustomerDao {
//
//        @Override
//        public void addCustomer(Customer customer) {
//            // kode dari halaman 26[span_3](start_span)[span_3](end_span)
//        }
//
//        @Override
//        public ObservableList<Customer> findAllCustomers() {
//            // kode dari halaman 27[span_4](start_span)[span_4](end_span)
//        }
//
//        @Override
//        public void updateCustomer(Customer customer) {
//            // kode dari halaman 28[span_5](start_span)[span_5](end_span)
//        }
//
//        @Override
//        public void deleteCustomer(int customerId) {
//            // kode dari halaman 29 (berikutnya)[span_6](start_span)[span_6](end_span)
//        }
//    }
//}



