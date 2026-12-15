using System;

class Task03
{
    // 3. Մուտքագրեք երկու ամբողջ թիվ և հաշվեք դրանց գումարը:
    static void Main()
    {
        Console.Write("Մուտքագրեք առաջին ամբողջ թիվը: ");
        int a = int.Parse(Console.ReadLine());

        Console.Write("Մուտքագրեք երկրորդ ամբողջ թիվը: ");
        int b = int.Parse(Console.ReadLine());

        int sum = a + b;
        Console.WriteLine($"Գումարը՝ {sum}");
    }
}
