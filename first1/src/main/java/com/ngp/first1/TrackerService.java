package com.ngp.first1;

import com.ngp.first1.extended.tracker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrackerService {

    @Autowired
    private TrackerRepository tr;

    // Create
    public tracker createTracker(tracker t) {
        return tr.save(t);
    }

    // Read All
    public List<tracker> getAll() {
        return tr.findAll();
    }

    // Read By Id
    public tracker getTracker(int id) {
        return tr.findById(id).orElse(null);
    }

    // Update
    public tracker updateTracker(tracker t) {
        return tr.save(t);
    }

    // Delete
    public String deleteTracker(int id) {
        tr.deleteById(id);
        return "Tracker Deleted Successfully";
    }

    public Page<tracker> getAllTrackerPages(int page, int size){
        Pageable pg=PageRequest.of(page,size);
        return tr.findAll(pg);
    }
}