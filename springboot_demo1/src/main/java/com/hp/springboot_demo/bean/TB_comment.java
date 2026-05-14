package com.hp.springboot_demo.bean;

public class TB_comment {
    private Integer commentId;

    private String commentContent;

    private Integer commentDeliver;

    private Integer commentMoney;

    private Integer commentService;

    private Integer userId;

    public Integer getCommentId() {
        return commentId;
    }

    public void setCommentId(Integer commentId) {
        this.commentId = commentId;
    }

    public String getCommentContent() {
        return commentContent;
    }

    public void setCommentContent(String commentContent) {
        this.commentContent = commentContent == null ? null : commentContent.trim();
    }

    public Integer getCommentDeliver() {
        return commentDeliver;
    }

    public void setCommentDeliver(Integer commentDeliver) {
        this.commentDeliver = commentDeliver;
    }

    public Integer getCommentMoney() {
        return commentMoney;
    }

    public void setCommentMoney(Integer commentMoney) {
        this.commentMoney = commentMoney;
    }

    public Integer getCommentService() {
        return commentService;
    }

    public void setCommentService(Integer commentService) {
        this.commentService = commentService;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "TB_comment{" +
                "commentId=" + commentId +
                ", commentContent='" + commentContent + '\'' +
                ", commentDeliver=" + commentDeliver +
                ", commentMoney=" + commentMoney +
                ", commentService=" + commentService +
                ", userId=" + userId +
                '}';
    }
}