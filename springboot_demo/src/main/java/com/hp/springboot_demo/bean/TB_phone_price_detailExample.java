package com.hp.springboot_demo.bean;

import java.util.ArrayList;
import java.util.List;

public class TB_phone_price_detailExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public TB_phone_price_detailExample() {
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

        public Criteria andPhonePriceDetailIdIsNull() {
            addCriterion("phone_price_detail_id is null");
            return (Criteria) this;
        }

        public Criteria andPhonePriceDetailIdIsNotNull() {
            addCriterion("phone_price_detail_id is not null");
            return (Criteria) this;
        }

        public Criteria andPhonePriceDetailIdEqualTo(Integer value) {
            addCriterion("phone_price_detail_id =", value, "phonePriceDetailId");
            return (Criteria) this;
        }

        public Criteria andPhonePriceDetailIdNotEqualTo(Integer value) {
            addCriterion("phone_price_detail_id <>", value, "phonePriceDetailId");
            return (Criteria) this;
        }

        public Criteria andPhonePriceDetailIdGreaterThan(Integer value) {
            addCriterion("phone_price_detail_id >", value, "phonePriceDetailId");
            return (Criteria) this;
        }

        public Criteria andPhonePriceDetailIdGreaterThanOrEqualTo(Integer value) {
            addCriterion("phone_price_detail_id >=", value, "phonePriceDetailId");
            return (Criteria) this;
        }

        public Criteria andPhonePriceDetailIdLessThan(Integer value) {
            addCriterion("phone_price_detail_id <", value, "phonePriceDetailId");
            return (Criteria) this;
        }

        public Criteria andPhonePriceDetailIdLessThanOrEqualTo(Integer value) {
            addCriterion("phone_price_detail_id <=", value, "phonePriceDetailId");
            return (Criteria) this;
        }

        public Criteria andPhonePriceDetailIdIn(List<Integer> values) {
            addCriterion("phone_price_detail_id in", values, "phonePriceDetailId");
            return (Criteria) this;
        }

        public Criteria andPhonePriceDetailIdNotIn(List<Integer> values) {
            addCriterion("phone_price_detail_id not in", values, "phonePriceDetailId");
            return (Criteria) this;
        }

        public Criteria andPhonePriceDetailIdBetween(Integer value1, Integer value2) {
            addCriterion("phone_price_detail_id between", value1, value2, "phonePriceDetailId");
            return (Criteria) this;
        }

        public Criteria andPhonePriceDetailIdNotBetween(Integer value1, Integer value2) {
            addCriterion("phone_price_detail_id not between", value1, value2, "phonePriceDetailId");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailPriceIsNull() {
            addCriterion("phone_detail_price is null");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailPriceIsNotNull() {
            addCriterion("phone_detail_price is not null");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailPriceEqualTo(Double value) {
            addCriterion("phone_detail_price =", value, "phoneDetailPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailPriceNotEqualTo(Double value) {
            addCriterion("phone_detail_price <>", value, "phoneDetailPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailPriceGreaterThan(Double value) {
            addCriterion("phone_detail_price >", value, "phoneDetailPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailPriceGreaterThanOrEqualTo(Double value) {
            addCriterion("phone_detail_price >=", value, "phoneDetailPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailPriceLessThan(Double value) {
            addCriterion("phone_detail_price <", value, "phoneDetailPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailPriceLessThanOrEqualTo(Double value) {
            addCriterion("phone_detail_price <=", value, "phoneDetailPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailPriceIn(List<Double> values) {
            addCriterion("phone_detail_price in", values, "phoneDetailPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailPriceNotIn(List<Double> values) {
            addCriterion("phone_detail_price not in", values, "phoneDetailPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailPriceBetween(Double value1, Double value2) {
            addCriterion("phone_detail_price between", value1, value2, "phoneDetailPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneDetailPriceNotBetween(Double value1, Double value2) {
            addCriterion("phone_detail_price not between", value1, value2, "phoneDetailPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneIdIsNull() {
            addCriterion("phone_id is null");
            return (Criteria) this;
        }

        public Criteria andPhoneIdIsNotNull() {
            addCriterion("phone_id is not null");
            return (Criteria) this;
        }

        public Criteria andPhoneIdEqualTo(Integer value) {
            addCriterion("phone_id =", value, "phoneId");
            return (Criteria) this;
        }

        public Criteria andPhoneIdNotEqualTo(Integer value) {
            addCriterion("phone_id <>", value, "phoneId");
            return (Criteria) this;
        }

        public Criteria andPhoneIdGreaterThan(Integer value) {
            addCriterion("phone_id >", value, "phoneId");
            return (Criteria) this;
        }

        public Criteria andPhoneIdGreaterThanOrEqualTo(Integer value) {
            addCriterion("phone_id >=", value, "phoneId");
            return (Criteria) this;
        }

        public Criteria andPhoneIdLessThan(Integer value) {
            addCriterion("phone_id <", value, "phoneId");
            return (Criteria) this;
        }

        public Criteria andPhoneIdLessThanOrEqualTo(Integer value) {
            addCriterion("phone_id <=", value, "phoneId");
            return (Criteria) this;
        }

        public Criteria andPhoneIdIn(List<Integer> values) {
            addCriterion("phone_id in", values, "phoneId");
            return (Criteria) this;
        }

        public Criteria andPhoneIdNotIn(List<Integer> values) {
            addCriterion("phone_id not in", values, "phoneId");
            return (Criteria) this;
        }

        public Criteria andPhoneIdBetween(Integer value1, Integer value2) {
            addCriterion("phone_id between", value1, value2, "phoneId");
            return (Criteria) this;
        }

        public Criteria andPhoneIdNotBetween(Integer value1, Integer value2) {
            addCriterion("phone_id not between", value1, value2, "phoneId");
            return (Criteria) this;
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