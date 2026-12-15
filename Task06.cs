using System;

class Task06
{
    // 6. Հաշվեք շրջանի երկարությունը:
    static void Main()
    {
        Console.Write("Մուտքագրեք շրջանի շառավիղը (r): ");
        double r = double.Parse(Console.ReadLine());

        double circumference = 2 * Math.PI * r;
        Console.WriteLine($"Շրջանի երկարությունը՝ {circumference:F2}");
    }
}
