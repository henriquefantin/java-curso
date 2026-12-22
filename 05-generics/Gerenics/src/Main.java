import dao.ClienteDAO;
import dao.GenericDAO;
import dao.UserDAO;
import domain.ClientDomain;
import domain.UserDomain;

public class Main {

    private static GenericDAO<Integer, UserDomain> userDAO = new UserDAO();

    private static GenericDAO<String, ClientDomain> clientDAO = new ClienteDAO();

    public static void main(String[] args) {
        System.out.println("--------- User DAO ---------");
        var user = new UserDomain(1, "João", 36);
        System.out.println(userDAO.count());
        System.out.println(userDAO.save(user));
        System.out.println(userDAO.findAll());
        System.out.println(userDAO.find(d -> d.getId().equals(1)));
        System.out.println(userDAO.find(d -> d.getId().equals(2)));
        System.out.println(userDAO.count());
        userDAO.delete(new UserDomain(-1, "", -1));
        userDAO.delete(user);
        System.out.println(userDAO.findAll());
        System.out.println(userDAO.count());


        System.out.println("--------- Client DAO ---------");
        var client = new ClientDomain("A", "José", 21);
        System.out.println(clientDAO.count());
        System.out.println(clientDAO.save(client));
        System.out.println(clientDAO.findAll());
        System.out.println(clientDAO.find(d -> d.getId().equals("A")));
        System.out.println(clientDAO.find(d -> d.getId().equals("B")));
        System.out.println(clientDAO.count());
        clientDAO.delete(new ClientDomain("", "", -1));
        clientDAO.delete(client);
        System.out.println(clientDAO.findAll());
        System.out.println(clientDAO.count());
    }
}
