import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BinarySearchTree tree = new BinarySearchTree();
        int choice;

        do {
            System.out.println("\n1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Search");
            System.out.println("4. In-order");
            System.out.println("5. Pre-order");
            System.out.println("6. Post-order");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value: ");
                    tree.insert(scanner.nextInt());
                    break;
                case 2:
                    System.out.print("Enter value: ");
                    tree.delete(scanner.nextInt());
                    break;
                case 3:
                    System.out.print("Enter value: ");
                    System.out.println(tree.search(scanner.nextInt()) ? "Found" : "Not found");
                    break;
                case 4:
                    tree.inOrder();
                    break;
                case 5:
                    tree.preOrder();
                    break;
                case 6:
                    tree.postOrder();
                    break;
                case 0:
                    System.out.println("Goodbye");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 0);

        scanner.close();
    }
}
