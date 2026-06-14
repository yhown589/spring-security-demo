package com.yhown.lars.api.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

@Data
public class DialogueTextVO implements Serializable {
    private Long id;

    /**
     * 提问文本
     */
    private String questionEnText;

    /**
     * SHA256值
     */
    private String questionEnTextSha256;

    /**
     * 中文翻译
     */
    private String questionZhText;

    /**
     * 回答文本
     */
    private String answerEnText;

    /**
     * SHA256值
     */
    private String answerEnTextSha256;

    /**
     * 中文翻译
     */
    private String answerZhText;

    /**
     * 源
     */
    private String source;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    private LocalDateTime updateTime;

    /**
     * 创建人
     */
    private Long createUser;

    /**
     * 更新人
     */
    private Long updateUser;
}
