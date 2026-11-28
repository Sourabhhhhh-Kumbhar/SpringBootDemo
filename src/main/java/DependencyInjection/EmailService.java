package DependencyInjection;

import org.springframework.stereotype.Service;

@Service
public class EmailService implements MessageService
{
    @Override
    public String send(String message)
    {
        return "Email sent: " + message;
    }
}
