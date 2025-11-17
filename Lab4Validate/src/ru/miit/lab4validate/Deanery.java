package ru.miit.lab4validate;

import javax.validation.constraints.*;
import org.hibernate.validator.constraints.Email;

public class Deanery {
    @NotNull(message = "Название деканата не может быть пустым")
    @Size(min = 5, max = 100, message = "Название деканата должно быть от 5 до 100 символов")
    @Pattern(regexp = "^[А-Яа-яЁё\\s\\-]+$", message = "Название деканата должно содержать только русские буквы, пробелы и дефисы")
    private String name;

    @NotNull(message = "Код деканата не может быть пустым")
    @Pattern(regexp = "^D\\d{3}$", message = "Код деканата должен быть в формате: D001")
    private String code;

    @NotNull(message = "Факультет не может быть пустым")
    @Size(min = 3, max = 50, message = "Название факультета должно быть от 3 до 50 символов")
    private String faculty;

    @Min(value = 1, message = "Количество сотрудников должно быть не менее 1")
    @Max(value = 50, message = "Количество сотрудников не может превышать 50")
    private Integer staffCount;

    @Email(message = "Email деканата должен быть корректным")
    private String email;

    @Pattern(regexp = "^\\+7\\(\\d{3}\\)\\d{3}-\\d{2}-\\d{2}$", message = "Телефон должен быть в формате: +7(999)123-45-67")
    private String phone;

    @Min(value = 100, message = "Площадь помещения должна быть не менее 100 кв.м.")
    private Double area;

    public Deanery() {
    }

    // Геттеры и сеттеры
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getFaculty() {
        return faculty;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }

    public Integer getStaffCount() {
        return staffCount;
    }

    public void setStaffCount(Integer staffCount) {
        this.staffCount = staffCount;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Double getArea() {
        return area;
    }

    public void setArea(Double area) {
        this.area = area;
    }
}