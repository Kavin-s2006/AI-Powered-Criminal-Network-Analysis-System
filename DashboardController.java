package com.crimenet.dashboard;

import com.crimenet.casework.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final CaseRepository cases;
    private final PersonRepository persons;
    private final RelationshipRepository relationships;
    public DashboardController(CaseRepository c,PersonRepository p,RelationshipRepository r){
        cases=c;persons=p;relationships=r;
    }
    @GetMapping("/summary")
    public Map<String,Long> summary(){
        return Map.of("totalCases",cases.count(),"openCases",cases.countByStatus("OPEN"),
          "totalPersons",persons.count(),"recordedConnections",relationships.count());
    }
}
