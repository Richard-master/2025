package org.example.controller;

import org.example.constant.HttpConstants;
import org.example.constant.ServiceConstants;
import org.example.domain.AjaxResponse;
import org.example.domain.SysExam;
import org.example.service.SysExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * @Classname SysExamController
 * @Description 试卷控制器，接口层
 */
@RestController
@RequestMapping("/api/sysexam")
public class SysExamController {

    @Autowired
    private SysExamService sysExamService;

    @GetMapping
    public AjaxResponse getAllSysExams(@RequestParam Map<String, Object> params) {
        return new AjaxResponse(ServiceConstants.QUERY_SUCCESS,
                sysExamService.findAllSysExams(params),
                HttpConstants.HTTP_STATUS_OK);
    }

    @GetMapping("/{id}")
    public AjaxResponse getSysExams(@PathVariable Long id) {
        return new AjaxResponse(ServiceConstants.QUERY_SUCCESS,
                sysExamService.findById(id),
                HttpConstants.HTTP_STATUS_OK);
    }

    @PostMapping
    public AjaxResponse createSysExam(@RequestBody SysExam sysExam) {
        return new AjaxResponse(ServiceConstants.ADD_SUCCESS,
                sysExamService.createSysExam(sysExam),
                HttpConstants.HTTP_STATUS_OK);
    }

    @PutMapping("/{id}")
    public AjaxResponse updateSysExam(@RequestBody SysExam sysExam) {
        return new AjaxResponse(ServiceConstants.UPDATE_SUCCESS,
                sysExamService.updateSysExam(sysExam),
                HttpConstants.HTTP_STATUS_OK);
    }

    @DeleteMapping("/{id}")
    public AjaxResponse deleteSysExam(@PathVariable Long id) {
            sysExamService.deleteSysExam(id);
        return new AjaxResponse(ServiceConstants.DELETE_SUCCESS,
                null,
                HttpConstants.HTTP_STATUS_OK);
    }

    @GetMapping("/compose/{id}")
    public AjaxResponse composeExam(@PathVariable Long id){
        sysExamService.composeExam(id);
        return new AjaxResponse("组卷成功",
                null,
                HttpConstants.HTTP_STATUS_OK);
    }
}
