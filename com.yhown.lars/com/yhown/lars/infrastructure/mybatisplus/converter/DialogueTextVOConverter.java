package com.yhown.lars.infrastructure.mybatisplus.converter;

import com.yhown.lars.infrastructure.mybatisplus.entity.DialogueTextEntity;
import com.yhown.lars.lib.mapstruct.MapstructConverter;
import com.yhown.lars.api.vo.DialogueTextVO;
import org.mapstruct.Mapper;

@Mapper
public interface DialogueTextVOConverter extends MapstructConverter<DialogueTextEntity, DialogueTextVO> {

}
