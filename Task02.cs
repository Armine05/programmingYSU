using System;

class Task02
{
    // 2. Մուտքագրեք օգտատիրոջ անունը և արտածեք ողջույնի հաղորդագրություն:
    static void Main()
    {
        Console.Write("Մուտքագրեք Ձեր անունը: ");
        string name = Console.ReadLine();
        Console.WriteLine($"Բարև, {name}!");
    }
}
