package student;

import Model.Student;
import View.StudentView;
import Controller.StudentController;
public class Main {
	public static void main(String[] args) {
		Student Model=new Student(4604,"Arafath","Ponnur");
		StudentView View=new StudentView();
		StudentController controller=new StudentController(Model,View);
		controller.display();
	}
}