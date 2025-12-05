package BuilderDesign;

public class User {
    private final String name ;
    private final String email ;

    private final int Id;

    public static class UserBuilder {
        String name ;
        String email ;

        int Id;



        public UserBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public UserBuilder setEmail(String email) {
            this.email = email;
            return this;
        }

        public UserBuilder setID(int ID) {
            this.Id = ID;
            return this;
        }

        public User build(){
            return new User(this);
        }
    }

    User(UserBuilder ub){
        this.name = ub.name;
        this.email = ub.email;
        this.Id = ub.Id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getID() {
        return Id;
    }
}
