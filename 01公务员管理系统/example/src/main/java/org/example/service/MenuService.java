package org.example.service;

/**
 * @Classname
 * @Description
 */
import org.example.domain.Menu;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.MenuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class MenuService {

    @Autowired
    private MenuRepository menuRepository;

    public List<Menu> findAllMenus(Map<String, Object> params) {
        Specification<Menu> specification = (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (params.get("menuName") != null && !params.get("menuName").toString().isEmpty()) {
                predicates.add(criteriaBuilder.like(root.get("menuName"), "%" + params.get("menuName") + "%"));
            }
            if (params.get("path") != null && !params.get("path").toString().isEmpty()) {
                predicates.add(criteriaBuilder.like(root.get("path"), "%" + params.get("path") + "%"));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

        return menuRepository.findAll(specification);
    }

    public Menu createMenu(Menu menu) {
        return menuRepository.save(menu);
    }

    public Menu updateMenu(Menu menuDetails) {
        return menuRepository.save(menuDetails);
    }

    public void deleteMenu(Long id) {
        menuRepository.deleteById(id);
    }
}
