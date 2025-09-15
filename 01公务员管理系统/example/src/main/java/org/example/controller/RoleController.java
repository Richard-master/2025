package org.example.controller;

import org.example.constant.HttpConstants;
import org.example.constant.ServiceConstants;
import org.example.domain.AjaxResponse;
import org.example.domain.Role;
import org.example.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping
    public AjaxResponse getAllRoles(@RequestParam Map<String, Object> params) {
        return new AjaxResponse(ServiceConstants.QUERY_SUCCESS,
                roleService.findAllRoles(params),
                HttpConstants.HTTP_STATUS_OK);
    }

    @PostMapping
    public AjaxResponse createRole(@RequestBody Role role) {
        return new AjaxResponse(ServiceConstants.UPDATE_SUCCESS,
                roleService.createRole(role),
                HttpConstants.HTTP_STATUS_OK);
    }

    @PutMapping("/{id}")
    public AjaxResponse updateRole(@RequestBody Role role) {
        return new AjaxResponse(ServiceConstants.UPDATE_SUCCESS,
                roleService.updateRole(role),
                HttpConstants.HTTP_STATUS_OK);
    }

    @DeleteMapping("/{id}")
    public AjaxResponse deleteRole(@PathVariable Long id) {
        roleService.deleteRole(id);
        return new AjaxResponse(ServiceConstants.UPDATE_SUCCESS,
                null,
                HttpConstants.HTTP_STATUS_OK);
    }
}
