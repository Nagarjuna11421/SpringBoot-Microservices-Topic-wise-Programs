package com.data.jpa.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.data.jpa.entity.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

	// select * from student where gender = ?;
	public List<Student> findByGender(String gender);

	// select * from student where gender= ? and marks between ? and ?;
	public List<Student> findByGenderAndMarksBetween(String gender, int min, int max);

	// select * from student where rank_no in (?,?,?);
	public List<Student> findByRankIn(List<Integer> ranks);

	// select * from student where studentName = ?;
	public List<Student> findByStudentName(String name);

	// select * from student where gender = ? and marks < ?;
	public List<Student> findByGenderAndMarksLessThanEqual(String gender, int marks);

	// select * from student where rank_no >= ?;
	public List<Student> findByRankIsGreaterThanEqual(int rank);

	@Query("From Student")
	public List<Student> students();

	@Query(value = "select * from student", nativeQuery = true)
	public List<Student> getStudentsSQL();

	@Query("From Student where studentId= :id")
	public List<Student> getStudentsById(@Param("id") int id);

	@Query("from Student  where gender = :gen And rank <= :ran")
	public List<Student> getStudents1(@Param("gen") String gender, @Param("ran") int rank);

	@Query(value = "select * from student where gender='male' and marks >= 400", nativeQuery = true)
	public List<Student> getStudents(String gender, int marks);

	@Query("update Student set marks=:marks where studentName=:name")
	@Modifying
	@Transactional
	void updateStudentMarks(String name, int marks);
	
	@Query("update Student set marks=:marks, rank=:rank where studentName=:name")
	@Modifying
	@Transactional
	void updateStudentMarksAndRank(int marks, int rank, String name);
	
	
	@Query("update Student set rank=:rank where marks=:marks")
	@Modifying
	@Transactional
	void updateStudentMarksByRank(int marks, int rank);
	
	@Query("update Student set rank=:rank where studentName=:name1 or studentName=:name2")
	@Modifying
	@Transactional
	void updateStudentRanks(int rank, String name1, String name2);

}
