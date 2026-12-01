package CalculatorApi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// Ye class web requests handle karti hai.
@RestController
// Is class ke saare URLs /calc se shuru honge.
@RequestMapping("/calc")
public class CalculatorController {

    // URL: /calc/add?a=10&b=5
    // @RequestParam URL ke "?a=10&b=5" wale hisse se values uthata hai.
    @GetMapping("/add")
    public String add(@RequestParam double a, @RequestParam double b) {
        return a + " + " + b + " = " + (a + b);
    }

    // URL: /calc/subtract?a=10&b=5
    @GetMapping("/subtract")
    public String subtract(@RequestParam double a, @RequestParam double b) {
        return a + " - " + b + " = " + (a - b);
    }

    // URL: /calc/multiply?a=10&b=5
    @GetMapping("/multiply")
    public String multiply(@RequestParam double a, @RequestParam double b) {
        return a + " * " + b + " = " + (a * b);
    }

    // URL: /calc/divide?a=10&b=5
    @GetMapping("/divide")
    public String divide(@RequestParam double a, @RequestParam double b) {
        // Zero se divide nahi kar sakte, isliye pehle check karte hain.
        if (b == 0) {
            return "Error: zero se divide nahi kar sakte!";
        }
        return a + " / " + b + " = " + (a / b);
    }

    // URL: /calc/square/7
    // Ye alag tareeka hai: @PathVariable URL ke path se value leta hai
    // (? ke bina). {n} ek khali jagah hai jisme tum number daloge.
    @GetMapping("/square/{n}")
    public String square(@PathVariable double n) {
        return n + " ka square = " + (n * n);
    }
}