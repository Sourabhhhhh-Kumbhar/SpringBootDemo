package DependencyInjection;

// An interface is a "contract": it says WHAT should be done,
// but not HOW. Different classes can do it in different ways.

public interface MessageService
{
    String send(String message);
}
