using System;

class Task04
{
    // 4. Հաշվեք երկու թվերի արտադրյալը:
    static void Main()
    {
        Console.Write("Մուտքագրեք առաջին թիվը: ");
        double a = double.Parse(Console.ReadLine());

        Console.Write("Մուտքագրեք երկրորդ թիվը: ");
        double b = double.Parse(Console.ReadLine());

        double product = a * b;
        Console.WriteLine($"Արտադրյալը՝ {product}");
    }
}
