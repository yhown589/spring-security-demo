package com.yhown.lars.infrastructure.mybatisplus.service;

import com.yhown.lars.infrastructure.mybatisplus.converter.DialogueTextAggVOConverter;
import com.yhown.lars.infrastructure.mybatisplus.converter.DialogueTextVOConverter;
import com.yhown.lars.infrastructure.mybatisplus.repository.DialogueTextRepository;
import lombok.extern.slf4j.Slf4j;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class DialogueTextServiceImpl implements DialogueTextService{

    protected final DialogueTextRepository dialogueTextRepository;
    private final DialogueTextVOConverter dialogueTextVOConverter = Mappers.getMapper(DialogueTextVOConverter.class);
    private final DialogueTextAggVOConverter dialogueTextAggVOConverter = Mappers.getMapper(DialogueTextAggVOConverter.class);
    
    public DialogueTextServiceImpl(DialogueTextRepository dialogueTextRepository) {
        this.dialogueTextRepository = dialogueTextRepository;
    }
     
}
