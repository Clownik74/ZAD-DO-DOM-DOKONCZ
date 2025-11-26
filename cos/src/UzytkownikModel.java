public class UzytkownikModel {
    public boolean walidujLogowanie(String user, String pass) {
        try {
            Thread.sleep(2500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        return user.equals("wojtek") && pass.equals("haslo123");
    }
}