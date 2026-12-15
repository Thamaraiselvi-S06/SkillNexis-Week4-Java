class User
{
    String userName;
    int userId;

    void borrowBook()
    {
        System.out.println(userName + " borrowed a book");
    }

    void returnBook()
    {
        System.out.println(userName + " returned a book");
    }
}