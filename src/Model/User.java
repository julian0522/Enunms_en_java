package Model;

/**
 * Esta clase describe la informacion del usuario que ingresará al sistema.
 */
public class User {
    private String name;
    private String email;
    private String password;
    private Boolean active;
    private RolType role; // Corresponde a un enumerable que representa los diferentes tipos de roles que puede tener un usuario

    /**
     * Crear un objeto
     * @param name
     * @param email
     * @param password
     */
    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.active = true;
        this.role = RolType.CLIENT;
    }

    /**
     * Crea un nuevo objeto de tipo Usuario.
     * 
     * @param name Nombre del Usuario
     * @param email Correo Electronico
     * @param password Contraseña
     * @param active Identifica si el usuario se encuentra activo o no
     * @param role Representa el rol del usuario en el sistema. Puede ser ADMIN, PROVIDER, CLIENT, EMPLOYE, definidos en un enum
     */
    public User(String name, String email, String password, Boolean active, RolType role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.active = active;
        this.role = role;
    }

    // Getters
    public String getEmail() {
        return email;
    }

    /**
     * Retorna el nombre del usuario
     * 
     * @return Cadena que contiene el nombre del usuario.
     */
    public String getName() {
        return name;
    }

    public Boolean getActive() {
        return active;
    }

    public String getPassword() {
        return password;
    }

    public RolType getRol() {
        return role;
    }

    // Setters
    public void setPassword(String password) {
        this.password = password;
    }

    public void activatedUser(){
        this.active = true;
    }

    public void deactivate(){
        this.active = false;
    }

    public void setRole(RolType role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return getName();
    }
}
