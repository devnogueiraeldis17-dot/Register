package controller;
import model.RegisterModel;

import java.util.Scanner;
import java.util.ArrayList;


public class RegisterController {
    ArrayList<RegisterModel> list = new ArrayList<>();

    public void viewMenu() {
        System.out.println("*--------------------*");
        System.out.println("*Sistema de Cadastro*");
        System.out.println("*--------------------*");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Listar");
        System.out.println("3 - Atualizar");
        System.out.println("4 - Remover");
        System.out.println("*-------------------*");
    }

    public void validation(int option, Scanner sc) {
        switch (option) {
            case 1 -> register(sc);
            case 2 -> read();
            case 3 -> update(sc);
            case 4 -> delete(sc);
            default -> System.out.println("Opção Inválida!");
        }
    }

    public void register(Scanner sc) {
        System.out.println("Cadastro");
        System.out.println("Name: ");
        String name = sc.nextLine();

        System.out.println("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Mail: ");
        String mail = sc.nextLine();

        RegisterModel register = new RegisterModel(name, age, mail.toLowerCase());

        list.add(register);

        System.out.println("Cadastro realizado com sucesso!");
    }

    public void read() {

        if (list.isEmpty()) {
            System.out.println("Não há nenhum cadastro!");
        }

        System.out.println("*---Cadastros---*");

        for (RegisterModel r : list) {

            System.out.println("Id: " + r.getId() + " " +
                    "Name: " + r.getName() + " " +
                    "Age: " + r.getAge() + " " +
                    "Mail: " + r.getMail());
        }
    }

    public void update(Scanner sc) {
        if (list.isEmpty()) {
            System.out.println("Não há Cadastro!");
            return;
        }
        System.out.println("Insira o id que você deseja atualizar:");
        int idSearch = sc.nextInt();
        sc.nextLine();

        RegisterModel updateRegister = null;
        for (RegisterModel r : list) {
            if (r.getId() == idSearch) {
                updateRegister = r;

            }



        }
        if(updateRegister == null){
            System.out.println("Nenhum Cadastro!");
            return;
        }

        System.out.println("Id: " + updateRegister.getId() + " " +
                "Name: " + updateRegister.getName() + " " +
                "Age: " + updateRegister.getAge() + " " +
                "Mail: " + updateRegister.getMail()
        );

        System.out.println("Name: ");
        updateRegister.setName(sc.nextLine());

        System.out.println("Age: ");
        updateRegister.setAge(sc.nextInt());
        sc.nextLine();

        System.out.println("Mail");
        updateRegister.setMail(sc.nextLine().toLowerCase());

        System.out.println("Cadastro Atualizado com Sucesso!");
    }

    public void delete(Scanner sc) {
        if (list.isEmpty()) {
            System.out.println("Não há Cadastro!");
            return;
        }
        System.out.println("Insira o id que você deseja excluir:");
        int idSearch = sc.nextInt();
        sc.nextLine();

        RegisterModel removeRegister = null;
        for (RegisterModel r : list) {
            if (r.getId() == idSearch) {
                removeRegister = r;
                break;
            }

        }

        if (removeRegister == null) {
            System.out.println("Nenhum cadastro encontrado com ID " + idSearch);
            return;
        }

        // Mostra os dados do cadastro encontrado
        System.out.println("Id: " + removeRegister.getId() +
                " Name: " + removeRegister.getName() +
                " Age: " + removeRegister.getAge() +
                " Mail: " + removeRegister.getMail());

        System.out.println("Tem certeza que deseja excluir esse cadastro?S/N");
        String alt = sc.nextLine();

        switch (alt.toLowerCase()){
            case "s" -> {
                list.remove(removeRegister);
                System.out.println("Cadastro excluido com sucesso!");
            }
            case "n" ->
                    System.out.println("Nenhum cadastro excluído!");
            default ->
                    System.out.println("Opção errada!");


        }

    }
}