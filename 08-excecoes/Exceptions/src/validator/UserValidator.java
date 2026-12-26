package validator;

import exception.ValidatorException;
import model.UserModel;

public class UserValidator {

    public UserValidator() {
    }

    public static void verifyModel(final UserModel model) throws ValidatorException {
        if(stringIsEmpty(model.getName())) throw new ValidatorException("Informe um nome válido");
        if(model.getName().length() <= 1) throw new ValidatorException("O nome deve ter mais que 1 caracter");

        if(stringIsEmpty(model.getEmail())) throw new ValidatorException("Informe um e-mail válido");
        if(!model.getEmail().contains("@") || !model.getEmail().contains(".")) throw new ValidatorException("Informe um e-mail válido");
    }

    private static boolean stringIsEmpty(final String value){
        return value == null || value.isBlank();
    }
}
