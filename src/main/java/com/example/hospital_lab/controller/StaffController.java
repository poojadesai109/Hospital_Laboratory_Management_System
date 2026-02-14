package com.example.hospital_lab.controller;

import com.example.hospital_lab.model.Staff;
import com.example.hospital_lab.repository.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff")
@CrossOrigin("*")
public class StaffController {

    @Autowired
    private StaffRepository staffRepository;

    @GetMapping
    public List<Staff> getAllStaff() {
        return staffRepository.findAll();
    }

    @PostMapping
    public String addStaff(@RequestBody Staff staff) {
        staffRepository.save(staff);
        return "Staff added successfully";
    }

    @PutMapping("/{id}")
    public String updateStaff(@PathVariable Long id, @RequestBody Staff updatedStaff) {
        return staffRepository.findById(id)
                .map(staff -> {
                    staff.setName(updatedStaff.getName());
                    staff.setRole(updatedStaff.getRole());
                    staff.setDepartment(updatedStaff.getDepartment());
                    staff.setShift(updatedStaff.getShift());
                    staff.setContact(updatedStaff.getContact());
                    staffRepository.save(staff);
                    return "Staff updated successfully";
                })
                .orElse("Staff not found");
    }

    @DeleteMapping("/{id}")
    public String deleteStaff(@PathVariable Long id) {
        staffRepository.deleteById(id);
        return "Staff deleted successfully";
    }
}
