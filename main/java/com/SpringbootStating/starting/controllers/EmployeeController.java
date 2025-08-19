package com.SpringbootStating.starting.controllers;

import com.SpringbootStating.starting.advices.GlobalExceptionHandler;
import com.SpringbootStating.starting.dto.EmployeeDto;
import com.SpringbootStating.starting.entities.EmployeEntity;
import com.SpringbootStating.starting.exceptions.ResourceNotFoundException;
import com.SpringbootStating.starting.repositories.EmployeeRepository;
import com.SpringbootStating.starting.services.EmployeeService;
import jakarta.validation.Valid;
import org.hibernate.annotations.NotFound;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
/**=============================================================================================
 *
 *
 *=======================================================================================================*/
    private final EmployeeService employeeService;
   /**=============================================================================================
   **
    *
   *
   *=======================================================================================================*/
    public EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }
    /**=============================================================================================
     ** here we have to send the status code of 200 ok for that is the method of ResponseEntity
     *and we will get n no of employees so we will take list and retrun type is employeedto
     * method name is getAllEmployees
     * we call the employeeService method that s get all employees method and stores on the refrence of employee dto as it returns
     *then return response entity method ok with employeedto
     *=======================================================================================================*/

    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees(){
        List<EmployeeDto> employeeDto=employeeService.getAllEmployees();
        return ResponseEntity.ok(employeeDto);
    }
/**==================================================================================================================
     *
     *
*======================================================================================================================== */
    @GetMapping("/{employeeId}")
    public ResponseEntity<EmployeeDto> getEmployById( @Valid @PathVariable int employeeId){
       Optional< EmployeeDto> employeeDto=employeeService.getEmployeeById(employeeId);
//
//        return employeeDto.map(employeeDto1 -> ResponseEntity.ok(employeeDto1)).orElse
//
//         if (employeeDto==null)return ResponseEntity.notFound().build();
//    return ResponseEntity.ok(employeeDto);
        return employeeDto.map(employeeDto1 -> ResponseEntity.ok(employeeDto1)).orElseThrow(()->new ResourceNotFoundException("Employee not found by  this id : "+employeeId));
    }

 /**==============================================================================================================================================================
     * this method is used to handle the exception for the getEmployee by id
     * @ExceptionHandler is used to throw an exception for particular method
  * NoSuchElementException is a class
  * create public type method and resturn type is response entity takes <string>onl allowed
  * method name noSuchElementFoundwhic catches the NoSuchchElementException exception object
  * then return new ResposeEntity ==(ResponseEntity<String> abc=new ResponseEntity<>(pass message, provide statuscode);
  * ==================only for one ========
 *===================================================================================================================================================================== */

//    @ExceptionHandler(NoSuchElementException.class)
//    public ResponseEntity <String> noSuchElementFound(NoSuchElementException exception){
//    return new ResponseEntity<>("Employee not found", HttpStatus.NOT_FOUND);
//    }
/**============================================================================================================================================================================
     * post mapping for creating new employee
     * we will put validations on the fields and after that we will get exception also if user dosent met thst requierment
*==================================================================================================================================* */
    @PostMapping
    public ResponseEntity<EmployeeDto> createNewEmployee(@Valid @RequestBody  EmployeeDto employeeDto){
    EmployeeDto employeeDto1= employeeService.createNewEmployee(employeeDto);


    return new ResponseEntity<>(employeeDto1, HttpStatus.CREATED);
    }
/**===============================================================================================================================================
*put mapping by targeting emloyee by id then update if not then we have to throwgh an exception
 *
*
 *========================================================================================================================================================= */
    @PutMapping(path="/{employeeId}")
    public ResponseEntity<EmployeeDto> updateExsistingEmployeeId(@Valid @RequestBody  EmployeeDto employeeDto,@PathVariable int employeeId){
        return ResponseEntity.ok(employeeService.updateExsistingEmployeeById(employeeId,employeeDto));
    }
    /**
     * it is used to delete the employee by id so we have to do so we have to throw an exception if the user is not present by that id
     *
     * */
    @DeleteMapping(path="/{employeeId}")
    public ResponseEntity<Boolean> deleteById( @Valid @PathVariable int employeeId){
     boolean gotDeletedById= employeeService.deleteById(employeeId);
     if(gotDeletedById)return ResponseEntity.ok(true);
     return ResponseEntity.notFound().build();
    }
    /**
     * we will update partially an employee but there will be two types of exceptions one will be the validation type dosent meet and second one will be the employee dosent present by that id
     *
     * */
    @PatchMapping(path="/{id}")
    public ResponseEntity<EmployeeDto> updatePartitiallyEmployeeById(@Valid @RequestBody  Map<String,Object> updates,@PathVariable int id){
        EmployeeDto employeeDto= employeeService.updatePartitiallyEmployeeById(id,updates);
        if (employeeDto==null)return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employeeDto);
    }
 /***========================================================================================================================================*
*
*
*
*==================================================================================================================================*/

}
/**
 *  Controller layer for handling employee-relatted http requests.
 *  we can define methods to handle various endpoints such as GET,POST,PUT,DELETE.(THESE ARE EXAMPLES)OR WE CAN SAY API ENDPOINTS.
 * WE CAN ADD MORE METHODS TO HANDLE DIFERENT EMPLOYEE OPERATIONS SUCESSFULLY.
 * DATA WILL COME IN THE FORM OF DTO
 * ANNOTATIONS WE ARE GOING TO USE HERE ARE @RESTCONTROLLER,@GETMAPPING,@POSTmAPPING,@PUTMAPPING,@DELETEMAPPING,AND @PATHVARIABLE.@REQUESTbODY,@REQUESTPARAM,@CONTROLLERADVICE,@RESPONSESTATUS,@EXCEPTIONHANDLING,@VALIDATED,@VALID,@MODELATTRIBUTE,@INITBINDER,@CROSSORIGIN,@RESPONSEBODY.
 *
 *
 *
 *
 *
 * */

//    @GetMapping
//    public String getMessage(){
//        return "this is the scret message from employee controller";
//    }
//    @GetMapping(path="/employees")
//    public EmployeeDto getEmployee(){
//        return new EmployeeDto("hamza",1,"backend Developer","Noida","hamz@gmail.com",12,"6006948885");
//
//    }
//
//

//    private final EmployeeRepository employeeRepository;
//
//    public EmployeeController (@Autowired EmployeeRepository employeeRepository){
//        this.employeeRepository=employeeRepository;
//    }
//    @GetMapping(path="/{id}")
//    public EmployeEntity getEmployeeById(@PathVariable(name="id")int id){
//        return employeeRepository.findById(id).orElse(null);//there is and errror it returns an optional type, present in util package,we can use orElseThrow()method to handle the case when the employee is not found
//    }
//
//    @GetMapping
//    public List<EmployeEntity> getAllEmployees(){
//        return employeeRepository.findAll();
//    }
//
//
//@PostMapping
//    public EmployeEntity createNewEmployee(@RequestBody EmployeEntity employeEntity){
//        return employeeRepository.save(employeEntity);
//}

//private final EmployeeService employeeService;
//public EmployeeController(EmployeeService employeeService){
//    this.employeeService=employeeService;
//}
//