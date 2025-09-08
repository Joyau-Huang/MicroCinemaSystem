package com.huang.entity.dto;

/**
 * 接收话题模块中的图片偏移量参数
 */
public class ImagePositionDto {
    private Integer width;
    private Integer height;
    private Integer offsetX;
    private Integer offsetY;

    public ImagePositionDto() {
    }

    public ImagePositionDto(Integer width, Integer height, Integer offsetX, Integer offsetY) {
        this.width = width;
        this.height = height;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
    }

    /**
     * 获取
     * @return width
     */
    public Integer getWidth() {
        return width;
    }

    /**
     * 设置
     * @param width
     */
    public void setWidth(Integer width) {
        this.width = width;
    }

    /**
     * 获取
     * @return height
     */
    public Integer getHeight() {
        return height;
    }

    /**
     * 设置
     * @param height
     */
    public void setHeight(Integer height) {
        this.height = height;
    }

    /**
     * 获取
     * @return offsetX
     */
    public Integer getOffsetX() {
        return offsetX;
    }

    /**
     * 设置
     * @param offsetX
     */
    public void setOffsetX(Integer offsetX) {
        this.offsetX = offsetX;
    }

    /**
     * 获取
     * @return offsetY
     */
    public Integer getOffsetY() {
        return offsetY;
    }

    /**
     * 设置
     * @param offsetY
     */
    public void setOffsetY(Integer offsetY) {
        this.offsetY = offsetY;
    }

    public String toString() {
        return "ImagePositionDto{width = " + width + ", height = " + height + ", offsetX = " + offsetX + ", offsetY = " + offsetY + "}";
    }
}
