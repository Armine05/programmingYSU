using System;

class Task05
{
    // 5. Հաշվեք շրջանի մակերեսը:
    static void Main()
    {
        Console.Write("Մուտքագրեք շրջանի շառավիղը (r): ");
        double r = double.Parse(Console.ReadLine());

        double area = Math.PI * r * r;
        Console.WriteLine($"Շրջանի մակերեսը՝ {area:F2}");
    }
}
