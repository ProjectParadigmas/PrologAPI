package cr.ac.una.prologapi.controller;

import cr.ac.una.prologapi.service.PrologService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class PrologController {
    @Autowired
    PrologService prologService;

    @GetMapping("/sum")
    public Integer sumGet(@RequestParam Integer a,
                                      @RequestParam Integer b) {
        Integer result = prologService.suma(a.intValue(), b.intValue());
        return result;
    }


}
