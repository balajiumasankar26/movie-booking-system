public class Auth {
    public boolean authentication(User user,String password){
        return user.getPassword().equals(password);
    }
}
