package com.crimenet.ai;

import com.crimenet.casework.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/ai")
public class AIAnalysisController {
    private final PersonRepository persons;
    private final RelationshipRepository relationships;
    public AIAnalysisController(PersonRepository p,RelationshipRepository r){persons=p;relationships=r;}

    public record ConnectionIndicator(Long personId,String displayName,int recordedConnections,String explanation) {}
    public record AnalysisResult(int personRecords,int relationshipRecords,
                                 List<ConnectionIndicator> mostConnected,String limitation) {}

    @GetMapping("/analyze")
    public AnalysisResult analyze(){
        Map<Long,Integer> degree=new HashMap<>();
        for(PersonRecord p:persons.findAll()) degree.put(p.getId(),0);
        for(Relationship r:relationships.findAll()){
            degree.computeIfPresent(r.getPersonA().getId(),(k,v)->v+1);
            degree.computeIfPresent(r.getPersonB().getId(),(k,v)->v+1);
        }
        Map<Long,String> names=new HashMap<>();
        for(PersonRecord p:persons.findAll()) names.put(p.getId(),p.getDisplayName());
        List<ConnectionIndicator> top=degree.entrySet().stream()
            .sorted(Map.Entry.<Long,Integer>comparingByValue().reversed()).limit(5)
            .map(e->new ConnectionIndicator(e.getKey(),names.get(e.getKey()),e.getValue(),
                "Count of explicitly recorded links in this dataset; not a risk or guilt score."))
            .toList();
        return new AnalysisResult(persons.count(),relationships.count(),top,
            "Descriptive prototype only. Connection counts do not establish wrongdoing. Verify source records and use qualified human review.");
    }
}
