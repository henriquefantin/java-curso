import dao.UserDAO;
import exception.EmptyStorageException;
import exception.UserNotFoundException;
import exception.ValidatorException;
import model.MenuOption;
import model.UserModel;
import validator.UserValidator;

import java.io.FileOutputStream;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    private final static UserDAO dao = new UserDAO();

    private final static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Bem vindo ao cadastro de usuários. ");
        while (true){
            System.out.println("Selecione a opção desejada:");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Atualizar");
            System.out.println("3 - Excluir");
            System.out.println("4 - Buscar por identificador");
            System.out.println("5 - Listar");
            System.out.println("0 - Sair");

            System.out.println("Opção: ");
            var userInput = scanner.nextInt();

            var selectedOption = MenuOption.values()[userInput -1];
            switch (selectedOption) {
                case SAVE -> {
                    try {
                        var user = dao.save(requestUserInfo(true));
                        System.out.printf("Usuário cadastrado %s", user);
                    } catch (ValidatorException ex) {
                        ex.printStackTrace();
                        System.out.println(ex.getMessage());
                    } finally {
                        System.out.println("\n__________________________________________\n");
                    }
                }
                case UPDATE -> {
                    try {
                        var user = dao.update(requestUserInfo(false));
                        System.out.printf("Usuário atualizado %s", user);
                    } catch (UserNotFoundException | EmptyStorageException ex) {
                        System.out.println(ex.getMessage());
                    } catch (ValidatorException ex) {
                        ex.printStackTrace();
                        System.out.println(ex.getMessage());
                    } finally {
                        System.out.println("\n__________________________________________\n");
                    }
                }
                case DELETE -> {
                    try {
                        dao.delete(requestId());
                        System.out.println("Usuário excluido");
                    } catch (UserNotFoundException | EmptyStorageException ex) {
                        System.out.println(ex.getMessage());
                    } finally {
                        System.out.println("\n__________________________________________\n");
                    }
                }
                case FIND_BY_YD -> {
                    try {
                        var id = requestId();
                        var users = dao.findById(id);
                        System.out.printf("Usuário com id %s: ", id);
                        System.out.println(users);
                    } catch (UserNotFoundException | EmptyStorageException ex) {
                        System.out.println(ex.getMessage());
                    } finally {
                        System.out.println("\n__________________________________________\n");
                    }
                }
                case FIND_ALL -> {
                    var users = dao.findAll();
                    System.out.println("Usuários cadastrados");
                    users.forEach(System.out::println);
                }
                case EXIT -> System.exit(0);
            }
        }
    }

    private static long requestId(){
        System.out.println("Informe o identificador do usuário");
        return scanner.nextLong();
    }

    private static UserModel requestUserInfo(boolean inserir) throws ValidatorException {
        long id = 0;
        if(!inserir){
            System.out.println("Informe o identificador do usuário");
            id = scanner.nextLong();
        }
        System.out.println("Informe o nome do usuário");
        var name = scanner.next();
        System.out.println("Informe o e-mail do usuário");
        var email = scanner.next();
        System.out.println("Informe a data de nascimento do usuário (dd/mm/yyyy)");
        var birthdayInput = scanner.next();

        var formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        var birthday = LocalDate.parse(birthdayInput, formatter);

        return validateInputs(id, name, email, birthday);
    }

    private static UserModel validateInputs(final long id, final String name, final String email, final LocalDate birthday) throws ValidatorException {
        var user = new UserModel(id, name, email, birthday);
        UserValidator.verifyModel(user);
        return user;
    }

}
