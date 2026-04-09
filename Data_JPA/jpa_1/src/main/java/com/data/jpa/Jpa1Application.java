package com.data.jpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import com.data.jpa.entity.Aadhaar;
import com.data.jpa.entity.Student;
import com.data.jpa.repo.AadhaarRepo;
import com.data.jpa.repo.StudentRepo;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class Jpa1Application {

	private final AadhaarRepo aadhaarRepo;

	private final StudentRepo studentRepo;

	Jpa1Application(StudentRepo studentRepo, AadhaarRepo aadhaarRepo) {
		this.studentRepo = studentRepo;
		this.aadhaarRepo = aadhaarRepo;
	}

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Jpa1Application.class, args);
		StudentRepo repo = context.getBean(StudentRepo.class);

		AadhaarRepo aadhaarRepo = context.getBean(AadhaarRepo.class);

		/*
		 * Student student = new Student(); student.setRank(119);
		 * student.setStudentId(19); student.setStudentName("Nandini");
		 * student.setGender("Female"); student.setMarks(500); Student savedEnttiy =
		 * repo.save(student);
		 * 
		 * System.out.println("Student Name : "+savedEnttiy.getStudentName());
		 * System.out.println("Student RollNumber : "+savedEnttiy.getStudentId());
		 * System.out.println("Gender : "+savedEnttiy.getGender());
		 * System.out.println("Marks : "+savedEnttiy.getMarks());
		 * System.out.println("Rank : "+savedEnttiy.getRank());
		 */

		// saved data in DB

		Student student1 = new Student(12, "Prasanth Neel", "Male", 448, 9);
		Student student2 = new Student(13, "Rani", "Female", 430, 26);
		Student student3 = new Student(14, "Lakshmi Kala", "Female", 490, 1);
		Student student4 = new Student(15, "Chndhrakala", "Female", 599, 1);
		Student student5 = new Student(16, "Dhoval", "Male", 598, 2);

		List<Student> studentList = Arrays.asList(student1, student2, student3, student4, student5);
		//repo.saveAll(studentList);

		// Retrieve all data from DB
		/*
		 * List<Student> studentsData = repo.findAll();
		 * studentsData.forEach(System.out::println);
		 */

		// Get particular data using primary key (ID)
		/*
		 * Optional<Student> student = repo.findById(9); if(student.isPresent()) {
		 * Student studentRes = student.get();
		 * System.out.println("Student Name : "+studentRes.getStudentName());
		 * System.out.println("Student RollNumber : "+studentRes.getStudentId());
		 * System.out.println("Gender : "+studentRes.getGender());
		 * System.out.println("Marks : "+studentRes.getMarks());
		 * System.out.println("Rank : "+studentRes.getRank()); }
		 */

		// check the record is existed or not
		/*
		 * boolean existsById = repo.existsById(9); if(existsById)
		 * System.out.println(" Yes, Existed"); else
		 * System.out.println(" No, not Existed");
		 */

		// delete a particular record using id (primary key)
		// repo.deleteById(19);

		/*
		 * List<Student> byGender = repo.findByGender("female");
		 * byGender.forEach(System.out::println);
		 */

		/*
		 * List<Student> byGenderAndMarksBetween =
		 * repo.findByGenderAndMarksBetween("Female",400, 550);
		 * byGenderAndMarksBetween.forEach(System.out::println);
		 */

		// no rows selected // check it once
		/*
		 * List<Integer> list = Arrays.asList(11,12,13); List<Student> byRankIn =
		 * repo.findByRankIn(list); byRankIn.forEach(System.out::println);
		 */

		/*
		 * List<Student> student = repo.findByStudentName("Arjuna");
		 * student.forEach(System.out::println);
		 */

		/*
		 * List<Student> byGenderAndMarksLessThanEqual =
		 * repo.findByGenderAndMarksLessThanEqual("Male", 450);
		 * byGenderAndMarksLessThanEqual.forEach(i->System.out.println(i));
		 */

		/*
		 * List<Student> byRankIsGreaterThanEqual =
		 * repo.findByRankIsGreaterThanEqual(15);
		 * byRankIsGreaterThanEqual.forEach(System.out::println);
		 */

		/*
		 * List<Student> students = repo.getStudentsSQL();
		 * students.forEach(System.out::println);
		 */

		/*
		 * List<Student> studentsById = repo.getStudentsById(12);
		 * studentsById.forEach(System.out::println);
		 */

		/*
		 * List<Student> studentsByGenderAndMarks = repo.getStudents("abcds",
		 * 143287492); studentsByGenderAndMarks.forEach(System.out::println);
		 */

		// update Queries
		// ================
		//
		// repo.updateStudentMarks(600,"Dhoval");
		// updateStudentMarks.forEach(System.out::println);

		// Pagination

		/*
		 * Scanner scanner = new Scanner(System.in);
		 * System.out.println("Enter Page Number"); int pageNo = scanner.nextInt(); if
		 * (pageNo <= 0) { System.out.println("Please enter valid Integer"); //
		 * System.exit(pageNo); } System.out.println("Enter Page Size"); int pageSize =
		 * scanner.nextInt();
		 * 
		 * PageRequest pageRequest = PageRequest.of(pageNo - 1, pageSize); Page<Student>
		 * pageContent = repo.findAll(pageRequest); List<Student> studentPage =
		 * pageContent.getContent(); studentPage.forEach(i -> System.out.println(i));
		 * scanner.close();
		 */

		// Sort by Ascending order

		/*
		 * Sort by = Sort.by("studentName"); // Sort.by("studentName").ascending();
		 * List<Student> sort = repo.findAll(by); sort.forEach(System.out::println);
		 */

