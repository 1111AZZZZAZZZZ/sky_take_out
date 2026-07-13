package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.entity.Employee;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface EmployeeMapper {


    Page<Employee> pageQuery(EmployeePageQueryDTO employeePageQueryDTO);

    /**
     * 根据用户名查询员工
     * @param username
     * @return
     */
    @Select("select * from employee where username = #{username}")
    Employee getByUsername(String username);

    @Insert("INSERT INTO employee(name,username,password,phone,sex,id_number,create_time,create_user,update_time,update_user)" +
            " values " +
            "(#{name},#{username},#{password},#{phone},#{sex},#{idNumber},#{createTime},#{createUser},#{updateTime},#{updateUser});")
    @AutoFill(value = OperationType.INSERT)
    void insert(Employee employee);


//    void update(Employee employee);

    @Select("select * from employee where id = #{id}")
    Employee searchById(Long id);

    @AutoFill(value = OperationType.UPDATE)
    void update(Employee employee);
}
