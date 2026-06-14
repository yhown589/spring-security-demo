package com.yhown.lars.infrastructure.mybatisplus.context;

import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.yhown.lars.infrastructure.mybatisplus.entity.DialogueTextEntity;
import com.yhown.lars.infrastructure.mybatisplus.pagination.PageContext;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@SuperBuilder
public class DialogueTextContext extends PageContext implements Serializable {

    /**
     * 
     */
    private Long id;
    /**
     * in
     */
    private Collection<Long> containsIdList;
    /**
     * 开始于
     */
    private Long startId;
    /**
     * 截止于
     */
    private Long endId;
    
    /**
     * 提问文本
     */
    private String questionEnText;
    /**
     * in提问文本
     */
    private Collection<String> containsQuestionEnTextList;
    /**
     * like提问文本
     */
    private String questionEnTextLike;
    /**
     * likeLeft提问文本
     */
    private String questionEnTextLikeLeft;
    /**
     * likeRight提问文本
     */
    private String questionEnTextLikeRight;
    
    /**
     * SHA256值
     */
    private String questionEnTextSha256;
    /**
     * inSHA256值
     */
    private Collection<String> containsQuestionEnTextSha256List;
    /**
     * likeSHA256值
     */
    private String questionEnTextSha256Like;
    /**
     * likeLeftSHA256值
     */
    private String questionEnTextSha256LikeLeft;
    /**
     * likeRightSHA256值
     */
    private String questionEnTextSha256LikeRight;
    
    /**
     * 中文翻译
     */
    private String questionZhText;
    /**
     * in中文翻译
     */
    private Collection<String> containsQuestionZhTextList;
    /**
     * like中文翻译
     */
    private String questionZhTextLike;
    /**
     * likeLeft中文翻译
     */
    private String questionZhTextLikeLeft;
    /**
     * likeRight中文翻译
     */
    private String questionZhTextLikeRight;
    
    /**
     * 回答文本
     */
    private String answerEnText;
    /**
     * in回答文本
     */
    private Collection<String> containsAnswerEnTextList;
    /**
     * like回答文本
     */
    private String answerEnTextLike;
    /**
     * likeLeft回答文本
     */
    private String answerEnTextLikeLeft;
    /**
     * likeRight回答文本
     */
    private String answerEnTextLikeRight;
    
    /**
     * SHA256值
     */
    private String answerEnTextSha256;
    /**
     * inSHA256值
     */
    private Collection<String> containsAnswerEnTextSha256List;
    /**
     * likeSHA256值
     */
    private String answerEnTextSha256Like;
    /**
     * likeLeftSHA256值
     */
    private String answerEnTextSha256LikeLeft;
    /**
     * likeRightSHA256值
     */
    private String answerEnTextSha256LikeRight;
    
    /**
     * 中文翻译
     */
    private String answerZhText;
    /**
     * in中文翻译
     */
    private Collection<String> containsAnswerZhTextList;
    /**
     * like中文翻译
     */
    private String answerZhTextLike;
    /**
     * likeLeft中文翻译
     */
    private String answerZhTextLikeLeft;
    /**
     * likeRight中文翻译
     */
    private String answerZhTextLikeRight;
    
    /**
     * 源
     */
    private String source;
    /**
     * in源
     */
    private Collection<String> containsSourceList;
    /**
     * like源
     */
    private String sourceLike;
    /**
     * likeLeft源
     */
    private String sourceLikeLeft;
    /**
     * likeRight源
     */
    private String sourceLikeRight;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * in创建时间
     */
    private Collection<LocalDateTime> containsCreateTimeList;
    /**
     * 开始于创建时间
     */
    private LocalDateTime startCreateTime;
    /**
     * 截止于创建时间
     */
    private LocalDateTime endCreateTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
    /**
     * in更新时间
     */
    private Collection<LocalDateTime> containsUpdateTimeList;
    /**
     * 开始于更新时间
     */
    private LocalDateTime startUpdateTime;
    /**
     * 截止于更新时间
     */
    private LocalDateTime endUpdateTime;
    
    /**
     * 创建人
     */
    private Long createUser;
    /**
     * in创建人
     */
    private Collection<Long> containsCreateUserList;
    /**
     * 开始于创建人
     */
    private Long startCreateUser;
    /**
     * 截止于创建人
     */
    private Long endCreateUser;
    
    /**
     * 更新人
     */
    private Long updateUser;
    /**
     * in更新人
     */
    private Collection<Long> containsUpdateUserList;
    /**
     * 开始于更新人
     */
    private Long startUpdateUser;
    /**
     * 截止于更新人
     */
    private Long endUpdateUser;
    

    /**
     * 多字段升序排列
     */
    private SFunction<DialogueTextEntity, ?>[] orderByAsc;

    /**
     * 多字段降序排列
     */
    private SFunction<DialogueTextEntity, ?>[] orderByDesc;

}
