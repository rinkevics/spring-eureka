package lv.kauguri;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    @GetMapping("/info")
    public ResponseEntity<?> test() {
        return ResponseEntity.ok("test");
    }

}