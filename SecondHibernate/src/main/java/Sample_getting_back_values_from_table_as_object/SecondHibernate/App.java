package Sample_getting_back_values_from_table_as_object.SecondHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
    	
//    	load the configuration file
        Configuration  configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        
//        open session factory
        SessionFactory factory = configuration.buildSessionFactory();
        
//        create session
        Session session = factory.openSession();
        
//        begin transaction
        Transaction transaction = session.beginTransaction();
        
//        perform CRUD operation
        Student ref =  session.get(Student.class, 1);       
//        System.out.println(ref);
        System.out.println(ref.id + " " + ref.name + " " + ref.marks +" "+ref.email);
        
//        commit transaction
        transaction.commit();
        
//        close session & sessionfactory
        session.close();
        factory.close();
    }
}

/*output while running with line:26
Dec 09, 2025 5:43:32 PM org.hibernate.Version logVersion
INFO: HHH000412: Hibernate ORM core version 5.6.9.Final
Dec 09, 2025 5:43:34 PM org.hibernate.annotations.common.reflection.java.JavaReflectionManager <clinit>
INFO: HCANN000001: Hibernate Commons Annotations {5.1.2.Final}
Dec 09, 2025 5:43:34 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl configure
WARN: HHH10001002: Using Hibernate built-in connection pool (not for production use!)
Dec 09, 2025 5:43:34 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCreator
INFO: HHH10001005: using driver [com.mysql.cj.jdbc.Driver] at URL [jdbc:mysql://localhost:3306/hibernatedb]
Dec 09, 2025 5:43:34 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCreator
INFO: HHH10001001: Connection properties: {password=****, user=root}
Dec 09, 2025 5:43:34 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCreator
INFO: HHH10001003: Autocommit mode: false
Dec 09, 2025 5:43:34 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl$PooledConnections <init>
INFO: HHH000115: Hibernate connection pool size: 20 (min=1)
Dec 09, 2025 5:43:35 PM org.hibernate.dialect.Dialect <init>
INFO: HHH000400: Using dialect: org.hibernate.dialect.MySQLDialect
Dec 09, 2025 5:43:36 PM org.hibernate.engine.transaction.jta.platform.internal.JtaPlatformInitiator initiateService
INFO: HHH000490: Using JtaPlatform implementation: [org.hibernate.engine.transaction.jta.platform.internal.NoJtaPlatform]
Hibernate: 
    select
        student0_.id as id1_0_0_,
        student0_.email as email2_0_0_,
        student0_.marks as marks3_0_0_,
        student0_.name as name4_0_0_ 
    from
        Student student0_ 
    where
        student0_.id=?
Student [id=1, name=sai, marks=100, email=sai@jkhk.com]
Dec 09, 2025 5:43:36 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl$PoolState stop
INFO: HHH10001008: Cleaning up connection pool [jdbc:mysql://localhost:3306/hibernatedb]
*/



/*while running with line: 27
 * Dec 09, 2025 5:45:52 PM org.hibernate.Version logVersion
INFO: HHH000412: Hibernate ORM core version 5.6.9.Final
Dec 09, 2025 5:45:53 PM org.hibernate.annotations.common.reflection.java.JavaReflectionManager <clinit>
INFO: HCANN000001: Hibernate Commons Annotations {5.1.2.Final}
Dec 09, 2025 5:45:53 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl configure
WARN: HHH10001002: Using Hibernate built-in connection pool (not for production use!)
Dec 09, 2025 5:45:53 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCreator
INFO: HHH10001005: using driver [com.mysql.cj.jdbc.Driver] at URL [jdbc:mysql://localhost:3306/hibernatedb]
Dec 09, 2025 5:45:53 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCreator
INFO: HHH10001001: Connection properties: {password=****, user=root}
Dec 09, 2025 5:45:53 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCreator
INFO: HHH10001003: Autocommit mode: false
Dec 09, 2025 5:45:53 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl$PooledConnections <init>
INFO: HHH000115: Hibernate connection pool size: 20 (min=1)
Dec 09, 2025 5:45:54 PM org.hibernate.dialect.Dialect <init>
INFO: HHH000400: Using dialect: org.hibernate.dialect.MySQLDialect
Dec 09, 2025 5:45:55 PM org.hibernate.engine.transaction.jta.platform.internal.JtaPlatformInitiator initiateService
INFO: HHH000490: Using JtaPlatform implementation: [org.hibernate.engine.transaction.jta.platform.internal.NoJtaPlatform]
Hibernate: 
    select
        student0_.id as id1_0_0_,
        student0_.email as email2_0_0_,
        student0_.marks as marks3_0_0_,
        student0_.name as name4_0_0_ 
    from
        Student student0_ 
    where
        student0_.id=?
1 sai 100 sai@jkhk.com
Dec 09, 2025 5:45:56 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl$PoolState stop
INFO: HHH10001008: Cleaning up connection pool [jdbc:mysql://localhost:3306/hibernatedb]
 */