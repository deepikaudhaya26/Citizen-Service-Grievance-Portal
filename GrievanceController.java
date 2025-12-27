package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.service.GrievanceService;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {

    @Autowired
    private GrievanceService grievanceService;

    @PostMapping
    public ResponseEntity<Grievance> addGrievance(@RequestBody(required = false) Grievance grievance) {
        if (grievance == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(grievanceService.addGrievance(grievance), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Grievance>> getAllGrievances() {
        List<Grievance> list = grievanceService.getAllGrievances();
        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(list);
    }

    // @GetMapping("/{id}")
    // public ResponseEntity<Grievance> getGrievanceById(@PathVariable Long id) {
    //     return ResponseEntity.ok(grievanceService.getGrievanceById(id));
    // }
    

    @GetMapping("/{id}")
public ResponseEntity<?> getGrievanceById(@PathVariable Long id) {
    try {
        Grievance grievance = grievanceService.getGrievanceById(id);
        return ResponseEntity.ok(grievance);
    } catch (RuntimeException ex) {
        return new ResponseEntity<>("Grievance not found", HttpStatus.NOT_FOUND);
    }
}

    @PutMapping("/{id}")
    public ResponseEntity<Grievance> updateGrievance(@PathVariable Long id,
                                                     @RequestBody Grievance grievance) {
        return ResponseEntity.ok(grievanceService.updateGrievance(id, grievance));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteGrievance(@PathVariable Long id) {
        grievanceService.deleteGrievance(id);
        return ResponseEntity.ok("Grievance deleted");
    }
}













// package com.examly.springapp.controller;

// import java.util.*;


// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.DeleteMapping;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.examly.springapp.model.Grievance;
// import com.examly.springapp.service.GrievanceService;

//  @RestController
//  @RequestMapping("/api/grievances")
// public class GrievanceController {
//      @Autowired
//      private GrievanceService grievanceService;


//      @PostMapping
//      public ResponseEntity<Grievance> addGrievance(@RequestBody(required = false) Grievance grievance){
//        if(grievance == null){
//         return ResponseEntity.badRequest().build();
//        }
//         return new ResponseEntity<>(grievanceService.addGrievance(grievance),HttpStatus.CREATED);
//      }

//       @GetMapping
//       public ResponseEntity<List<Grievance>>  getAllGrievance(){
//         List<Grievance> list = grievanceService.getAllGrievance();
//         if(list.isEmpty()){
//             return ResponseEntity.noContent().build();
//         }
//         return ResponseEntity.ok(list);
//       }

//       @GetMapping("/{id}")
//       public ResponseEntity<?> getGrievanceById(@PathVariable Long id){
//         Grievance grievance = grievanceService.getGrievanceById(id);
//         if(grievance == null){
//             return ResponseEntity.notFound().build();
//         }
//         return ResponseEntity.ok(grievance);
//       }


//     @PutMapping("/{id}")
//     public ResponseEntity<Grievance> updateGrievanceById(@PathVariable Long id,@RequestBody Grievance grievance){
//         return ResponseEntity.ok(grievanceService.updateGrievanceById(id,grievance));
//     }


//   @DeleteMapping("/{id}")
//   public ResponseEntity<Void> deleteGrievance(@PathVariable Long id){
//     grievanceService.deleteGrievance(id);
//     return ResponseEntity.noContent().build();
//   }


// //   @GetMapping("/{id}")
// // public ResponseEntity<Grievance> getGrievanceById(@PathVariable Long id) {
// //     return grievanceService.getGrievanceById(id)
// //         .map(grievance -> ResponseEntity.ok(grievance))
// //         .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
// //         .body(null)); // or include a custom message if needed
// // }

// }
