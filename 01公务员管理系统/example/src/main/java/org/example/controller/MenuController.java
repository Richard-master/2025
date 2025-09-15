package org.example.controller;

/**
 * @Classname
 * @Description
 */
import org.example.constant.HttpConstants;
import org.example.constant.ServiceConstants;
import org.example.domain.AjaxResponse;
import org.example.domain.Menu;
import org.example.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/menus")
public class MenuController {

    @Autowired
    private MenuService menuService;

    @GetMapping
    public AjaxResponse getAllMenus(@RequestParam Map<String, Object> params) {
        return new AjaxResponse(ServiceConstants.QUERY_SUCCESS,
                menuService.findAllMenus(params),
                HttpConstants.HTTP_STATUS_OK);
    }

    @PostMapping
    public AjaxResponse createMenu(@RequestBody Menu menu) {
        return new AjaxResponse(ServiceConstants.ADD_SUCCESS,
                menuService.createMenu(menu),
                HttpConstants.HTTP_STATUS_OK);
    }

    @PutMapping("/{id}")
    public AjaxResponse updateMenu(@RequestBody Menu menuDetails) {
        return new AjaxResponse(ServiceConstants.UPDATE_SUCCESS,
                menuService.updateMenu(menuDetails),
                HttpConstants.HTTP_STATUS_OK);
    }

    @DeleteMapping("/{id}")
    public AjaxResponse deleteMenu(@PathVariable Long id) {
        menuService.deleteMenu(id);
        return new AjaxResponse(ServiceConstants.DELETE_SUCCESS,
                null,
                HttpConstants.HTTP_STATUS_OK);
    }
}
