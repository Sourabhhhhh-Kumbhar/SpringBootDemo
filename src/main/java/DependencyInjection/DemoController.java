package DependencyInjection;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController
{

    // We only depend on the INTERFACE, not on EmailService directly.
    // The controller doesn't know (or care) which implementation it gets.
    private final MessageService messageService;

    // CONSTRUCTOR INJECTION:
    // Spring sees this constructor needs a MessageService, finds the
    // EmailService bean, and passes it in automatically.
    // Notice: there is no "new EmailService()" anywhere!
    public DemoController(MessageService messageService)
    {
        this.messageService = messageService;
    }

    // Visit: http://localhost:8080/send?msg=Hello
    // @RequestParam reads "msg" from the URL.
    @GetMapping("/send")
    public String send(@RequestParam String msg)
    {
        return messageService.send(msg);
    }
}
