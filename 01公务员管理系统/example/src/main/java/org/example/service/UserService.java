package org.example.service;

import org.example.domain.User;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.Predicate; // 确保使用的是 javax.persistence.criteria.Predicate
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<User> findAllUsers(Map<String, Object> params) {
        Specification<User> specification = (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (params.get("username") != null && !params.get("username").toString().isEmpty()) {
                predicates.add(criteriaBuilder.like(root.get("username"), "%" + params.get("username") + "%"));
            }
            if (params.get("role") != null && !params.get("role").toString().isEmpty()) {
                predicates.add(criteriaBuilder.like(root.join("roles").get("roleName"), "%" + params.get("role") + "%"));
            }
            if (params.get("status") != null && !params.get("status").toString().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("status"), Boolean.valueOf(params.get("status").toString())));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

        return userRepository.findAll(specification);
    }

    public User createUser(User user) {
        String rawPassword = user.getPassword();
        String encodedPassword = passwordEncoder.encode(rawPassword);
        user.setPassword(encodedPassword);
        return userRepository.save(user);
    }

    public User updateUser(Long id, User userDetails) {

        Optional<User> user = userRepository.findById(userDetails.getId());
        if (Optional.ofNullable(userDetails.getPassword()).isPresent()) {
            String password = userDetails.getPassword();
            // 对密码进行操作
            userDetails.setPassword(passwordEncoder.encode(password));
            System.out.println("密码不为空：" + password);
        } else {
            userDetails.setPassword(user.get().getPassword());
            System.out.println("密码为空");
        }
        return userRepository.save(userDetails);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}