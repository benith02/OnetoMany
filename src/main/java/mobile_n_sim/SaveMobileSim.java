package mobile_n_sim;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class SaveMobileSim {
public static void main(String[] args) {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("ben");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	Mobile mobile=new Mobile();
	mobile.setBrand("IQOO");
	mobile.setColor("Blue");
	mobile.setCost(300000.0);
	mobile.setRam("8 GB");
	
	Mobile mobile1=new Mobile();
	mobile1.setBrand("RedMagic");
	mobile1.setColor("grey");
	mobile1.setCost(70000.0);
	mobile1.setRam("24 GB");

	
	Sim sim=new Sim();
	sim.setCost(10);
	sim.setType("5G");
	sim.setPhno("6483638609");
	sim.setProvider("Jio");
	
	Sim sim1=new Sim();
	sim1.setCost(10);
	sim1.setType("5G");
	sim1.setPhno("8849002788");
	sim1.setProvider("Jio");
	
	Sim sim2=new Sim();
	sim2.setCost(10);
	sim2.setType("5G");
	sim2.setPhno("6489856829");
	sim2.setProvider("VI");
	
	Sim sim3=new Sim();
	sim3.setCost(10);
	sim3.setType("5G");
	sim3.setPhno("5993699370");
	sim3.setProvider("VI");
	
	List<Sim> list1=new ArrayList<Sim>();
	list1.add(sim);
	list1.add(sim1);
	
	List<Sim> list=new ArrayList<Sim>();
	list.add(sim2);
	list.add(sim3);
	
	mobile.setSims(list);
	mobile1.setSims(list1);
	entityTransaction.begin();
	entityManager.persist(mobile);
	entityManager.persist(mobile1);
	entityManager.persist(sim);
	entityManager.persist(sim1);
	entityManager.persist(sim2);
	entityManager.persist(sim3);
	entityTransaction.commit();

}
}
