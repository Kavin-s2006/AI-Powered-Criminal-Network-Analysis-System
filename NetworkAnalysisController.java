package com.crimenet.network;

import com.crimenet.casework.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/network")
public class NetworkAnalysisController {
    private final PersonRepository persons;
    private final RelationshipRepository relationships;
    public NetworkAnalysisController(PersonRepository p,RelationshipRepository r){persons=p;relationships=r;}

    public record Node(Long id,String label,String referenceCode) {}
    public record Edge(Long id,Long source,Long target,String relationshipType) {}
    public record Graph(List<Node> nodes,List<Edge> edges) {}

    @GetMapping("/graph")
    public Graph graph(){
        List<Node> nodes=persons.findAll().stream()
            .map(p->new Node(p.getId(),p.getDisplayName(),p.getReferenceCode())).toList();
        List<Edge> edges=relationships.findAll().stream()
            .map(r->new Edge(r.getId(),r.getPersonA().getId(),r.getPersonB().getId(),r.getRelationshipType())).toList();
        return new Graph(nodes,edges);
    }

    @GetMapping("/groups")
    public List<List<Long>> connectedGroups(){
        Map<Long,Set<Long>> adjacency=new HashMap<>();
        for(PersonRecord p:persons.findAll()) adjacency.put(p.getId(),new HashSet<>());
        for(Relationship r:relationships.findAll()){
            Long a=r.getPersonA().getId(),b=r.getPersonB().getId();
            adjacency.get(a).add(b);adjacency.get(b).add(a);
        }
        Set<Long> visited=new HashSet<>();List<List<Long>> groups=new ArrayList<>();
        for(Long start:adjacency.keySet()){
            if(visited.contains(start)) continue;
            List<Long> group=new ArrayList<>();Deque<Long> queue=new ArrayDeque<>();queue.add(start);visited.add(start);
            while(!queue.isEmpty()){
                Long current=queue.remove();group.add(current);
                for(Long next:adjacency.get(current)) if(visited.add(next)) queue.add(next);
            }
            if(group.size()>1) groups.add(group);
        }
        return groups;
    }
}
