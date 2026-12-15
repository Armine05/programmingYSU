using System;

class Task10
{
    // 10. Որոշեք՝ թիվը զույգ է, թե կենտ:
    static void Main()
    {
        Console.Write("Մուտքագրեք ամբողջ թիվ: ");
        int num = int.Parse(Console.ReadLine());

        if (num % 2 == 0)
        {
            Console.WriteLine($"{num}-ը զույգ թիվ է:");
        }
        else
        {
            Console.WriteLine($"{num}-ը կենտ թիվ է:");
        }
    }
}
