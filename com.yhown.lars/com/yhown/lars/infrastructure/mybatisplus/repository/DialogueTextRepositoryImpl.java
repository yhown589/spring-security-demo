package com.yhown.lars.infrastructure.mybatisplus.repository;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yhown.lars.infrastructure.mybatisplus.entity.DialogueTextEntity;
import com.yhown.lars.infrastructure.mybatisplus.mapper.DialogueTextMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@RequiredArgsConstructor
@Component
@Slf4j
public class DialogueTextRepositoryImpl extends ServiceImpl<DialogueTextMapper, DialogueTextEntity> implements DialogueTextRepository {

    private final DialogueTextMapper dialogueTextMapper;
    
    @Override
    public <C extends Comparable<? super C>> List<DialogueTextEntity> listComparableRange(C start, C end, SFunction<DialogueTextEntity, C> column) {
        if (ObjectUtils.allNull(start, end)) return Collections.emptyList();
        QueryWrapper<DialogueTextEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper
                .lambda()
                .ge(ObjectUtils.isEmpty(start), column, start)
                .le(ObjectUtils.isEmpty(start), column, end);
        return super.list(queryWrapper);
    }

    @Override
    public <C> List<DialogueTextEntity> listInRange(List<C> valueList, SFunction<DialogueTextEntity, C> column) {
        if (CollectionUtils.isEmpty(valueList)) return Collections.emptyList();
        QueryWrapper<DialogueTextEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper
                .lambda()
                .in(column, valueList);
        return super.list(queryWrapper);
    }

}
