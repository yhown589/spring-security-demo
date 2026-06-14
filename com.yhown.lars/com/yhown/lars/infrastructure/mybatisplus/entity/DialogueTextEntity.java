package com.yhown.lars.infrastructure.mybatisplus.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@TableName("`dialogue_text`")
@SuperBuilder
public class DialogueTextEntity implements Serializable {

    /**
     * 
     */
    @TableId(value = "`id`", type = IdType.ASSIGN_ID)
    private Long id;
    

    /**
     * 提问文本
     */
    @TableField(value = "`question_en_text`")
    private String questionEnText;

    /**
     * SHA256值
     */
    @TableField(value = "`question_en_text_sha256`")
    private String questionEnTextSha256;

    /**
     * 中文翻译
     */
    @TableField(value = "`question_zh_text`")
    private String questionZhText;

    /**
     * 回答文本
     */
    @TableField(value = "`answer_en_text`")
    private String answerEnText;

    /**
     * SHA256值
     */
    @TableField(value = "`answer_en_text_sha256`")
    private String answerEnTextSha256;

    /**
     * 中文翻译
     */
    @TableField(value = "`answer_zh_text`")
    private String answerZhText;

    /**
     * 源
     */
    @TableField(value = "`source`")
    private String source;

    /**
     * 创建时间
     */
    @TableField(value = "`create_time`", updateStrategy = FieldStrategy.NEVER, fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    

    /**
     * 更新时间
     */
    @TableField(value = "`update_time`", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    

    /**
     * 创建人
     */
    @TableField(value = "`create_user`", updateStrategy = FieldStrategy.NEVER, fill = FieldFill.INSERT)
    private Long createUser;
    

    /**
     * 更新人
     */
    @TableField(value = "`update_user`", fill = FieldFill.INSERT_UPDATE)
    private Long updateUser;
        
}
