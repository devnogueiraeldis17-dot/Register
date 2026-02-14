package model;
import java.util.concurrent.atomic.AtomicInteger;

public class RegisterModel {
    private static final AtomicInteger conter = new AtomicInteger();//Instanciando conter
    private final int id;
    private String name;
    private int age;
    private String mail;

    //Construtor
    public RegisterModel(String name, int age, String mail){
        this.id = conter.incrementAndGet(); //Autoincrementa ao criar um objeto
        this.name = name;
        this.age = age;
        this.mail = mail;
    }
    //Encapsulamento(Métodos Getters e Setters)
    public int getId() {
        return id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }
}
