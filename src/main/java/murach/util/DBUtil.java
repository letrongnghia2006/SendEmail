package murach.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBUtil {
    public static final EntityManagerFactory em = Persistence.createEntityManagerFactory("emailListJPA");

    public static EntityManagerFactory getEmFactory() {
        return em;
    }

}


