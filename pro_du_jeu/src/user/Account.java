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
    public Account(){

    }
    public String getPassWord()
    {
        return this.passWord;
    }
    public String getEmail(){
        return this.email;
    }
}