
// Lab6
// author Arsen Madi
// @version 1.0

// Divide grid into smaller grids taking then end, and then when adding grid consider all path that would connect to the grid

public static class Lab6
{
    public Lab6()
    {

    }

    public long SW_Recursive(int n, int m)
    {
        if( n == 0 || m == 0)
        {
            return 1;
        }
        else 
        {
            return  SW_Recursive(n - 1, m) + SW_Recursive(n, m - 1);
        }
    }
    
    public void RunRecursive(int n, int m)
    {
        System.out.println(SW_Recursive(n, m));
    }

    long SW_DynamicProg(int n, int m)
    {
         int arr[];

        if( n == 0 || m == 0)
        {
            return 1;
        }
        else if (arr[n] != null)
        {
            return arr[n];
        }
        else  
        { 
            arr[n] = 
            return SW_DynamicProg(n - 1, m) + SW_DynamicProg(n, m-1);
        }

    }

    void RunDynamicProg(int n, int m)
    {
         System.out.println(SW_DynamicProg(n, m));
    }
}

public static void main(String[] args)
{
    Lab6 lab = new Lab6();

    // Success
    lab.RunRecursive(1, 1);
    lab.RunRecursive(2, 2);
    lab.RunRecursive(3, 3);
    lab.RunRecursive(4, 4);
    lab.RunRecursive(5, 5);
    lab.RunRecursive(10, 10);
    lab.RunRecursive(15, 15);
    lab.RunRecursive(17, 17);

    // Takes a long time
    // lab.RunRecursive(20, 20);
    // lab.RunRecursive(21, 21);
    // lab.RunRecursive(22, 22);
    
    
    
}

