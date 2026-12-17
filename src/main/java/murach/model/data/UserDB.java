package murach.model.data;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import murach.model.business.User;
import murach.util.DBUtil;

public class UserDB {
    public static int Insert (User user) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();
        try {
            trans.begin();
            em.persist(user);
            trans.commit();
        } catch (Exception ex) {
            System.out.println(ex);
            trans.rollback();
            return 0 ;
        } finally {
            em.close();
        }
        return 1;
    }

    public static int Update (User user)  {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();

        String qString  = "UPDATE User u SET " +
                "u.firstName = :firstName" +
                ", u.lastName = :lastName" +
                " where u.email = :email";

        Query query = em.createQuery(qString);
        query.setParameter("email", user.getEmail());
        query.setParameter("firstName", user.getFirstName());
        query.setParameter("lastName", user.getLastName());

        int count = 0;


        try {
            trans.begin();
            count = query.executeUpdate();
            trans.commit();

        }catch (Exception e){
            System.out.println(e);
            trans.rollback();
            return 0;
        }finally {
            em.close();
        }
        return count;
    }

    public static int Delete (User user)  {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();
        String qString = "DELETE FROM User u WHERE u.email = :email ";
        Query query = em.createQuery(qString);
        query.setParameter("email", user.getEmail());
        int count = 0;

        try {
            trans.begin();
            count = query.executeUpdate();
            trans.commit();
        }catch (Exception e){
            System.out.println(e);
            trans.rollback();
            return 0;
        }finally {
            em.close();
        }
        return count;

    }

    public static boolean emailExist (String email) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        String qString = "SELECT u FROM User u WHERE u.email = :email";

        TypedQuery<User> query = em.createQuery(qString, User.class);
        query.setParameter("email", email);

        boolean emailExist = false;
        User user = null;
        try {
            user = query.getSingleResult();
            if(user != null) {
                return true;
            }
        }catch  (Exception e) {
            System.out.println(e);
            return false;
        }finally {
            em.close();
        }
        return emailExist;

    }

    public static  User getUser (String email) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        String qString = "SELECT u FROM User u WHERE u.email = :email ";
        TypedQuery<User> query = em.createQuery(qString, User.class);
        query.setParameter("email", email);

        User user = null;
         try {
             user = query.getSingleResult();
         }catch  (Exception e) {
             System.out.println(e);
             return null;
         }finally {
             em.close();
         }

         return user;
    }

}
