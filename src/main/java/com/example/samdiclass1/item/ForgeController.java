package com.example.samdiclass1.item;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/forge")
@RequiredArgsConstructor
public class ForgeController {

    private final ForgeService forgeService;

    @PostMapping
    public void createItem(@RequestBody CreateitemRequest request) {
        forgeService.createItem(request);
    }

    @GetMapping
    public RemResponse findItemByName(@RequestParam String name) {
        return forgeService.findItemByName(name);
    }

    @DeleteMapping
    public void deleteItem(@RequestParam String name) {
        forgeService.deleteItem(name);
    }
}

