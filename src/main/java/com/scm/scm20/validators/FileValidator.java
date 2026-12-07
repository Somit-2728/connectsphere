package com.scm.scm20.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.*;
import java.awt.image.*;
import java.io.IOException;

public class FileValidator implements ConstraintValidator<ValidFile, MultipartFile> {

    // 2MB size limit calculation
    private static final long MAX_FILE_SIZE = 1024 * 1024 * 2;

    //type

    //height

    //width

    @Override
    public boolean isValid(MultipartFile file, ConstraintValidatorContext context) {

        // If file is empty or not selected, allow it (makes the image optional)
        if (file == null || file.isEmpty()) {
//            context.disableDefaultConstraintViolation();
//            context.buildConstraintViolationWithTemplate("File cannot be empty").addConstraintViolation();
            return true;
        }

        //file size
        System.out.println("file size " + file.getSize());

        if (file.getSize() > MAX_FILE_SIZE) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("File size should be less than 2mb").addConstraintViolation();
            return false;
        }

        //resolution
//        try {
//            BufferedImage bufferedImage = ImageIO.read(file.getInputStream());
//
//
//        } catch (IOException e) {
//            e.printStackTrace();
//        }





        return true;
    }
}