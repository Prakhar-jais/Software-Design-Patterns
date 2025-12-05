package prototypePattern;

public class student implements Cloneable{
    String name;
    int aadharNo;

    String email;

    int age;

    @Override
    protected student clone() throws CloneNotSupportedException {
        return new student(this);
    }
    student(student st){
        this.name = st.name;
        this.aadharNo = st.aadharNo;
        this.age = st.age;
        this.email = st.email;

    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAadharNo() {
        return aadharNo;
    }

    public void setAadharNo(int aadharNo) {
        this.aadharNo = aadharNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    double salary;
}
