package org.misis.tp.ikn.laba7;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.misis.tp.ikn.laba7.entity.Order;
import org.misis.tp.ikn.laba7.entity.User;

import java.util.Objects;
import java.util.Properties;

import static org.hibernate.cfg.JdbcSettings.DIALECT;
import static org.hibernate.cfg.JdbcSettings.JAKARTA_JDBC_DRIVER;
import static org.hibernate.cfg.JdbcSettings.JAKARTA_JDBC_PASSWORD;
import static org.hibernate.cfg.JdbcSettings.JAKARTA_JDBC_URL;
import static org.hibernate.cfg.JdbcSettings.JAKARTA_JDBC_USER;
import static org.hibernate.cfg.JdbcSettings.SHOW_SQL;

// паттерн Синглтон
public class SessionFactorySingleton {

    private static SessionFactory INSTANCE;

    public static SessionFactory getInstance() {
        if (Objects.isNull(INSTANCE)) {
            INSTANCE = initInstance();
        }

        return INSTANCE;
    }

    private static SessionFactory initInstance() {
        Properties properties = new Properties();
        // H2 in-memory
        properties.put(DIALECT, "org.hibernate.dialect.H2Dialect");
        properties.put(JAKARTA_JDBC_DRIVER, "org.h2.Driver");
        properties.put(JAKARTA_JDBC_USER, "root");
        properties.put(JAKARTA_JDBC_PASSWORD, "password");
        properties.put(JAKARTA_JDBC_URL, "jdbc:h2:mem:test");
        // автоматически создаёт/дропает таблицы по сущностям
        properties.put("hibernate.hbm2ddl.auto", "create-drop");
        // логируем SQL в консоль
        properties.put(SHOW_SQL, "true");

        // паттерн Builder из Hibernate Configuration
        return new Configuration()
                .addProperties(properties)
                .addAnnotatedClass(User.class)
                .addAnnotatedClass(Order.class)
                .buildSessionFactory();
    }

}
