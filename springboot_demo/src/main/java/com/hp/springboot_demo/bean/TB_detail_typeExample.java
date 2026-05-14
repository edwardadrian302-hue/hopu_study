package com.hp.springboot_demo.bean;

import java.util.ArrayList;
import java.util.List;

public class TB_detail_typeExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public TB_detail_typeExample() {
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

        public Criteria andDetailTypeNameIsNull() {
            addCriterion("detail_type_name is null");
            return (Criteria) this;
        }

        public Criteria andDetailTypeNameIsNotNull() {
            addCriterion("detail_type_name is not null");
            return (Criteria) this;
        }

        public Criteria andDetailTypeNameEqualTo(String value) {
            addCriterion("detail_type_name =", value, "detailTypeName");
            return (Criteria) this;
        }

        public Criteria andDetailTypeNameNotEqualTo(String value) {
            addCriterion("detail_type_name <>", value, "detailTypeName");
            return (Criteria) this;
        }

        public Criteria andDetailTypeNameGreaterThan(String value) {
            addCriterion("detail_type_name >", value, "detailTypeName");
            return (Criteria) this;
        }

        public Criteria andDetailTypeNameGreaterThanOrEqualTo(String value) {
            addCriterion("detail_type_name >=", value, "detailTypeName");
            return (Criteria) this;
        }

        public Criteria andDetailTypeNameLessThan(String value) {
            addCriterion("detail_type_name <", value, "detailTypeName");
            return (Criteria) this;
        }

        public Criteria andDetailTypeNameLessThanOrEqualTo(String value) {
            addCriterion("detail_type_name <=", value, "detailTypeName");
            return (Criteria) this;
        }

        public Criteria andDetailTypeNameLike(String value) {
            addCriterion("detail_type_name like", value, "detailTypeName");
            return (Criteria) this;
        }

        public Criteria andDetailTypeNameNotLike(String value) {
            addCriterion("detail_type_name not like", value, "detailTypeName");
            return (Criteria) this;
        }

        public Criteria andDetailTypeNameIn(List<String> values) {
            addCriterion("detail_type_name in", values, "detailTypeName");
            return (Criteria) this;
        }

        public Criteria andDetailTypeNameNotIn(List<String> values) {
            addCriterion("detail_type_name not in", values, "detailTypeName");
            return (Criteria) this;
        }

        public Criteria andDetailTypeNameBetween(String value1, String value2) {
            addCriterion("detail_type_name between", value1, value2, "detailTypeName");
            return (Criteria) this;
        }

        public Criteria andDetailTypeNameNotBetween(String value1, String value2) {
            addCriterion("detail_type_name not between", value1, value2, "detailTypeName");
            return (Criteria) this;
        }

        public Criteria andDetailTypePageNumIsNull() {
            addCriterion("detail_type_page_num is null");
            return (Criteria) this;
        }

        public Criteria andDetailTypePageNumIsNotNull() {
            addCriterion("detail_type_page_num is not null");
            return (Criteria) this;
        }

        public Criteria andDetailTypePageNumEqualTo(Integer value) {
            addCriterion("detail_type_page_num =", value, "detailTypePageNum");
            return (Criteria) this;
        }

        public Criteria andDetailTypePageNumNotEqualTo(Integer value) {
            addCriterion("detail_type_page_num <>", value, "detailTypePageNum");
            return (Criteria) this;
        }

        public Criteria andDetailTypePageNumGreaterThan(Integer value) {
            addCriterion("detail_type_page_num >", value, "detailTypePageNum");
            return (Criteria) this;
        }

        public Criteria andDetailTypePageNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("detail_type_page_num >=", value, "detailTypePageNum");
            return (Criteria) this;
        }

        public Criteria andDetailTypePageNumLessThan(Integer value) {
            addCriterion("detail_type_page_num <", value, "detailTypePageNum");
            return (Criteria) this;
        }

        public Criteria andDetailTypePageNumLessThanOrEqualTo(Integer value) {
            addCriterion("detail_type_page_num <=", value, "detailTypePageNum");
            return (Criteria) this;
        }

        public Criteria andDetailTypePageNumIn(List<Integer> values) {
            addCriterion("detail_type_page_num in", values, "detailTypePageNum");
            return (Criteria) this;
        }

        public Criteria andDetailTypePageNumNotIn(List<Integer> values) {
            addCriterion("detail_type_page_num not in", values, "detailTypePageNum");
            return (Criteria) this;
        }

        public Criteria andDetailTypePageNumBetween(Integer value1, Integer value2) {
            addCriterion("detail_type_page_num between", value1, value2, "detailTypePageNum");
            return (Criteria) this;
        }

        public Criteria andDetailTypePageNumNotBetween(Integer value1, Integer value2) {
            addCriterion("detail_type_page_num not between", value1, value2, "detailTypePageNum");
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