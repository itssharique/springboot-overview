package com.luv2code.cruddemo;

import com.luv2code.cruddemo.dao.AppDAO;
import com.luv2code.cruddemo.entity.Course;
import com.luv2code.cruddemo.entity.Instructor;
import com.luv2code.cruddemo.entity.InstructorDetail;
import com.luv2code.cruddemo.entity.Student;
import com.luv2code.cruddemo.entity.Review;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(AppDAO appDAO){

		return runner ->{
			// createCourseAndStudents(appDAO);

			// findCourseAndStudents(appDAO);

			// findStudentAndCourses(appDAO);

			// addMoreCoursesForStudent(appDAO);

			// deleteCourse(appDAO);

			deleteStudent(appDAO);
		};
	}

	private void deleteStudent(AppDAO appDAO){

		int theId = 2;

		System.out.println("Deleting student id : " + theId);

		appDAO.deleteStudentById(theId);
	}

	private void addMoreCoursesForStudent(AppDAO appDAO){

		int theId = 2;
		Student tempStudent = appDAO.findStudentAndCourseByStudentId(theId);

		Course tempCourse1 = new Course("Rubik's Cube - How to Speed Cube");
		Course tempCourse2 = new Course("Atari 2600 - Game Development");

		tempStudent.addCourse(tempCourse1);
		tempStudent.addCourse(tempCourse2);

		System.out.println("Updating student : " +tempStudent);
		System.out.println("Associate course : " +tempStudent.getCourses());

		appDAO.updateStudent(tempStudent);
	}

	private void findStudentAndCourses(AppDAO appDAO){

		int theId = 2;
		Student tempStudent = appDAO.findStudentAndCourseByStudentId(theId);

		System.out.println("Loaded Student : " +tempStudent);
		System.out.println("Courses " +tempStudent.getCourses());
	}

	private void createCourseAndStudents(AppDAO appDAO){

		Course tempCourse = new Course("Pacman - How to score million point");

		Student tempStudent1 = new Student("John", "Doe", "john@luv2code");
		Student tempStudent2 = new Student("Mary", "Public", "mary@luv2code");

		tempCourse.addStudent(tempStudent1);
		tempCourse.addStudent(tempStudent2);

		System.out.println("Saving the course : " + tempCourse);
		System.out.println("Associate Student : " +tempCourse.getStudents());

		appDAO.save(tempCourse);
	}

	private void findCourseAndStudents(AppDAO appDAO){

		int theId = 10;

		Course tempCourse = appDAO.findCourseAndStudentByCourseId(theId);

		System.out.println("Loaded Course " + tempCourse);
		System.out.println("Student " + tempCourse.getStudents());
	}

	private void deleteCourseAndReviews(AppDAO appDAO){

		int theId = 10;

		System.out.println("Deleting course id : " +theId);

		appDAO.deleteCourseById(theId);

		System.out.println("Done !");
	}


	private void retrieveCourseAndReviews(AppDAO appDAO){

		int theId = 10;

		Course tempCourse = appDAO.findCourseAndReviewsByCourseId(theId);

		System.out.println(tempCourse);

		System.out.println(tempCourse.getReviews());
	}

	private void createCourseAndReviews(AppDAO appDAO){

		Course tempCourse = new Course("Paceman - How to score one million point");

		// Add some reviews
		tempCourse.addReview(new Review("Great course ... loved it"));
		tempCourse.addReview(new Review("Nice Course job well done"));
		tempCourse.addReview(new Review("You are an Idiot"));

		// Save the course and leverage the cascade all
		System.out.println("Saving the course");
		System.out.println(tempCourse);
		System.out.println(tempCourse.getReviews());

		appDAO.save(tempCourse);

		System.out.println("Done !");
	}

	public void deleteCourse(AppDAO appDAO){

		int theId = 10;

		System.out.println("Deleting course id : " +theId);

		appDAO.deleteCourseById(theId);

		System.out.println("Done !");
	}

	private void deleteInstructor(AppDAO appDAO){

		int theId = 10;

		System.out.println("Deleting instructor id : " +theId);

		appDAO.deleteInstructorById(theId);

		System.out.println("Done !");
	}

	private void updateCourse(AppDAO appDAO){

		int theId = 10;

		System.out.println("Finding course id : " +theId);
		Course tempCourse = appDAO.findCourseById(theId);

		System.out.println("Updating course Id : " +theId);
		tempCourse.setTitle("Enjoy the simple thing");

		appDAO.update(tempCourse);
	}

	private void updateInstructor(AppDAO appDAO){

		int theId = 2;

		System.out.println("Finding Instructor Id : " +theId);
		Instructor tempInstructor = appDAO.findInstructorById(theId);
		System.out.println("Instructor : " +tempInstructor);

		System.out.println("Updating the instructor id :" +theId);
		tempInstructor.setLastName("Marry");

		appDAO.update(tempInstructor);

		System.out.println("Done !");
	}

	private void findInstructorWithCourseJoinFetch(AppDAO appDAO){

		int theId = 2;

		System.out.println("Finding instructor id : " +theId);

		Instructor tempInstructor = appDAO.findInstructorByIdJoinFetch(theId);

		System.out.println("Instructor : " +tempInstructor);
		System.out.println("The associate course : " +tempInstructor.getCourses());

		System.out.println("Done !");
	}

	private void findCoursesForInstructor(AppDAO appDAO){

		int theId = 2;
		System.out.println("Finding instructor id :" + theId);

		Instructor tempInstructor = appDAO.findInstructorById(theId);

		System.out.println("Instructor : " +tempInstructor);

		System.out.println("Finding courses for the Instructor id : " +theId);
		List<Course> courses = appDAO.findCoursesByInstructorId(theId);

		tempInstructor.setCourses(courses);

		System.out.println("The associate courses are : " + tempInstructor.getCourses());

		System.out.println("Done !");
	}

	private void findInstructorWithCourses(AppDAO appDAO){

		int theId = 2;
		System.out.println("Finding instructor id : " + theId);

		Instructor tempInstructor = appDAO.findInstructorById(theId);

		System.out.println("Instructor : " + tempInstructor);
		System.out.println("The associate course are : " + tempInstructor.getCourses());

		System.out.println("Done !");
	}

	private void createInstructorWithCourses(AppDAO appDAO){

		Instructor tempInstructor =
				new Instructor("Susan","Public","susanpublic@luv2code");

		InstructorDetail tempInstructorDetail =
				new InstructorDetail("http://www.youtube.com","Video Game");

		tempInstructor.setInstructorDetail(tempInstructorDetail);

		Course tempCourse1 = new Course("Air Guitar - The Ultimate Guide");
		Course tempCourse2 = new Course("THe Pinball Masterclass");

		tempInstructor.add(tempCourse1);
		tempInstructor.add(tempCourse2);

		System.out.println("Saving instructor : " + tempInstructor);
		System.out.println("The courses : " +tempInstructor.getCourses());
		appDAO.save(tempInstructor);

		System.out.println("Done !");

	}

	private void deleteInstructorDetail(AppDAO appDAO){

		int theId = 3;

		System.out.println("Deleting instructor id is :" +theId);

		appDAO.deleteInstructorById(theId);

		System.out.println("Done !");
	}

	private void createInstructor(AppDAO appDAO){

		Instructor tempInstructor = new Instructor("Chad","Darby","darby@luv2code");

		InstructorDetail tempInstructorDetail = new InstructorDetail("http://www.luv2code.com/youtube","Luv 2 code");

		tempInstructor.setInstructorDetail(tempInstructorDetail);

		System.out.println("Saving the instructor");
		appDAO.save(tempInstructor);

		System.out.println("Done !");
	}

}
