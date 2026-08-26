public class Methods
{

    public static int[] placeInArray(int a, int b)
    {
        int[] array = {a, b};
        return array;
    }

    public static int sum(int a, int b)
    {
        return a + b;
    }

    public static void main(String[] args)
    {
        int[] result = placeInArray(50, 90);
        System.out.println(result[0]);
        System.out.println(result[1]);
    }

    public static void print(String[] array) 
    {
        for(int i = 0; i < array.length; i++)
        {
            System.out.println(array[i]);
        }
    }


}