package com.coforge.entities;

import java.security.PrivateKey;

import org.springframework.data.jpa.repository.Query;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
//@Table(name = "bookTable")

@NamedQuery(
	    name = "getAllBooksByAuthor",
	    query = "SELECT b FROM Book b WHERE b.author = :author"
	)

public class Book {
	
	// minimal annotaiton required to creaate a table is 2  @Entity , @Id
	
	// for auto genration of id
	
	@Id
	
//	@GeneratedValue(strategy = GenerationType.IDENTITY)   
	private Long bookId;
//	@Column(name = "firstTitle")
	
	@Size(min=3,message ="title can't be less than 3 chars")
	@NotBlank
	private String title;
//	@Column(name = "authorName")
	@NotBlank
	private String author;
	@Pattern(regexp = "^[6789][0-9]{9}$", message = "Mobile number must start with 6,7,8,9")
	private String authorMobile;
	@Email(message = "please enter valid email")
	private String email;
//	@PositiveOrZero(message = "Price cannot be less than 0")
	@DecimalMin(value = "100",inclusive = true, message = "book min cost 100 rs/- ")
	private Double price;
	
	
	
}