//System.out.println("+++++++++++++++++++++++++++");
		// Sorting by Descending order

//		Sort sortby = Sort.by("studentId").descending();
//		List<Student> all = repo.findAll(sortby);
//		all.forEach(System.out::println);

		// +++++++++++ QUERY BY EXAMPLE ++++++++++====

		Student student = new Student();
		student.setGender("Female");
		student.setRank(1);

		Example<Student> example = Example.of(student);
		List<Student> allResp = repo.findAll(example);
		// List<Student> all = repo.findAll(Example.of(student));
		allResp.forEach(System.out::println);

		// +++++++++ UPDATE CUSTOM QUERY ++++++++++++++++

		/*
		 * repo.updateStudentMarksByRank(598, 3);
		 * System.out.println("record is updated...........");
		 */

		// repo.updateStudentMarksAndRank(599, 2, "chndhrakala");
		// System.out.println("record is updated...........");

		// +++++++++ DETELE CUSTOM QUERY +++++++++++++++++

//		  repo.deleteStudent(550);

		// System.out.println("record deleted........."); repo.updateStudentRanks(2,
////		  "Chndhrakala", "Lakshmi Kala");
//		 System.out.println("Record/s is updated successfully.................");

		// ===================================================================
		// ++++++++++++++++++++++++++++ TimeStamp ++++++++++++++++++++++++++++
		// ===================================================================

		/*
		 * Aadhaar aadhaar = new Aadhaar(923836421223l, "RAJU", 9392996674l);
		 * 
		 * Aadhaar aadhaar1 = new Aadhaar(450479900942l, "NAGARJUNA", 9959120334l);
		 * Aadhaar aadhaar2 = new Aadhaar(123443219900l, "LAKSHMI", 8320875012l);
		 * Aadhaar aadhaar3 = new Aadhaar(554421399012l, "PRASHANTH", 9347675814l);
		 * 
		 * // List<Aadhaar> asList = Arrays.asList(aadhaar1,aadhaar2, aadhaar3);
		 *
		aadhaar1.setReasonToUpdate("Biometrics has been updated");
		// aadhaarRepo.saveAll(asList);
		// System.out.println("record/s inserted...............");

	
		 * aadhaarRepo.save(aadhaar1); System.out.println("record updated........");
		 */

		/*
		 * aadhaar2.setMobileNumber(9392954921l);
		 * aadhaar2.setReasonToUpdate("Mobile number has been updated.");
		 * 
		 * aadhaarRepo.save(aadhaar2);
		 * System.out.println("record/s updated ...............");
		 */

	}

}
