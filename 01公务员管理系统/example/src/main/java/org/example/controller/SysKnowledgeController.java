package org.example.controller;

import org.example.constant.HttpConstants;
import org.example.constant.ServiceConstants;
import org.example.domain.AjaxResponse;
import org.example.domain.SysKnowledge;
import org.example.service.SysKnowledgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * @Classname SysKnowledgeController
 * @Description 知识点控制器，接口层
 */
@RestController
@RequestMapping("/api/sysknowledge")
public class SysKnowledgeController {

    @Autowired
    private SysKnowledgeService sysKnowledgeService;

    @GetMapping
    public AjaxResponse getAllSysKnowledges(@RequestParam Map<String, Object> params) {
        return new AjaxResponse(ServiceConstants.QUERY_SUCCESS,
                sysKnowledgeService.findAllSysKnowledges(params),
                HttpConstants.HTTP_STATUS_OK);
    }

    @PostMapping
    public AjaxResponse createSysKnowledge(@RequestBody SysKnowledge sysKnowledge) {
        return new AjaxResponse(ServiceConstants.ADD_SUCCESS,
                sysKnowledgeService.createSysKnowledge(sysKnowledge),
                HttpConstants.HTTP_STATUS_OK);
    }

    @PutMapping("/{id}")
    public AjaxResponse updateSysKnowledge(@RequestBody SysKnowledge sysKnowledge) {
        return new AjaxResponse(ServiceConstants.UPDATE_SUCCESS,
                sysKnowledgeService.updateSysKnowledge(sysKnowledge),
                HttpConstants.HTTP_STATUS_OK);
    }

    @DeleteMapping("/{id}")
    public AjaxResponse deleteSysKnowledge(@PathVariable Long id) {
            sysKnowledgeService.deleteSysKnowledge(id);
        return new AjaxResponse(ServiceConstants.UPDATE_SUCCESS,
                null,
                HttpConstants.HTTP_STATUS_OK);
    }
}
