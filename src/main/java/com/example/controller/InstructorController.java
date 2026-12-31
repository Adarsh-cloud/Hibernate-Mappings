package com.example.controller;

import com.example.DTO.InstructorDTO;
import com.example.dao.InstructorDAO;
import com.example.entity.Instructor;
import com.example.entity.InstructorDetail;
import com.example.exception.InstructorNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class InstructorController {

    private InstructorDAO instructorDAO;
    private ModelMapper modelMapper;

    @Autowired
    public InstructorController(InstructorDAO instructorDAO,@Qualifier(value = "instructorMapper") ModelMapper modelMapper) {
        this.instructorDAO = instructorDAO;
        this.modelMapper = modelMapper;
    }


    @GetMapping("/instructors")
    public ResponseEntity<List<InstructorDTO>> getAllInstructors(){
        return new ResponseEntity<>(instructorDAO.findAll().stream().map(n->modelMapper.map(n,InstructorDTO.class)).toList(), HttpStatus.OK);
    }

    @PostMapping("/instructors")
    public ResponseEntity<InstructorDTO> addInstructor(@RequestBody InstructorDTO instructorDTO){
        return new ResponseEntity<>(modelMapper.map(instructorDAO.save(modelMapper.map(instructorDTO,Instructor.class)),InstructorDTO.class),HttpStatus.CREATED);
    }

    @GetMapping("/instructors/{id}")
    public ResponseEntity<InstructorDTO> getInstructorById(@PathVariable  Long id){
        return new ResponseEntity<>(modelMapper.map(instructorDAO.findById(id).orElseThrow(()->new InstructorNotFoundException("Instructor with id :: "+id+" doesnt exists")),InstructorDTO.class),HttpStatus.OK);
    }

    @DeleteMapping("/instructors/{id}")
    public ResponseEntity<String> deleteInstructorByID(@PathVariable Long id){
        Instructor element = instructorDAO.findById(id).orElseThrow(() -> new InstructorNotFoundException("Instructor with id :: " + id + " doesnt exists"));
        instructorDAO.delete(element);
        return new ResponseEntity<>("Instructor with id :: "+id +" deleted successfully",HttpStatus.OK);
    }

    @PutMapping("/instructors/{id}")
    public ResponseEntity<String> updateInstructorById(@PathVariable Long id , @RequestBody InstructorDTO instructorDTO){
        Instructor element = instructorDAO.findById(id).orElseThrow(() -> new InstructorNotFoundException("Instructor with id :: " + id + " doesnt exists"));
        element.setFirstName(instructorDTO.getFirstName());
        element.setLastName(instructorDTO.getLastName());
        element.setEmail(instructorDTO.getEmail());

        InstructorDetail instructorDetails = element.getInstructorDetail();
        if(instructorDetails!=null && instructorDTO.getInstructorDetail()!=null){
            instructorDetails.setHobby(instructorDTO.getInstructorDetail().getHobby());
            instructorDetails.setYoutubeChannel(instructorDTO.getInstructorDetail().getYoutubeChannel());
        }
        else if (instructorDetails==null  && instructorDTO.getInstructorDetail()!=null){
            instructorDetails=modelMapper.map(instructorDTO.getInstructorDetail(),InstructorDetail.class);
            element.setInstructorDetail(instructorDetails);
        }
       instructorDAO.save(element);
       return new ResponseEntity<>("Instructor with id :: "+id +" updated successfully",HttpStatus.OK);
    }
}
