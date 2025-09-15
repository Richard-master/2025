package org.example.service;

import org.example.domain.Menu;
import org.example.domain.Role;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.MenuRepository;
import org.example.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.Predicate;
import java.util.*;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private MenuRepository menuRepository;

    public List<Role> findAllRoles(Map<String, Object> params) {
        Specification<Role> specification = (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (params.get("roleName") != null && !params.get("roleName").toString().isEmpty()) {
                predicates.add(criteriaBuilder.like(root.get("roleName"), "%" + params.get("roleName") + "%"));
            }
            if (params.get("permissions") != null && !params.get("permissions").toString().isEmpty()) {
                predicates.add(criteriaBuilder.like(root.join("permissions").get("name"), "%" + params.get("permissions") + "%"));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

        return roleRepository.findAll(specification);
    }

    public Role createRole(Role role) {
        return roleRepository.save(role);
    }

//    public Role updateRole(Long id, Role roleDetails, Set<Long> menuIds) {
//        Role role = roleRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Role not found"));
//        role.setRoleName(roleDetails.getRoleName());
//        List<Menu> menuList = menuRepository.findAllById(menuIds);
//        Set<Menu> menus = new HashSet<>(menuList);
//        role.setMenus(menus);
//        return roleRepository.save(role);
//    }

    public Role updateRole(Role role) {
        return roleRepository.save(role);
    }

    public void deleteRole(Long id) {
        roleRepository.deleteById(id);
    }
}
