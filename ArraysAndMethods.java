public class ArraysAndMethods
{
    public static void main (String[] args)
    {
    int[] grades = {71, 64, 81, 92, 74};
    int num = countAbove(grades, 75);
    System.out.println("Number of grades above 75: " + num);
    }

    public static int countAbove(int[] array, int threshold)
    {
        int count = 0;
        
        for(int i = 0; i < array.length ; i++)
        {
            if(array[i] > threshold)
            {
                count++;
            }
        
        }
        return count;
    }



}