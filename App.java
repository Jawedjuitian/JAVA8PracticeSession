package com.lear.hibernatecrud.HibernateLearnCRUD;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.lear.hibernatecrud.entity.User;

/**
 * Hello world!
 *
 */

public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Enter User Data  for databse in using hibetrnate" );

        User user=new User();
        
        user.setId(1);
        user.setName("Aliya");
        user.setEmail("aliya@gmail.com");
        user.setCity("Lukhnow");
        
        
    
        
        
        Configuration cfg=new Configuration();
        cfg.configure("/com/hibernat/config/hibernate.cfg.xml");
        
        //Session Factor is  never create  more and more its heavy weight
        SessionFactory sf; //Its factory  that use to genrate Session Object. 
       
        
        // Session  manage databse and provide opreation like CRUD and Querying , 
        Session session;//its lightWeight, Short-Lived Object
        
        // Transaction is prvide all operation go with successful commit  otherwise rollback 
        Transaction trx;
        
        
        
         // above only  we have refrence variabler  provided
        
        // now get Object 
        
        sf=cfg.buildSessionFactory();
        
        session=sf.openSession();
        
        trx=session.beginTransaction();
        
        // Now CRUD 
        
        try {
        session.save( user);
        trx.commit();//permanet save data in database
        
        }catch(Exception e)
        {
        //	trx.rollback();
        	e.printStackTrace();
        }
    }
}
