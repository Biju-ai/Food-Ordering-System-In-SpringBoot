package com._sem.e_comm_for_5sem.Service_for_pic;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Service
public class Image {

    //folder name
    private final String UPLOAD_IMAGE_DIR = "uploads/products/";

    //allowed image types
    private final List<String> ALLOWED_IMAGE_TYPES = Arrays.asList("image/jpg", "image/jpeg", "image/png", "image/gif", "image/bmp");

    public String uploadImage(MultipartFile image) {
        if(!ALLOWED_IMAGE_TYPES.contains(image.getContentType())){
            throw  new IllegalArgumentException("Invalid file type");
        }
        return SaveImage(image,UPLOAD_IMAGE_DIR);
    }

    public String SaveImage(MultipartFile image,String path){

        //creating folder if doesn't exixt
        File directory =new File(path);
        if(!directory.exists()){
            directory.mkdirs();
        }
        String unqiuFileName= UUID.randomUUID()+"_"+image.getOriginalFilename();
        Path imagepath= Paths.get(path,unqiuFileName);

        // Write the file to the path
        try {
            Files.write(imagepath,image.getBytes());
        }
        catch(IOException e){
            throw new RuntimeException("Unable to save image"+imagepath,e);
        }
        return imagepath.toString().replace("\\", "/");
    }
}
