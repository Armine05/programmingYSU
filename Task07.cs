using System;

class Task07
{
    // 7. Փոխակերպեք կիլոմետրերը մղոնների:
    static void Main()
    {
        Console.Write("Մուտքագրեք հեռավորությունը կիլոմետրերով: ");
        double km = double.Parse(Console.ReadLine());

        double miles = km * 0.621371;
        Console.WriteLine($"{km} կմ = {miles:F4} մղոն");
    }
}
