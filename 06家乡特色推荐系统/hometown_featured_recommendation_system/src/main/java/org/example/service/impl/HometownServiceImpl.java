package org.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.mapper.HometownMapper;
import org.example.model.Hometown;
import org.example.service.HometownService;
import org.springframework.stereotype.Service;

@Service
public class HometownServiceImpl extends ServiceImpl<HometownMapper, Hometown> implements HometownService {
}
