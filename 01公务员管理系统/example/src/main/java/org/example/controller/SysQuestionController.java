package org.example.controller;

import org.example.constant.HttpConstants;
import org.example.constant.ServiceConstants;
import org.example.domain.AjaxResponse;
import org.example.domain.SysQuestion;
import org.example.service.SysQuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * @Classname SysQuestionController
 * @Description 题目控制器，接口层
 */
@RestController
@RequestMapping("/api/sysquestion")
public class SysQuestionController {

    @Autowired
    private SysQuestionService sysQuestionService;

    @GetMapping
    public AjaxResponse getAllSysQuestions(@RequestParam Map<String, Object> params) {
        return new AjaxResponse(ServiceConstants.QUERY_SUCCESS,
                sysQuestionService.findAllSysQuestions(params),
                HttpConstants.HTTP_STATUS_OK);
    }

    @PostMapping
    public AjaxResponse createSysQuestion(@RequestBody SysQuestion sysQuestion) {
        return new AjaxResponse(ServiceConstants.ADD_SUCCESS,
                sysQuestionService.createSysQuestion(sysQuestion),
                HttpConstants.HTTP_STATUS_OK);
    }

    @PutMapping("/{id}")
    public AjaxResponse updateSysQuestion(@RequestBody SysQuestion sysQuestion) {
        return new AjaxResponse(ServiceConstants.UPDATE_SUCCESS,
                sysQuestionService.updateSysQuestion(sysQuestion),
                HttpConstants.HTTP_STATUS_OK);
    }

    @DeleteMapping("/{id}")
    public AjaxResponse deleteSysQuestion(@PathVariable Long id) {
        sysQuestionService.deleteSysQuestion(id);
        return new AjaxResponse(ServiceConstants.DELETE_SUCCESS,
                null,
                HttpConstants.HTTP_STATUS_OK);
    }
}
