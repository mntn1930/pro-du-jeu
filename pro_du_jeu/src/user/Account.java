package user;
public class Account
{
    String email;
    String passWord;

    public Account(String email, String passWord)
    {
        this.email= email;
        this.passWord = passWord;
    }
    public String getPassWord()
    {
        return this.passWord;
    }
}