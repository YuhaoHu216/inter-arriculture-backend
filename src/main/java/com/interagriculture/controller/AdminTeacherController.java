package com.interagriculture.controller;

import com.interagriculture.annotation.AdminVerify;
import com.interagriculture.common.Result;
import com.interagriculture.entity.TeacherInfo;
import com.interagriculture.service.TeacherInfoService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.validation.constraints.NotNull;

/**
 * @author 11 2024/11/13
 */
@RestController
@RequestMapping("/adminTeacher")
public class AdminTeacherController {

    @Resource
    private TeacherInfoService teacherInfoService;

    @PostMapping("/saveOrUpdateInfo")
    @AdminVerify
    public Result saveOrUpdateInfo(Integer teacherId,
                                   String teacherName,
                                   String title,
                                   String essentialInfo,
                                   @RequestPart(required = false) MultipartFile picture) {
        TeacherInfo teacherInfo = new TeacherInfo();
        teacherInfo.setEssentialInfo(essentialInfo);
        teacherInfo.setTeacherName(teacherName);
        teacherInfo.setTitle(title);
        teacherInfo.setTeacherId(teacherId);
        teacherInfoService.saveOrUpdateInfo(teacherInfo,picture);
        return Result.ok();
    }

    @PostMapping("/delete")
    @AdminVerify
    public Result deleteById(@RequestParam @NotNull Integer teacherId) {
        teacherInfoService.deleteById(teacherId);
        return Result.ok();
    }
    @GetMapping("/{id}")
    @AdminVerify
    public Result<TeacherInfo> getById(@PathVariable @NotNull Integer id) {
        return Result.ok(teacherInfoService.queryById(id));
    }
}
