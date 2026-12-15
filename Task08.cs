using System;

class Task08
{
    // 8. Հաշվեք հինգ թվերի միջին թվաբանականը:
    static void Main()
    {
        double sum = 0;
        for (int i = 1; i <= 5; i++)
        {
            Console.Write($"Մուտքագրեք {i}-րդ թիվը: ");
            sum += double.Parse(Console.ReadLine());
        }

        double average = sum / 5.0;
        Console.WriteLine($"Միջին թվաբանականը՝ {average}");
    }
}
