package com.example.learn.enumeratior;

import jakarta.xml.bind.annotation.XmlEnumValue;

public enum CourseName
{
	@XmlEnumValue("0") UNKNOWN,
	@XmlEnumValue("1") SCIENCE,
	@XmlEnumValue("2") MATH,
	@XmlEnumValue("3") ENGLISH,
	@XmlEnumValue("4") SPRING_BOOT_ADVANCED;

	private static final CourseName[] values = CourseName.values();
	private static final int length = values.length;

	public static CourseName get(final int index)
	{
		return index > 0 && index < length ? values[index] : UNKNOWN;
	}
}