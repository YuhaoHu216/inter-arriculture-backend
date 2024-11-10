package com.interagriculture.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.ArrayList;

/**
 * @author 10 2024/10/23
 */
@RestController
@Slf4j
@RequestMapping("/test")
public class test {

    @PostMapping("/test")
    public void test(@RequestParam("picture") MultipartFile multipartFile){
        String name = multipartFile.getName();
        log.info("图片名字:"+name);


    }
}
