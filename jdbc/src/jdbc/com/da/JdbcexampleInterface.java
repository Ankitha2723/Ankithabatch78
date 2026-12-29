package jdbc.com.da;

import com.jdbc.model.StudentData;

public interface JdbcexampleInterface {
	public void insert(StudentData s);
	public void select();
	public void callable();
	public void updateById(int id,StudentData s);
	public void deleteById(int id);


}
