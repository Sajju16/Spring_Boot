package com.ngp.first1;

import com.ngp.first1.extended.tracker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/track")
public class TrackerController {

    @Autowired
    private TrackerService ts;

    @PostMapping("/create")
    public ResponseEntity<tracker> createUser(@RequestBody tracker t) {
        return new ResponseEntity<>(ts.createTracker(t), HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public List<tracker> getAll() {
        return ts.getAll();
    }

    @GetMapping("/{id}")
    public tracker getById(@PathVariable int id) {
        return ts.getTracker(id);
    }

    @PutMapping("/update")
    public tracker update(@RequestBody tracker t) {
        return ts.updateTracker(t);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        return ts.deleteTracker(id);
    }

    @GetMapping("/page")
    public Page<tracker> getAllPages(@RequestParam int page, @RequestParam int size){
        return ts.getAllTrackerPages(page,size);
    }
}