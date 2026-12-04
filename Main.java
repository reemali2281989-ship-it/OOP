import java.util.Scanner;

public class Main {

  public static void main(String[] args) {

    Library library = new Library();

    Scanner input = new Scanner(System.in);

    int choice;

    do {

      System.out.println("\n===== LIBRARY MENU =====");
      System.out.println("1. Add Book");
      System.out.println("2. Add Magazine");
      System.out.println("3. Add DVD");
      System.out.println("4. Add Member");
      System.out.println("5. Borrow Item");
      System.out.println("6. Return Item");
      System.out.println("7. Show Catalog");
      System.out.println("8. Show Report");
      System.out.println("9. Exit");

      System.out.print("Enter choice: ");
      choice = input.nextInt();
      input.nextLine();

      try {

        switch (choice) {

          case 1:

            System.out.print("Book Title: ");
            String bookTitle = input.nextLine();

            System.out.print("Author: ");
            String author = input.nextLine();

            System.out.print("Pages: ");
            int pages = input.nextInt();
            input.nextLine();

            library.addItem(
                    new Book(
                            bookTitle,
                            author,
                            pages
                    )
            );

            System.out.println("Book Added Successfully!");
            break;

          case 2:

            System.out.print("Magazine Title: ");
            String magazineTitle =
                    input.nextLine();

            System.out.print("Issue Number: ");
            int issueNumber =
                    input.nextInt();

            input.nextLine();

            library.addItem(
                    new Magazine(
                            magazineTitle,
                            issueNumber
                    )
            );

            System.out.println("Magazine Added Successfully!");
            break;

          case 3:

            System.out.print("DVD Title: ");
            String dvdTitle =
                    input.nextLine();

            System.out.print("Runtime Minutes: ");
            int runtime =
                    input.nextInt();

            input.nextLine();

            library.addItem(
                    new DVD(
                            dvdTitle,
                            runtime
                    )
            );

            System.out.println("DVD Added Successfully!");
            break;

          case 4:

            System.out.print("Member ID: ");
            String memberId =
                    input.nextLine();

            System.out.print("Member Name: ");
            String memberName =
                    input.nextLine();

            System.out.print("Max Allowed: ");
            int maxAllowed =
                    input.nextInt();

            input.nextLine();

            library.addMember(
                    new Member(
                            memberId,
                            memberName,
                            maxAllowed
                    )
            );

            System.out.println("Member Added Successfully!");
            break;

          case 5:

            System.out.print("Member ID: ");
            String borrowMemberId =
                    input.nextLine();

            System.out.print("Item ID: ");
            String borrowItemId =
                    input.nextLine();

            library.borrowItem(
                    borrowMemberId,
                    borrowItemId
            );

            System.out.println("Item Borrowed Successfully!");
            break;

          case 6:

            System.out.print("Member ID: ");
            String returnMemberId =
                    input.nextLine();

            System.out.print("Item ID: ");
            String returnItemId =
                    input.nextLine();

            library.returnItem(
                    returnMemberId,
                    returnItemId
            );

            System.out.println("Item Returned Successfully!");
            break;

          case 7:

            library.listCatalog();

            break;

          case 8:

            library.printReport();

            break;

          case 9:

            System.out.println("Good Bye!");

            break;

          default:

            System.out.println("Invalid Choice!");
        }

      } catch (LibraryException e) {

        System.out.println(
                "Library Error: "
                        + e.getMessage()
        );

      } catch (Exception e) {

        System.out.println(
                "Error: "
                        + e.getMessage()
        );
      }

    } while (choice != 9);

    input.close();
  }
}