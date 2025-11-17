package ru.miit.lab4validate;

import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;
import java.util.Set;

public class Lab4Start {

    public static void main(String args[]) {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();

        try {
            // Тестирование Deanery с аннотациями (корректные данные)
            System.out.println("=== ВАЛИДАЦИЯ DEANERY (АННОТАЦИИ) - КОРРЕКТНЫЕ ДАННЫЕ ===");
            Deanery deanery = new Deanery();
            deanery.setName("Деканат ФИТ");
            deanery.setCode("D001");
            deanery.setFaculty("Факультет информационных технологий");
            deanery.setStaffCount(15);
            deanery.setEmail("dekanat@edu.rut-miit.ru");
            deanery.setPhone("+7(999)123-45-67");
            deanery.setArea(150.5);

            Set<ConstraintViolation<Deanery>> violationsDeanery = validator.validate(deanery);
            printViolations("Deanery", violationsDeanery);

            // Тестирование Deanery с аннотациями (данные с ошибками)
            System.out.println("\n=== ВАЛИДАЦИЯ DEANERY (АННОТАЦИИ) - ДАННЫЕ С ОШИБКАМИ ===");
            Deanery badDeanery = new Deanery();
            badDeanery.setName("Decanat123"); // ошибка: английские буквы и цифры
            badDeanery.setCode("ABC"); // ошибка: неправильный формат
            badDeanery.setFaculty("Ф"); // ошибка: слишком короткое название
            badDeanery.setStaffCount(0); // ошибка: меньше минимального
            badDeanery.setEmail("invalid-email"); // ошибка: неверный email
            badDeanery.setPhone("+7(917)219-47-68"); // ошибка: неправильный формат
            badDeanery.setArea(200.0); // ошибка: слишком маленькая площадь

            Set<ConstraintViolation<Deanery>> violationsBadDeanery = validator.validate(badDeanery);
            printViolations("Deanery", violationsBadDeanery);

            // Тестирование PureDeanery с XML конфигурацией
            System.out.println("\n=== ВАЛИДАЦИЯ PURE DEANERY (XML) ===");
            PureDeanery pureDeanery = new PureDeanery();
            pureDeanery.setName("Деканат Фокусников");
            pureDeanery.setCode("D002");
            pureDeanery.setFaculty("ЭФ");
            pureDeanery.setStaffCount(60); // ошибка: превышает максимум
            pureDeanery.setEmail("dekanat@edu.rut-miit.ru");
            pureDeanery.setPhone("+7(888)111-22-33");
            pureDeanery.setArea(80.0); // ошибка: меньше минимальной площади

            Set<ConstraintViolation<PureDeanery>> violationsPureDeanery = validator.validate(pureDeanery);
            printViolations("PureDeanery", violationsPureDeanery);

        } finally {
            factory.close();
        }
    }

    private static <T> void printViolations(String className, Set<ConstraintViolation<T>> violations) {
        if (violations.isEmpty()) {
            System.out.println("Нарушений не найдено!");
        } else {
            for (ConstraintViolation<T> viol : violations) {
                System.out.println("Нарушение: " + "Поле: " + viol.getPropertyPath() +
                        " значение: " + viol.getInvalidValue() + "   " + viol.getMessage());
            }
        }
    }
}