import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
public class ExpenseTracker{
    private static ArrayList<Expenses> expenses=new ArrayList<>();
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        loadFromFile();

        while(true){
            System.out.println("\n1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Total Expense");
            System.out.println("4. Category wise Expense");
            System.out.println("6. Sort Expense");
            System.out.println("7. Filter expenses by category");
            System.out.println("8. Exit");

            System.out.print("Enter your choice:");
            int choice=sc.nextInt();

            sc.nextLine();

            switch(choice){
                case 1:
                    addExpense(sc);
                    break;
                case 2: 
                    viewExpenses();
                    break;
                case 3:
                    totalExpense();
                    break;
                case 4:
                    categoryWise();
                    break;
                case 6:
                    sortExpenses();
                    break;
                case 7:
                    filterByCategory(sc);
                    break;
                case 8:
                    System.out.println("Exiting..");
                    return;
                default:
                    System.out.println("Invalid Choice");
            }

        }
    }

    static void addExpense(Scanner sc){
        System.out.print("Enter category: ");
        String category = sc.nextLine();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter date (dd-mm-yyyy): ");
        String date = sc.nextLine();

        expenses.add(new Expenses(category, amount, date));
        saveToFile();

        System.out.println("Expense added!");
    }

    static void viewExpenses(){
        if(expenses.isEmpty()){
            System.out.println("No expenses found.");
            return;
        }

        for(Expenses e:expenses){
            System.out.println(e.category+" | "+ e.amount+" | "+e.date+" | ");
        }
    }

    static void totalExpense(){
        double total=0;

        for(Expenses e: expenses){
            total+=e.amount;
        }

        System.out.println("Total Expense: "+total);
    }

    static void categoryWise(){
        HashMap<String, Double>hm=new HashMap<>();
        for(Expenses e:expenses){
            hm.put(e.category,hm.getOrDefault(e.category,0.0)+ e.amount);
        }

        for(String key:hm.keySet()){
            System.out.println(key+" : "+hm.get(key));
        }
    }

    static void sortExpenses() {
        expenses.sort((a, b)->Double.compare(a.amount,b.amount));
        System.out.println("Sorted by amount:");
        viewExpenses();
    }

    static void filterByCategory(Scanner sc) {
        System.out.print("Enter category: ");
        String cat = sc.nextLine();

        boolean found = false;

        for (Expenses e:expenses) {
            if (e.category.equalsIgnoreCase(cat)) {
                System.out.println(e.category + " | " + e.amount + " | " + e.date);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No expenses found for this category.");
        }
    }

    static void saveToFile() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("expenses.txt"));

            for (Expenses e : expenses) {
                bw.write(e.category + "," + e.amount + "," + e.date);
                bw.newLine();
            }

            bw.close();
        } catch (IOException e) {
            System.out.println("Error saving file");
        }
    }

    static void loadFromFile() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("expenses.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String category = parts[0];
                double amount = Double.parseDouble(parts[1]);
                String date = parts[2];

                expenses.add(new Expenses(category, amount, date));
            }

            br.close();
        } catch (IOException e) {
            System.out.println("No previous data found.");
        }
    }
    
}