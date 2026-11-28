package DependencyInjection;

import org.springframework.stereotype.Service;

// @Service tells Spring: "Create ONE object of this class at startup
// and keep it ready. I'll ask for it when needed."
// Spring calls such objects "beans".
@Service
public class EmailService implements MessageService
{

    @Override
    public String send(String message)
    {
        return "Email sent: " + message;
    }
}
