package co.hql;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.SelectionQuery;
import com.hibUtil;
import com.model.student;
public class HQL 
{
    public static void main(String args[])
    {
    	SessionFactory sessionfactory=hibUtil.getSessionFactory();
    	Session session=sessionfactory.openSession();
    	session.beginTransaction();
    	MutationQuery query=session.createMutationQuery("Insert into student(name,marks) values(?1,?2)");
    	//query.setParameter(1, 4);
    	query.setParameter(1, "Ramya");
    	query.setParameter(2,33);
    	query.executeUpdate();
    	session.getTransaction().commit();
    	extracted(session);
    	session.beginTransaction();
    	MutationQuery query1=session.createMutationQuery("update student set marks=?1 where studentId=?2");
    	query1.setParameter(1,100);
    	query1.setParameter(2,1);
    	query1.executeUpdate();
    	session.getTransaction().commit();

         session.beginTransaction();
         MutationQuery query2=session.createMutationQuery("Delete student where studentId=?1");
         query2.setParameter(1,4);
         query2.executeUpdate();
         session.getTransaction().commit();
         
    	
    }
	private static void extracted(Session session)
	{
		SelectionQuery<student>query=session.createSelectionQuery("Select s from student s",student.class);
    	List<student> list1=query.list();
    	System.out.println(list1);
	}
}
