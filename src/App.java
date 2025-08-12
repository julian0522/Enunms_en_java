import Model.RolType;
import Model.User;

public class App {
    public static void main(String[] args) throws Exception {
        
        // Creamos un usuario con el rol de administrador
        var admin = new User("Julian", "julii2002@hotmail.com","Milulu12.", true, RolType.ADMIN);
        var maria = new User("Maria", "magiraldo27@hotmail.com", "Maria1234.");
        var juan = new User("Juan", "juancaldo27@hotmail.com", "juanria1234.");

        // Creamos un arreglo de usuarios para reccorerlo y poder identificar el rol de cada uno
        var userArray = new User[] { admin, maria, juan};
        for (int i = 0; i < userArray.length; i++) {

            var user = userArray[i];
            switch (user.getRol()) {
                case ADMIN:
                    System.out.printf("%s es el administrador del sistema%n", user.toString());
                    break;
                case CLIENT:
                    System.out.printf("%s es un cliente del sistema%n", user.toString());
                    break;
                case EMPLOYE:
                    System.out.printf("%s es un empledo del sistema%n", user.toString());
                    break;
                case PROVIDER:
                    System.out.printf("%s es el proveedor en el sistema%n", user.toString());
                    break;
                default:
                System.out.printf("%s su rol no existe en el sistema por favor contacte a soporte%n", user.toString());    
                    break;
            }
        }
    }
}
