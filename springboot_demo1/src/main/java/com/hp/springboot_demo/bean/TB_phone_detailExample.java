package com.hp.springboot_demo.bean;

import java.util.ArrayList;
import java.util.List;

public class TB_phone_detailExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public TB_phone_detailExample() {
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

        public Criteria andPhoneDetailIdIsNull() {
            addCriterion("phone_detail_id is null");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailIdIsNotNull() {
            addCriterion("phone_detail_id is not null");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailIdEqualTo(Integer value) {
            addCriterion("phone_detail_id =", value, "phoneDetailId");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailIdNotEqualTo(Integer value) {
            addCriterion("phone_detail_id <>", value, "phoneDetailId");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailIdGreaterThan(Integer value) {
            addCriterion("phone_detail_id >", value, "phoneDetailId");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailIdGreaterThanOrEqualTo(Integer value) {
            addCriterion("phone_detail_id >=", value, "phoneDetailId");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailIdLessThan(Integer value) {
            addCriterion("phone_detail_id <", value, "phoneDetailId");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailIdLessThanOrEqualTo(Integer value) {
            addCriterion("phone_detail_id <=", value, "phoneDetailId");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailIdIn(List<Integer> values) {
            addCriterion("phone_detail_id in", values, "phoneDetailId");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailIdNotIn(List<Integer> values) {
            addCriterion("phone_detail_id not in", values, "phoneDetailId");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailIdBetween(Integer value1, Integer value2) {
            addCriterion("phone_detail_id between", value1, value2, "phoneDetailId");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailIdNotBetween(Integer value1, Integer value2) {
            addCriterion("phone_detail_id not between", value1, value2, "phoneDetailId");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailNameIsNull() {
            addCriterion("phone_detail_name is null");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailNameIsNotNull() {
            addCriterion("phone_detail_name is not null");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailNameEqualTo(String value) {
            addCriterion("phone_detail_name =", value, "phoneDetailName");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailNameNotEqualTo(String value) {
            addCriterion("phone_detail_name <>", value, "phoneDetailName");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailNameGreaterThan(String value) {
            addCriterion("phone_detail_name >", value, "phoneDetailName");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailNameGreaterThanOrEqualTo(String value) {
            addCriterion("phone_detail_name >=", value, "phoneDetailName");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailNameLessThan(String value) {
            addCriterion("phone_detail_name <", value, "phoneDetailName");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailNameLessThanOrEqualTo(String value) {
            addCriterion("phone_detail_name <=", value, "phoneDetailName");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailNameLike(String value) {
            addCriterion("phone_detail_name like", value, "phoneDetailName");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailNameNotLike(String value) {
            addCriterion("phone_detail_name not like", value, "phoneDetailName");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailNameIn(List<String> values) {
            addCriterion("phone_detail_name in", values, "phoneDetailName");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailNameNotIn(List<String> values) {
            addCriterion("phone_detail_name not in", values, "phoneDetailName");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailNameBetween(String value1, String value2) {
            addCriterion("phone_detail_name between", value1, value2, "phoneDetailName");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailNameNotBetween(String value1, String value2) {
            addCriterion("phone_detail_name not between", value1, value2, "phoneDetailName");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailDescribeIsNull() {
            addCriterion("phone_detail_describe is null");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailDescribeIsNotNull() {
            addCriterion("phone_detail_describe is not null");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailDescribeEqualTo(String value) {
            addCriterion("phone_detail_describe =", value, "phoneDetailDescribe");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailDescribeNotEqualTo(String value) {
            addCriterion("phone_detail_describe <>", value, "phoneDetailDescribe");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailDescribeGreaterThan(String value) {
            addCriterion("phone_detail_describe >", value, "phoneDetailDescribe");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailDescribeGreaterThanOrEqualTo(String value) {
            addCriterion("phone_detail_describe >=", value, "phoneDetailDescribe");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailDescribeLessThan(String value) {
            addCriterion("phone_detail_describe <", value, "phoneDetailDescribe");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailDescribeLessThanOrEqualTo(String value) {
            addCriterion("phone_detail_describe <=", value, "phoneDetailDescribe");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailDescribeLike(String value) {
            addCriterion("phone_detail_describe like", value, "phoneDetailDescribe");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailDescribeNotLike(String value) {
            addCriterion("phone_detail_describe not like", value, "phoneDetailDescribe");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailDescribeIn(List<String> values) {
            addCriterion("phone_detail_describe in", values, "phoneDetailDescribe");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailDescribeNotIn(List<String> values) {
            addCriterion("phone_detail_describe not in", values, "phoneDetailDescribe");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailDescribeBetween(String value1, String value2) {
            addCriterion("phone_detail_describe between", value1, value2, "phoneDetailDescribe");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailDescribeNotBetween(String value1, String value2) {
            addCriterion("phone_detail_describe not between", value1, value2, "phoneDetailDescribe");
            return (Criteria) this;
        }

        public Criteria andDetailTypeIdIsNull() {
            addCriterion("detail_type_id is null");
            return (Criteria) this;
        }

        public Criteria andDetailTypeIdIsNotNull() {
            addCriterion("detail_type_id is not null");
            return (Criteria) this;
        }

        public Criteria andDetailTypeIdEqualTo(Integer value) {
            addCriterion("detail_type_id =", value, "detailTypeId");
            return (Criteria) this;
        }

        public Criteria andDetailTypeIdNotEqualTo(Integer value) {
            addCriterion("detail_type_id <>", value, "detailTypeId");
            return (Criteria) this;
        }

        public Criteria andDetailTypeIdGreaterThan(Integer value) {
            addCriterion("detail_type_id >", value, "detailTypeId");
            return (Criteria) this;
        }

        public Criteria andDetailTypeIdGreaterThanOrEqualTo(Integer value) {
            addCriterion("detail_type_id >=", value, "detailTypeId");
            return (Criteria) this;
        }

        public Criteria andDetailTypeIdLessThan(Integer value) {
            addCriterion("detail_type_id <", value, "detailTypeId");
            return (Criteria) this;
        }

        public Criteria andDetailTypeIdLessThanOrEqualTo(Integer value) {
            addCriterion("detail_type_id <=", value, "detailTypeId");
            return (Criteria) this;
        }

        public Criteria andDetailTypeIdIn(List<Integer> values) {
            addCriterion("detail_type_id in", values, "detailTypeId");
            return (Criteria) this;
        }

        public Criteria andDetailTypeIdNotIn(List<Integer> values) {
            addCriterion("detail_type_id not in", values, "detailTypeId");
            return (Criteria) this;
        }

        public Criteria andDetailTypeIdBetween(Integer value1, Integer value2) {
            addCriterion("detail_type_id between", value1, value2, "detailTypeId");
            return (Criteria) this;
        }

        public Criteria andDetailTypeIdNotBetween(Integer value1, Integer value2) {
            addCriterion("detail_type_id not between", value1, value2, "detailTypeId");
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