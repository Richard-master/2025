package org.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.mapper.CharacteristicMapper;
import org.example.model.Characteristic;
import org.example.service.CharacteristicService;
import org.springframework.stereotype.Service;

@Service
public class CharacteristicServiceImpl extends ServiceImpl<CharacteristicMapper, Characteristic> implements CharacteristicService {
}
