package com.rels.avis.au;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("avis")
public class AvisController {

    @ResponseStatus(HttpStatus.OK)
    @GetMapping(produces=MediaType.APPLICATION_JSON_VALUE)
    public List<Avis> search() {
        return  List.of(
            new Avis("Debuter sur spring", "Amath",LocalDateTime.now()),
            new Avis("Formation sur spring", "Astou",LocalDateTime.now()));
    }


    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(consumes=MediaType.APPLICATION_JSON_VALUE)
    public void create( @RequestBody Avis avis) {

        
    } 
}
