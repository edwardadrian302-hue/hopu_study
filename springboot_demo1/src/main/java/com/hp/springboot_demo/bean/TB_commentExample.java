package com.hp.springboot_demo.bean;

import java.util.ArrayList;
import java.util.List;

public class TB_commentExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public TB_commentExample() {
        oredCriteria = new ArrayList<Criteria>();
    }

    public void setOrderByClause(String orderByClause) {
        this.orderByClause = orderByClause;
    }

    public String getOrderByClause() {
        return orderByClause;
    }

    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }

    public boolean isDistinct() {
        return distinct;
    }

    public List<Criteria> getOredCriteria() {
        return oredCriteria;
    }

    public void or(Criteria criteria) {
        oredCriteria.add(criteria);
    }

    public Criteria or() {
        Criteria criteria = createCriteriaInternal();
        oredCriteria.add(criteria);
        return criteria;
    }

    public Criteria createCriteria() {
        Criteria criteria = createCriteriaInternal();
        if (oredCriteria.size() == 0) {
            oredCriteria.add(criteria);
        }
        return criteria;
    }

    protected Criteria createCriteriaInternal() {
        Criteria criteria = new Criteria();
        return criteria;
    }

    public void clear() {
        oredCriteria.clear();
        orderByClause = null;
        distinct = false;
    }

    protected abstract static class GeneratedCriteria {
        protected List<Criterion> criteria;

        protected GeneratedCriteria() {
            super();
            criteria = new ArrayList<Criterion>();
        }

        public boolean isValid() {
            return criteria.size() > 0;
        }

        public List<Criterion> getAllCriteria() {
            return criteria;
        }

        public List<Criterion> getCriteria() {
            return criteria;
        }

        protected void addCriterion(String condition) {
            if (condition == null) {
                throw new RuntimeException("Value for condition cannot be null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object value, String property) {
            if (value == null) {
                throw new RuntimeException("Value for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value));
        }

        protected void addCriterion(String condition, Object value1, Object value2, String property) {
            if (value1 == null || value2 == null) {
                throw new RuntimeException("Between values for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value1, value2));
        }

        public Criteria andCommentIdIsNull() {
            addCriterion("comment_id is null");
            return (Criteria) this;
        }

        public Criteria andCommentIdIsNotNull() {
            addCriterion("comment_id is not null");
            return (Criteria) this;
        }

        public Criteria andCommentIdEqualTo(Integer value) {
            addCriterion("comment_id =", value, "commentId");
            return (Criteria) this;
        }

        public Criteria andCommentIdNotEqualTo(Integer value) {
            addCriterion("comment_id <>", value, "commentId");
            return (Criteria) this;
        }

        public Criteria andCommentIdGreaterThan(Integer value) {
            addCriterion("comment_id >", value, "commentId");
            return (Criteria) this;
        }

        public Criteria andCommentIdGreaterThanOrEqualTo(Integer value) {
            addCriterion("comment_id >=", value, "commentId");
            return (Criteria) this;
        }

        public Criteria andCommentIdLessThan(Integer value) {
            addCriterion("comment_id <", value, "commentId");
            return (Criteria) this;
        }

        public Criteria andCommentIdLessThanOrEqualTo(Integer value) {
            addCriterion("comment_id <=", value, "commentId");
            return (Criteria) this;
        }

        public Criteria andCommentIdIn(List<Integer> values) {
            addCriterion("comment_id in", values, "commentId");
            return (Criteria) this;
        }

        public Criteria andCommentIdNotIn(List<Integer> values) {
            addCriterion("comment_id not in", values, "commentId");
            return (Criteria) this;
        }

        public Criteria andCommentIdBetween(Integer value1, Integer value2) {
            addCriterion("comment_id between", value1, value2, "commentId");
            return (Criteria) this;
        }

        public Criteria andCommentIdNotBetween(Integer value1, Integer value2) {
            addCriterion("comment_id not between", value1, value2, "commentId");
            return (Criteria) this;
        }

        public Criteria andCommentContentIsNull() {
            addCriterion("comment_content is null");
            return (Criteria) this;
        }

        public Criteria andCommentContentIsNotNull() {
            addCriterion("comment_content is not null");
            return (Criteria) this;
        }

        public Criteria andCommentContentEqualTo(String value) {
            addCriterion("comment_content =", value, "commentContent");
            return (Criteria) this;
        }

        public Criteria andCommentContentNotEqualTo(String value) {
            addCriterion("comment_content <>", value, "commentContent");
            return (Criteria) this;
        }

        public Criteria andCommentContentGreaterThan(String value) {
            addCriterion("comment_content >", value, "commentContent");
            return (Criteria) this;
        }

        public Criteria andCommentContentGreaterThanOrEqualTo(String value) {
            addCriterion("comment_content >=", value, "commentContent");
            return (Criteria) this;
        }

        public Criteria andCommentContentLessThan(String value) {
            addCriterion("comment_content <", value, "commentContent");
            return (Criteria) this;
        }

        public Criteria andCommentContentLessThanOrEqualTo(String value) {
            addCriterion("comment_content <=", value, "commentContent");
            return (Criteria) this;
        }

        public Criteria andCommentContentLike(String value) {
            addCriterion("comment_content like", value, "commentContent");
            return (Criteria) this;
        }

        public Criteria andCommentContentNotLike(String value) {
            addCriterion("comment_content not like", value, "commentContent");
            return (Criteria) this;
        }

        public Criteria andCommentContentIn(List<String> values) {
            addCriterion("comment_content in", values, "commentContent");
            return (Criteria) this;
        }

        public Criteria andCommentContentNotIn(List<String> values) {
            addCriterion("comment_content not in", values, "commentContent");
            return (Criteria) this;
        }

        public Criteria andCommentContentBetween(String value1, String value2) {
            addCriterion("comment_content between", value1, value2, "commentContent");
            return (Criteria) this;
        }

        public Criteria andCommentContentNotBetween(String value1, String value2) {
            addCriterion("comment_content not between", value1, value2, "commentContent");
            return (Criteria) this;
        }

        public Criteria andCommentDeliverIsNull() {
            addCriterion("comment_deliver is null");
            return (Criteria) this;
        }

        public Criteria andCommentDeliverIsNotNull() {
            addCriterion("comment_deliver is not null");
            return (Criteria) this;
        }

        public Criteria andCommentDeliverEqualTo(Integer value) {
            addCriterion("comment_deliver =", value, "commentDeliver");
            return (Criteria) this;
        }

        public Criteria andCommentDeliverNotEqualTo(Integer value) {
            addCriterion("comment_deliver <>", value, "commentDeliver");
            return (Criteria) this;
        }

        public Criteria andCommentDeliverGreaterThan(Integer value) {
            addCriterion("comment_deliver >", value, "commentDeliver");
            return (Criteria) this;
        }

        public Criteria andCommentDeliverGreaterThanOrEqualTo(Integer value) {
            addCriterion("comment_deliver >=", value, "commentDeliver");
            return (Criteria) this;
        }

        public Criteria andCommentDeliverLessThan(Integer value) {
            addCriterion("comment_deliver <", value, "commentDeliver");
            return (Criteria) this;
        }

        public Criteria andCommentDeliverLessThanOrEqualTo(Integer value) {
            addCriterion("comment_deliver <=", value, "commentDeliver");
            return (Criteria) this;
        }

        public Criteria andCommentDeliverIn(List<Integer> values) {
            addCriterion("comment_deliver in", values, "commentDeliver");
            return (Criteria) this;
        }

        public Criteria andCommentDeliverNotIn(List<Integer> values) {
            addCriterion("comment_deliver not in", values, "commentDeliver");
            return (Criteria) this;
        }

        public Criteria andCommentDeliverBetween(Integer value1, Integer value2) {
            addCriterion("comment_deliver between", value1, value2, "commentDeliver");
            return (Criteria) this;
        }

        public Criteria andCommentDeliverNotBetween(Integer value1, Integer value2) {
            addCriterion("comment_deliver not between", value1, value2, "commentDeliver");
            return (Criteria) this;
        }

        public Criteria andCommentMoneyIsNull() {
            addCriterion("comment_money is null");
            return (Criteria) this;
        }

        public Criteria andCommentMoneyIsNotNull() {
            addCriterion("comment_money is not null");
            return (Criteria) this;
        }

        public Criteria andCommentMoneyEqualTo(Integer value) {
            addCriterion("comment_money =", value, "commentMoney");
            return (Criteria) this;
        }

        public Criteria andCommentMoneyNotEqualTo(Integer value) {
            addCriterion("comment_money <>", value, "commentMoney");
            return (Criteria) this;
        }

        public Criteria andCommentMoneyGreaterThan(Integer value) {
            addCriterion("comment_money >", value, "commentMoney");
            return (Criteria) this;
        }

        public Criteria andCommentMoneyGreaterThanOrEqualTo(Integer value) {
            addCriterion("comment_money >=", value, "commentMoney");
            return (Criteria) this;
        }

        public Criteria andCommentMoneyLessThan(Integer value) {
            addCriterion("comment_money <", value, "commentMoney");
            return (Criteria) this;
        }

        public Criteria andCommentMoneyLessThanOrEqualTo(Integer value) {
            addCriterion("comment_money <=", value, "commentMoney");
            return (Criteria) this;
        }

        public Criteria andCommentMoneyIn(List<Integer> values) {
            addCriterion("comment_money in", values, "commentMoney");
            return (Criteria) this;
        }

        public Criteria andCommentMoneyNotIn(List<Integer> values) {
            addCriterion("comment_money not in", values, "commentMoney");
            return (Criteria) this;
        }

        public Criteria andCommentMoneyBetween(Integer value1, Integer value2) {
            addCriterion("comment_money between", value1, value2, "commentMoney");
            return (Criteria) this;
        }

        public Criteria andCommentMoneyNotBetween(Integer value1, Integer value2) {
            addCriterion("comment_money not between", value1, value2, "commentMoney");
            return (Criteria) this;
        }

        public Criteria andCommentServiceIsNull() {
            addCriterion("comment_service is null");
            return (Criteria) this;
        }

        public Criteria andCommentServiceIsNotNull() {
            addCriterion("comment_service is not null");
            return (Criteria) this;
        }

        public Criteria andCommentServiceEqualTo(Integer value) {
            addCriterion("comment_service =", value, "commentService");
            return (Criteria) this;
        }

        public Criteria andCommentServiceNotEqualTo(Integer value) {
            addCriterion("comment_service <>", value, "commentService");
            return (Criteria) this;
        }

        public Criteria andCommentServiceGreaterThan(Integer value) {
            addCriterion("comment_service >", value, "commentService");
            return (Criteria) this;
        }

        public Criteria andCommentServiceGreaterThanOrEqualTo(Integer value) {
            addCriterion("comment_service >=", value, "commentService");
            return (Criteria) this;
        }

        public Criteria andCommentServiceLessThan(Integer value) {
            addCriterion("comment_service <", value, "commentService");
            return (Criteria) this;
        }

        public Criteria andCommentServiceLessThanOrEqualTo(Integer value) {
            addCriterion("comment_service <=", value, "commentService");
            return (Criteria) this;
        }

        public Criteria andCommentServiceIn(List<Integer> values) {
            addCriterion("comment_service in", values, "commentService");
            return (Criteria) this;
        }

        public Criteria andCommentServiceNotIn(List<Integer> values) {
            addCriterion("comment_service not in", values, "commentService");
            return (Criteria) this;
        }

        public Criteria andCommentServiceBetween(Integer value1, Integer value2) {
            addCriterion("comment_service between", value1, value2, "commentService");
            return (Criteria) this;
        }

        public Criteria andCommentServiceNotBetween(Integer value1, Integer value2) {
            addCriterion("comment_service not between", value1, value2, "commentService");
            return (Criteria) this;
        }

        public Criteria andUserIdIsNull() {
            addCriterion("user_id is null");
            return (Criteria) this;
        }

        public Criteria andUserIdIsNotNull() {
            addCriterion("user_id is not null");
            return (Criteria) this;
        }

        public Criteria andUserIdEqualTo(Integer value) {
            addCriterion("user_id =", value, "userId");
            return (Criteria) this;
        }

        public Criteria andUserIdNotEqualTo(Integer value) {
            addCriterion("user_id <>", value, "userId");
            return (Criteria) this;
        }

        public Criteria andUserIdGreaterThan(Integer value) {
            addCriterion("user_id >", value, "userId");
            return (Criteria) this;
        }

        public Criteria andUserIdGreaterThanOrEqualTo(Integer value) {
            addCriterion("user_id >=", value, "userId");
            return (Criteria) this;
        }

        public Criteria andUserIdLessThan(Integer value) {
            addCriterion("user_id <", value, "userId");
            return (Criteria) this;
        }

        public Criteria andUserIdLessThanOrEqualTo(Integer value) {
            addCriterion("user_id <=", value, "userId");
            return (Criteria) this;
        }

        public Criteria andUserIdIn(List<Integer> values) {
            addCriterion("user_id in", values, "userId");
            return (Criteria) this;
        }

        public Criteria andUserIdNotIn(List<Integer> values) {
            addCriterion("user_id not in", values, "userId");
            return (Criteria) this;
        }

        public Criteria andUserIdBetween(Integer value1, Integer value2) {
            addCriterion("user_id between", value1, value2, "userId");
            return (Criteria) this;
        }

        public Criteria andUserIdNotBetween(Integer value1, Integer value2) {
            addCriterion("user_id not between", value1, value2, "userId");
            return (Criteria) this;
        }
    }

    public static class Criteria extends GeneratedCriteria {

        protected Criteria() {
            super();
        }
    }

    public static class Criterion {
        private String condition;

        private Object value;

        private Object secondValue;

        private boolean noValue;

        private boolean singleValue;

        private boolean betweenValue;

        private boolean listValue;

        private String typeHandler;

        public String getCondition() {
            return condition;
        }

        public Object getValue() {
            return value;
        }

        public Object getSecondValue() {
            return secondValue;
        }

        public boolean isNoValue() {
            return noValue;
        }

        public boolean isSingleValue() {
            return singleValue;
        }

        public boolean isBetweenValue() {
            return betweenValue;
        }

        public boolean isListValue() {
            return listValue;
        }

        public String getTypeHandler() {
            return typeHandler;
        }

        protected Criterion(String condition) {
            super();
            this.condition = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        protected Criterion(String condition, Object value, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.typeHandler = typeHandler;
            if (value instanceof List<?>) {
                this.listValue = true;
            } else {
                this.singleValue = true;
            }
        }

        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        protected Criterion(String condition, Object value, Object secondValue, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.secondValue = secondValue;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        protected Criterion(String condition, Object value, Object secondValue) {
            this(condition, value, secondValue, null);
        }
    }
}