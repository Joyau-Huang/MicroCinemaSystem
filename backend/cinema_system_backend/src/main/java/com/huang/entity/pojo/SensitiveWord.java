package com.huang.entity.pojo;

/**
 * 敏感词
 */
public class SensitiveWord {
    private Integer id;
    private String words;

    public SensitiveWord() {
    }

    public SensitiveWord(Integer id, String words) {
        this.id = id;
        this.words = words;
    }

    /**
     * 获取
     * @return id
     */
    public Integer getId() {
        return id;
    }

    /**
     * 设置
     * @param id
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * 获取
     * @return words
     */
    public String getWords() {
        return words;
    }

    /**
     * 设置
     * @param words
     */
    public void setWords(String words) {
        this.words = words;
    }

    public String toString() {
        return "SensitiveWord{id = " + id + ", words = " + words + "}";
    }
}
