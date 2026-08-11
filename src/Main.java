import food_order_system.Food;
import food_order_system.FoodDao;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
            FoodDao dao = new FoodDao();
            while(true){
                System.out.println("==========FOOD ORDERING SYSTEM=========");
                System.out.println("1.ADD FOOD");
                System.out.println("2.VIEW FOOD");
                System.out.println("3.SEARCH FOOD");
                System.out.println("4.UPDATE PRICE");
                System.out.println("5.DELETE FOOD");
                System.out.println("6.EXIT");
                System.out.println("ENTER THE CHOICE");

                int choice=sc.nextInt();
                switch (choice){
                    case 1:
                        System.out.println("FOOD ID :");
                        int id=sc.nextInt();
                        sc.nextLine();
                        System.out.println("FOOD NAME:");
                        String name=sc.nextLine();
                        System.out.println("Food CATEGORY:");
                        String  category=sc.nextLine();
                        System.out.println("PRICE:");
                        double price=sc.nextDouble();
                        dao.addFood(new Food(id,name,category,price));
                        break;

                    case 2:
                        dao.show();
                        break;
                    case 3:
                        System.out.println("enter the food id:");
                        id=sc.nextInt();
                        dao.searchFood(id);
                        break;
                    case 4:
                        System.out.println("update id:");
                        id=sc.nextInt();
                        System.out.println("New Price");
                        price=sc.nextDouble();
                        dao.updatefood(id,price);
                        break;
                    case 5:
                        System.out.println("delete food:");
                        id=sc.nextInt();
                        dao.deleteFood(id);
                        break;
                    case 6:
                        System.out.println("Thank You");
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice");

                }
            }

    }
}