package com.yhown.lars.infrastructure.mybatisplus.repository;

import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yhown.lars.infrastructure.mybatisplus.entity.DialogueTextEntity;

import java.util.List;

public interface DialogueTextRepository extends IService<DialogueTextEntity> {

    /**
     * 通用的范围查询构造器
     *
     * @param start  范围起点
     * @param end    范围终点
     * @param column 实体类的 Getter 方法引用
     * @param <C>    字段类型（限定为可比较类型，如 Number 和 Time
     * @return 实体类集合
     */
    <C extends Comparable<? super C>> List<DialogueTextEntity> listComparableRange(C start, C end, SFunction<DialogueTextEntity, C> column);

    /**
     * 根据指定字段进行 IN 范围查询
     *
     * @param valueList 值的集合（类型由字段决定）
     * @param column    字段引用（例如 ExampleSentenceEntity::getId）
     */
    <C> List<DialogueTextEntity> listInRange(List<C> valueList, SFunction<DialogueTextEntity, C> column);
    
}
