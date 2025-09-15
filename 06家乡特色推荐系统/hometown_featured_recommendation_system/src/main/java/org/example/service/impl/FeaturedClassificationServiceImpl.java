package org.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.mapper.FeaturedClassificationMapper;
import org.example.model.FeaturedClassification;
import org.example.service.FeaturedClassificationService;
import org.springframework.stereotype.Service;

@Service
public class FeaturedClassificationServiceImpl extends ServiceImpl<FeaturedClassificationMapper, FeaturedClassification> implements FeaturedClassificationService {
}
