package com.SpringbootStating.starting.services;

import com.SpringbootStating.starting.dto.EmployeeDto;
import com.SpringbootStating.starting.entities.EmployeEntity;
import com.SpringbootStating.starting.exceptions.ResourceNotFoundException;
import com.SpringbootStating.starting.repositories.EmployeeRepository;
import org.aspectj.util.Reflection;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

  private final  ModelMapper mapper;
    private final EmployeeRepository employeeRepository;
    public EmployeeService(EmployeeRepository employeeRepository,ModelMapper mapper){
        this.employeeRepository=employeeRepository;
        this.mapper=mapper;
    }

    public List<EmployeeDto> getAllEmployees() {
        List<EmployeEntity> employeEntity=employeeRepository.findAll();
 return employeEntity
         .stream()
         .map(employeEntity1 -> mapper.map(employeEntity1,EmployeeDto.class)).collect(Collectors.toUnmodifiableList());
    }

    public Optional<EmployeeDto> getEmployeeById(int id) {
//  EmployeEntity employeEntity=employeeRepository.findById(id);
//   return mapper.map(employeEntity,EmployeeDto.class);
        return employeeRepository.findById(id).map(EmployeEntity-> mapper.map(EmployeEntity,EmployeeDto.class));
    }


    public EmployeeDto createNewEmployee(EmployeeDto inputEmployee) {
   EmployeEntity toSaveEntity=mapper.map(inputEmployee,EmployeEntity.class);//here we save so we are mapping employeedto to entity class
        EmployeEntity employeEntity=employeeRepository.save(toSaveEntity);//it only take entity to save when get saved then we are going to amp it to dto
    return mapper.map(employeEntity,EmployeeDto.class);//
    }

    public EmployeeDto updateExsistingEmployeeById(int employeeId, EmployeeDto employeeDto) {
isExsistesById(employeeId);
  EmployeEntity employeEntity=mapper.map(employeeDto,EmployeEntity.class);
  employeEntity.setId(employeeId);
  EmployeEntity employeEntity1=employeeRepository.save(employeEntity);
  return mapper.map(employeEntity1,EmployeeDto.class);
  //we are using hash map concept here if present then update if not then create simply
    }
    public void isExsistesById(int employeeId){
        boolean exsists=employeeRepository.existsById(employeeId);
        if (!exsists)throw new ResourceNotFoundException("employee By this id is not present "+employeeId);
    }

    public boolean deleteById(int employeeId) {
   isExsistesById(employeeId);
        employeeRepository.deleteById(employeeId);


      return true;
    }

    public EmployeeDto updatePartitiallyEmployeeById(int id, Map<String, Object> updates) {
   isExsistesById(id);
    EmployeEntity employeEntity=employeeRepository.findById(id).get();
    //use of reflection
        updates.forEach((field,value)->{
            Field fieldToBeUpdated= ReflectionUtils.findField(EmployeEntity.class,field);
            fieldToBeUpdated.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpdated,employeEntity,value);
        });
        return mapper.map(employeeRepository.save(employeEntity),EmployeeDto.class);


    }
}
