import java.util.Scanner;

public class Main {
    public static Book[] books = new Book[100];
public static int bookCounter = 0;
static Scanner input = new Scanner(System.in);
public static void main(String[] args) {
    addBook("okean", "zeynal");
    addBook("inkisaf", "anar");
    addBook("dunya", "kenan");
    addBook("baby", "rena");
    int secim;
    do {
        System.out.println("\n--- 📚 Kitabxana Sistemi ---");
        System.out.println("1. Bütün Kitabları Göstər");
        System.out.println("2. Yeni Kitab Əlavə Et");
        System.out.println("3. Kitab Götür (Borrow)");
        System.out.println("4. Kitab Qaytar (Return)");
        System.out.println("5. Statistikaya Bax");
        System.out.println("6. Çıxış");
        System.out.print("Seçiminizi daxil edin: ");
        secim = input.nextInt();
        input.nextLine();

        switch (secim) {
            case 1:
            showBook();
            break;
            case 2:
            System.out.println("kitab adi");
            String title = input.nextLine();
            System.out.println("yazici adi");
            String author = input.nextLine();
            addBook(title, author);
            break;
            case 3:
                System.out.println("almaq istediyin kitabi yaz");
                String borrowBook = input.nextLine();
                borrowBook(borrowBook);
                break;
                case 4:
               System.out.println("qaytarmaq istediyiniz kitabi yaz");
               String returnBook = input.nextLine();
               returnBook(returnBook);
                break;
                case 5:
                    statisBook();
                    break;
            case 6:
                System.out.println("cixis");
                break;
                default:
                    System.out.println("yalnis secim");

        }
    }while(secim != 6);



}
public static void addBook(String title, String author) {
    books[bookCounter] = new Book(title, author);
    bookCounter++;
    System.out.println("Book added"+title);
    }
    public  static void showBook() {
    if(bookCounter==0){
        System.out.println("kitab yoxdur");
     return;
    }
    for(int i= 0;i <bookCounter;i++){
        String status= books[i].isBorrowed ? "alinib": "alinmayib";
        System.out.println((i+1) + status  +  " "  + books[i].title +  "  " + "  " + books[i].author);

    }

    }
    public static void borrowBook(String title) {
    for(int i= 0;i <bookCounter;i++){
        if(books[i].title.equalsIgnoreCase (title)){
            if (!books[i].isBorrowed){
         books[i].isBorrowed = true;
                System.out.println("bu kitab alindi"+title);
            }
            else {
                System.out.println("bu kitab artiq alinib");
            }
            return;
        }

        }
        System.out.println("bu adli kitab yoxdur");

    }
    public static void returnBook (String title) {
    for(int i=0 ;i<bookCounter;i++){
        if(books[i].title.equalsIgnoreCase (title)){
        if (books[i].isBorrowed){
            books[i].isBorrowed = false;
            System.out.println("kitab qaytarildi"+ title);

        }
        else{
            System.out.println("bu kitab goturulmeyib");

        }
        return;
        }
        System.out.println("bu adli kitab yoxdur");
    }
    }
    public static void statisBook(){
    int Borrowed=0;
    for(int i= 0 ;i<bookCounter;i++){
    if (books[i].isBorrowed) {
        Borrowed++;
    }
    }
    int avaIlable =bookCounter-Borrowed;
        System.out.println("umumi kitab sayi"+bookCounter);
        System.out.println("alinan kitab sayi"+ Borrowed);
        System.out.println("movcud kitab sayi"+ avaIlable);
    }
    }

