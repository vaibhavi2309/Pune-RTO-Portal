import java.util.Scanner;

public class Portal {
	void verify()
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your age:");
		int age = sc.nextInt();

        if(age >= 18 && age <= 75)
        {
            System.out.println("You are eligible for licence");
        }
        else
        {
            if(age < 18)
            {
                int y = 18 - age;
                System.out.println("You are currently not eligible for licence.");
                System.out.println("Please wait for " + y + " years to become eligible.");
            }
            else
            {
                System.out.println("You are not eligible to apply for a driving licence because your age exceeds the permitted limit of 75 years.");
            }
        }
	}
}
