package factoryPattern;

public class WebDeveloper implements Employee{
    @Override
    public int salary() {
        return 35000;
    }

    @Override
    public String designation() {
        return "Hii from web Dev";
    }
}
