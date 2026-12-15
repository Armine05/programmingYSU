using System;

class Task09
{
    // 9. Փոխանակեք երկու փոփոխականների արժեքները:
    static void Main()
    {
        Console.Write("Մուտքագրեք առաջին արժեքը (a): ");
        string a = Console.ReadLine();

        Console.Write("Մուտքագրեք երկրորդ արժեքը (b): ");
        string b = Console.ReadLine();

        string temp = a;
        a = b;
        b = temp;

        Console.WriteLine($"Փոխանակումից հետո՝ a = {a}, b = {b}");
    }
}
