package com.yhown.lars.infrastructure.mybatisplus.querywrapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yhown.lars.infrastructure.mybatisplus.context.DialogueTextContext;
import com.yhown.lars.infrastructure.mybatisplus.entity.DialogueTextEntity;
import com.yhown.lars.infrastructure.mybatisplus.utils.MybatisPlusUtils;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.stream.Collectors;

public class DialogueTextQueryWrapper {
private DialogueTextQueryWrapper() {
    }

    public static QueryWrapper<DialogueTextEntity> buildQueryWrapper(DialogueTextContext queryContext) {
        QueryWrapper<DialogueTextEntity> queryWrapper = new QueryWrapper<>();
        // @formatter:off
        queryWrapper.lambda()
                // 列名：id，数据类型：bigint
                .eq(ObjectUtils.isNotEmpty(queryContext.getId()),DialogueTextEntity::getId,queryContext.getId())
                .in(CollectionUtils.isNotEmpty(queryContext.getContainsIdList()),DialogueTextEntity::getId,queryContext.getContainsIdList())
                .ge(ObjectUtils.isNotEmpty(queryContext.getStartId()),DialogueTextEntity::getId,queryContext.getStartId())
                .le(ObjectUtils.isNotEmpty(queryContext.getEndId()),DialogueTextEntity::getId,queryContext.getEndId())
                // 列名：question_en_text，数据类型：text
                .eq(ObjectUtils.isNotEmpty(queryContext.getQuestionEnText()),DialogueTextEntity::getQuestionEnText,queryContext.getQuestionEnText())
                .in(CollectionUtils.isNotEmpty(queryContext.getContainsQuestionEnTextList()),DialogueTextEntity::getQuestionEnText,queryContext.getContainsQuestionEnTextList())
                .like(StringUtils.isNotBlank(queryContext.getQuestionEnTextLike()),DialogueTextEntity::getQuestionEnText,queryContext.getQuestionEnTextLike())
                .likeLeft(StringUtils.isNotBlank(queryContext.getQuestionEnTextLikeLeft()),DialogueTextEntity::getQuestionEnText,queryContext.getQuestionEnTextLikeLeft())
                .likeRight(StringUtils.isNotBlank(queryContext.getQuestionEnTextLikeRight()),DialogueTextEntity::getQuestionEnText,queryContext.getQuestionEnTextLikeRight())
                // 列名：question_en_text_sha256，数据类型：char
                .eq(ObjectUtils.isNotEmpty(queryContext.getQuestionEnTextSha256()),DialogueTextEntity::getQuestionEnTextSha256,queryContext.getQuestionEnTextSha256())
                .in(CollectionUtils.isNotEmpty(queryContext.getContainsQuestionEnTextSha256List()),DialogueTextEntity::getQuestionEnTextSha256,queryContext.getContainsQuestionEnTextSha256List())
                .like(StringUtils.isNotBlank(queryContext.getQuestionEnTextSha256Like()),DialogueTextEntity::getQuestionEnTextSha256,queryContext.getQuestionEnTextSha256Like())
                .likeLeft(StringUtils.isNotBlank(queryContext.getQuestionEnTextSha256LikeLeft()),DialogueTextEntity::getQuestionEnTextSha256,queryContext.getQuestionEnTextSha256LikeLeft())
                .likeRight(StringUtils.isNotBlank(queryContext.getQuestionEnTextSha256LikeRight()),DialogueTextEntity::getQuestionEnTextSha256,queryContext.getQuestionEnTextSha256LikeRight())
                // 列名：question_zh_text，数据类型：text
                .eq(ObjectUtils.isNotEmpty(queryContext.getQuestionZhText()),DialogueTextEntity::getQuestionZhText,queryContext.getQuestionZhText())
                .in(CollectionUtils.isNotEmpty(queryContext.getContainsQuestionZhTextList()),DialogueTextEntity::getQuestionZhText,queryContext.getContainsQuestionZhTextList())
                .like(StringUtils.isNotBlank(queryContext.getQuestionZhTextLike()),DialogueTextEntity::getQuestionZhText,queryContext.getQuestionZhTextLike())
                .likeLeft(StringUtils.isNotBlank(queryContext.getQuestionZhTextLikeLeft()),DialogueTextEntity::getQuestionZhText,queryContext.getQuestionZhTextLikeLeft())
                .likeRight(StringUtils.isNotBlank(queryContext.getQuestionZhTextLikeRight()),DialogueTextEntity::getQuestionZhText,queryContext.getQuestionZhTextLikeRight())
                // 列名：answer_en_text，数据类型：text
                .eq(ObjectUtils.isNotEmpty(queryContext.getAnswerEnText()),DialogueTextEntity::getAnswerEnText,queryContext.getAnswerEnText())
                .in(CollectionUtils.isNotEmpty(queryContext.getContainsAnswerEnTextList()),DialogueTextEntity::getAnswerEnText,queryContext.getContainsAnswerEnTextList())
                .like(StringUtils.isNotBlank(queryContext.getAnswerEnTextLike()),DialogueTextEntity::getAnswerEnText,queryContext.getAnswerEnTextLike())
                .likeLeft(StringUtils.isNotBlank(queryContext.getAnswerEnTextLikeLeft()),DialogueTextEntity::getAnswerEnText,queryContext.getAnswerEnTextLikeLeft())
                .likeRight(StringUtils.isNotBlank(queryContext.getAnswerEnTextLikeRight()),DialogueTextEntity::getAnswerEnText,queryContext.getAnswerEnTextLikeRight())
                // 列名：answer_en_text_sha256，数据类型：char
                .eq(ObjectUtils.isNotEmpty(queryContext.getAnswerEnTextSha256()),DialogueTextEntity::getAnswerEnTextSha256,queryContext.getAnswerEnTextSha256())
                .in(CollectionUtils.isNotEmpty(queryContext.getContainsAnswerEnTextSha256List()),DialogueTextEntity::getAnswerEnTextSha256,queryContext.getContainsAnswerEnTextSha256List())
                .like(StringUtils.isNotBlank(queryContext.getAnswerEnTextSha256Like()),DialogueTextEntity::getAnswerEnTextSha256,queryContext.getAnswerEnTextSha256Like())
                .likeLeft(StringUtils.isNotBlank(queryContext.getAnswerEnTextSha256LikeLeft()),DialogueTextEntity::getAnswerEnTextSha256,queryContext.getAnswerEnTextSha256LikeLeft())
                .likeRight(StringUtils.isNotBlank(queryContext.getAnswerEnTextSha256LikeRight()),DialogueTextEntity::getAnswerEnTextSha256,queryContext.getAnswerEnTextSha256LikeRight())
                // 列名：answer_zh_text，数据类型：text
                .eq(ObjectUtils.isNotEmpty(queryContext.getAnswerZhText()),DialogueTextEntity::getAnswerZhText,queryContext.getAnswerZhText())
                .in(CollectionUtils.isNotEmpty(queryContext.getContainsAnswerZhTextList()),DialogueTextEntity::getAnswerZhText,queryContext.getContainsAnswerZhTextList())
                .like(StringUtils.isNotBlank(queryContext.getAnswerZhTextLike()),DialogueTextEntity::getAnswerZhText,queryContext.getAnswerZhTextLike())
                .likeLeft(StringUtils.isNotBlank(queryContext.getAnswerZhTextLikeLeft()),DialogueTextEntity::getAnswerZhText,queryContext.getAnswerZhTextLikeLeft())
                .likeRight(StringUtils.isNotBlank(queryContext.getAnswerZhTextLikeRight()),DialogueTextEntity::getAnswerZhText,queryContext.getAnswerZhTextLikeRight())
                // 列名：source，数据类型：varchar
                .eq(ObjectUtils.isNotEmpty(queryContext.getSource()),DialogueTextEntity::getSource,queryContext.getSource())
                .in(CollectionUtils.isNotEmpty(queryContext.getContainsSourceList()),DialogueTextEntity::getSource,queryContext.getContainsSourceList())
                .like(StringUtils.isNotBlank(queryContext.getSourceLike()),DialogueTextEntity::getSource,queryContext.getSourceLike())
                .likeLeft(StringUtils.isNotBlank(queryContext.getSourceLikeLeft()),DialogueTextEntity::getSource,queryContext.getSourceLikeLeft())
                .likeRight(StringUtils.isNotBlank(queryContext.getSourceLikeRight()),DialogueTextEntity::getSource,queryContext.getSourceLikeRight())
                // 列名：create_time，数据类型：datetime
                .eq(ObjectUtils.isNotEmpty(queryContext.getCreateTime()),DialogueTextEntity::getCreateTime,queryContext.getCreateTime())
                .in(CollectionUtils.isNotEmpty(queryContext.getContainsCreateTimeList()),DialogueTextEntity::getCreateTime,queryContext.getContainsCreateTimeList())
                .ge(ObjectUtils.isNotEmpty(queryContext.getStartCreateTime()),DialogueTextEntity::getCreateTime,queryContext.getStartCreateTime())
                .le(ObjectUtils.isNotEmpty(queryContext.getEndCreateTime()),DialogueTextEntity::getCreateTime,queryContext.getEndCreateTime())
                // 列名：update_time，数据类型：datetime
                .eq(ObjectUtils.isNotEmpty(queryContext.getUpdateTime()),DialogueTextEntity::getUpdateTime,queryContext.getUpdateTime())
                .in(CollectionUtils.isNotEmpty(queryContext.getContainsUpdateTimeList()),DialogueTextEntity::getUpdateTime,queryContext.getContainsUpdateTimeList())
                .ge(ObjectUtils.isNotEmpty(queryContext.getStartUpdateTime()),DialogueTextEntity::getUpdateTime,queryContext.getStartUpdateTime())
                .le(ObjectUtils.isNotEmpty(queryContext.getEndUpdateTime()),DialogueTextEntity::getUpdateTime,queryContext.getEndUpdateTime())
                // 列名：create_user，数据类型：bigint
                .eq(ObjectUtils.isNotEmpty(queryContext.getCreateUser()),DialogueTextEntity::getCreateUser,queryContext.getCreateUser())
                .in(CollectionUtils.isNotEmpty(queryContext.getContainsCreateUserList()),DialogueTextEntity::getCreateUser,queryContext.getContainsCreateUserList())
                .ge(ObjectUtils.isNotEmpty(queryContext.getStartCreateUser()),DialogueTextEntity::getCreateUser,queryContext.getStartCreateUser())
                .le(ObjectUtils.isNotEmpty(queryContext.getEndCreateUser()),DialogueTextEntity::getCreateUser,queryContext.getEndCreateUser())
                // 列名：update_user，数据类型：bigint
                .eq(ObjectUtils.isNotEmpty(queryContext.getUpdateUser()),DialogueTextEntity::getUpdateUser,queryContext.getUpdateUser())
                .in(CollectionUtils.isNotEmpty(queryContext.getContainsUpdateUserList()),DialogueTextEntity::getUpdateUser,queryContext.getContainsUpdateUserList())
                .ge(ObjectUtils.isNotEmpty(queryContext.getStartUpdateUser()),DialogueTextEntity::getUpdateUser,queryContext.getStartUpdateUser())
                .le(ObjectUtils.isNotEmpty(queryContext.getEndUpdateUser()),DialogueTextEntity::getUpdateUser,queryContext.getEndUpdateUser());
    
        // 升序
        if(ObjectUtils.isNotEmpty(queryContext.getOrderByAsc())){
            queryWrapper.orderByAsc(Arrays.stream(queryContext.getOrderByAsc()).map(lambda -> MybatisPlusUtils.getColumnName(lambda, DialogueTextEntity.class)).collect(Collectors.toList()));
        }

        // 降序
        if(ObjectUtils.isNotEmpty(queryContext.getOrderByDesc())){
            queryWrapper.orderByDesc(Arrays.stream(queryContext.getOrderByDesc()).map(lambda -> MybatisPlusUtils.getColumnName(lambda, DialogueTextEntity.class)).collect(Collectors.toList()));
        }
    
        return queryWrapper;
    }
}
