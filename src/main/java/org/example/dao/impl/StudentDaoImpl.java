package org.example.dao.impl;

import org.example.CustomException.GlobleExceptionHandler;
import org.example.dao.StudentDao;
import org.example.model.Student;
import org.example.util.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class StudentDaoImpl implements StudentDao {

    @Override
    public void save(Student student) throws SQLException {
      String sql="insert into student(id,name,email,phoneNumber) values(?,?,?,?)";
       try(Connection connection = DbConnection.getConnection();) {

        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1,1);
        preparedStatement.setString(2,"Dattatray");
        preparedStatement.setString(3,"datta@gmail.com");

        preparedStatement.executeUpdate();

    }
    }

    @Override
    public Student getById(int id) throws SQLException, GlobleExceptionHandler.IdDoesNotFoundException {
        String getByid = "select id,name,email where id=?";
        try (Connection connection = DbConnection.getConnection();) {
            PreparedStatement preparedStatement = connection.prepareStatement(getByid);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()){
                resultSet.getInt("id");
                resultSet.getString("name");
                resultSet.getString("email");
            }

        }
         throw new GlobleExceptionHandler.IdDoesNotFoundException("student with given id is not present or not exist");
    }

    @Override
    public List<Student> getAll() throws SQLException {
        String getAll="select * from student;";
        ArrayList<Student> students = new ArrayList<>();

        try (Connection connection = DbConnection.getConnection();) {
            PreparedStatement preparedStatement = connection.prepareStatement(getAll);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                Student s=new Student();
                s.setId(resultSet.getInt("id"));
                s.setName(resultSet.getString("name"));
                s.setEmail(resultSet.getString("email"));
                students.add(s);
            }
//            int i = preparedStatement.executeUpdate();
//            System.out.println(i);

//            Iterator<Student> iterator = students.iterator();
//            while(iterator.hasNext()){
//                iterator.next();
//            }
        }
        return students;
    }

    @Override
    public void update(Student student) {

    }

    @Override
    public void delete(int id) {

    }
}
