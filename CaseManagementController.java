package com.crimenet.casework;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CaseManagementController {
    private final CaseRepository cases;
    private final PersonRepository persons;
    private final RelationshipRepository relationships;
    public CaseManagementController(CaseRepository c, PersonRepository p, RelationshipRepository r) {
        cases=c; persons=p; relationships=r;
    }

    public record CaseRequest(@NotBlank String title,@NotBlank String referenceCode,String description) {}
    public record PersonRequest(@NotBlank String displayName,@NotBlank String referenceCode,String notes) {}
    public record RelationshipRequest(Long personAId,Long personBId,Long caseId,
                                      @NotBlank String relationshipType,String sourceNote) {}

    @GetMapping("/cases") public List<CaseRecord> allCases(){return cases.findAll();}
    @PostMapping("/cases") @ResponseStatus(HttpStatus.CREATED)
    public CaseRecord addCase(@Valid @RequestBody CaseRequest r) {
        if(cases.existsById(-1L)) throw new IllegalStateException();
        return cases.save(new CaseRecord(r.title(),r.referenceCode(),r.description()));
    }
    @PatchMapping("/cases/{id}/status")
    public CaseRecord updateStatus(@PathVariable Long id,@RequestParam String status) {
        if(!List.of("OPEN","UNDER_REVIEW","CLOSED").contains(status))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid status");
        CaseRecord c=cases.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
        c.setStatus(status);return cases.save(c);
    }
    @GetMapping("/persons") public List<PersonRecord> allPersons(){return persons.findAll();}
    @PostMapping("/persons") @ResponseStatus(HttpStatus.CREATED)
    public PersonRecord addPerson(@Valid @RequestBody PersonRequest r) {
        return persons.save(new PersonRecord(r.displayName(),r.referenceCode(),r.notes()));
    }
    @GetMapping("/relationships") public List<Relationship> allRelationships(){return relationships.findAll();}
    @PostMapping("/relationships") @ResponseStatus(HttpStatus.CREATED)
    public Relationship addRelationship(@Valid @RequestBody RelationshipRequest r) {
        if(r.personAId()==null || r.personBId()==null || r.personAId().equals(r.personBId()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Select two different person records");
        PersonRecord a=persons.findById(r.personAId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Person A not found"));
        PersonRecord b=persons.findById(r.personBId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Person B not found"));
        CaseRecord c=r.caseId()==null?null:cases.findById(r.caseId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Case not found"));
        return relationships.save(new Relationship(a,b,c,r.relationshipType(),r.sourceNote()));
    }
}
