package factoryPattern;

public class AndroidDev implements Employee{
    @Override
    public int salary() {
        return 45000;
    }

    @Override
    public String designation() {
        return "Hii from AndroiDev..." ;
    }
}
