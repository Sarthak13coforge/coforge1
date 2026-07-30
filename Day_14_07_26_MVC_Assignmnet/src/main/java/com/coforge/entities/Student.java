package com.coforge.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString

public class Student {
	private int rollNo;
    private String name;
    private String course;
    private String branch;
    private String address;
    private String mobile;
    private double fees;
}
