package org.misis.tp.ikn.laba7;

import org.hibernate.Session;
import org.misis.tp.ikn.laba7.entity.User;

import java.util.List;

public class UserService {

    public User createUser(String username) {
        try (Session session = SessionFactorySingleton.getInstance().openSession()) {
            session.beginTransaction();

            User user = new User();
            user.setUsername(username);

            session.persist(user);

            session.getTransaction().commit();
            return user;
        }
    }

    public User findUserById(Long id, boolean withOrders) {
        try (Session session = SessionFactorySingleton.getInstance().openSession()) {
            session.beginTransaction();

            User user = withOrders
                    ? session
                    .createQuery(
                            "SELECT u FROM User u LEFT JOIN FETCH u.orders WHERE u.id = :id",
                            User.class
                    )
                    .setParameter("id", id)
                    .getSingleResult()
                    : session.get(User.class, id);

            session.getTransaction().commit();
            return user;
        }
    }

    public List<User> findAll(boolean withOrders) {
        try (Session session = SessionFactorySingleton.getInstance().openSession()) {
            session.beginTransaction();

            List<User> users = withOrders
                    ? session.createQuery(
                    "SELECT DISTINCT u FROM User u LEFT JOIN FETCH u.orders",
                    User.class
            ).getResultList()
                    : session.createQuery("FROM User", User.class).getResultList();

            session.getTransaction().commit();
            return users;
        }
    }

    public User updateUser(User user) {
        try (Session session = SessionFactorySingleton.getInstance().openSession()) {
            session.beginTransaction();

            user = session.merge(user);

            session.getTransaction().commit();
            return user;
        }
    }

    public void deleteUser(Long id) {
        try (Session session = SessionFactorySingleton.getInstance().openSession()) {
            session.beginTransaction();
            session.remove(session.getReference(User.class, id));
            session.getTransaction().commit();
        }
    }
}
