package com.example.widthcalc;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class WidthCalculatorController {

    @GetMapping("/width")
    public double getWidth(@RequestParam String series, @RequestParam String text) {
        FontSeries selectedSeries = series.equalsIgnoreCase("D") ? FontSeries.D : FontSeries.C;
        return WidthCalculatorService.calculateWidth(text, selectedSeries);
    }
}
