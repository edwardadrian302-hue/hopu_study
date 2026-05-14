package com.hp.springboot_demo.bean;

import java.util.ArrayList;
import java.util.List;

public class TB_phoneExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public TB_phoneExample() {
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

        public Criteria andPhoneNameIsNull() {
            addCriterion("phone_name is null");
            return (Criteria) this;
        }

        public Criteria andPhoneNameIsNotNull() {
            addCriterion("phone_name is not null");
            return (Criteria) this;
        }

        public Criteria andPhoneNameEqualTo(String value) {
            addCriterion("phone_name =", value, "phoneName");
            return (Criteria) this;
        }

        public Criteria andPhoneNameNotEqualTo(String value) {
            addCriterion("phone_name <>", value, "phoneName");
            return (Criteria) this;
        }

        public Criteria andPhoneNameGreaterThan(String value) {
            addCriterion("phone_name >", value, "phoneName");
            return (Criteria) this;
        }

        public Criteria andPhoneNameGreaterThanOrEqualTo(String value) {
            addCriterion("phone_name >=", value, "phoneName");
            return (Criteria) this;
        }

        public Criteria andPhoneNameLessThan(String value) {
            addCriterion("phone_name <", value, "phoneName");
            return (Criteria) this;
        }

        public Criteria andPhoneNameLessThanOrEqualTo(String value) {
            addCriterion("phone_name <=", value, "phoneName");
            return (Criteria) this;
        }

        public Criteria andPhoneNameLike(String value) {
            addCriterion("phone_name like", value, "phoneName");
            return (Criteria) this;
        }

        public Criteria andPhoneNameNotLike(String value) {
            addCriterion("phone_name not like", value, "phoneName");
            return (Criteria) this;
        }

        public Criteria andPhoneNameIn(List<String> values) {
            addCriterion("phone_name in", values, "phoneName");
            return (Criteria) this;
        }

        public Criteria andPhoneNameNotIn(List<String> values) {
            addCriterion("phone_name not in", values, "phoneName");
            return (Criteria) this;
        }

        public Criteria andPhoneNameBetween(String value1, String value2) {
            addCriterion("phone_name between", value1, value2, "phoneName");
            return (Criteria) this;
        }

        public Criteria andPhoneNameNotBetween(String value1, String value2) {
            addCriterion("phone_name not between", value1, value2, "phoneName");
            return (Criteria) this;
        }

        public Criteria andPhoneOldPriceIsNull() {
            addCriterion("phone_old_price is null");
            return (Criteria) this;
        }

        public Criteria andPhoneOldPriceIsNotNull() {
            addCriterion("phone_old_price is not null");
            return (Criteria) this;
        }

        public Criteria andPhoneOldPriceEqualTo(Double value) {
            addCriterion("phone_old_price =", value, "phoneOldPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneOldPriceNotEqualTo(Double value) {
            addCriterion("phone_old_price <>", value, "phoneOldPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneOldPriceGreaterThan(Double value) {
            addCriterion("phone_old_price >", value, "phoneOldPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneOldPriceGreaterThanOrEqualTo(Double value) {
            addCriterion("phone_old_price >=", value, "phoneOldPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneOldPriceLessThan(Double value) {
            addCriterion("phone_old_price <", value, "phoneOldPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneOldPriceLessThanOrEqualTo(Double value) {
            addCriterion("phone_old_price <=", value, "phoneOldPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneOldPriceIn(List<Double> values) {
            addCriterion("phone_old_price in", values, "phoneOldPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneOldPriceNotIn(List<Double> values) {
            addCriterion("phone_old_price not in", values, "phoneOldPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneOldPriceBetween(Double value1, Double value2) {
            addCriterion("phone_old_price between", value1, value2, "phoneOldPrice");
            return (Criteria) this;
        }

        public Criteria andPhoneOldPriceNotBetween(Double value1, Double value2) {
            addCriterion("phone_old_price not between", value1, value2, "phoneOldPrice");
            return (Criteria) this;
        }

        public Criteria andPhonePicIsNull() {
            addCriterion("phone_pic is null");
            return (Criteria) this;
        }

        public Criteria andPhonePicIsNotNull() {
            addCriterion("phone_pic is not null");
            return (Criteria) this;
        }

        public Criteria andPhonePicEqualTo(String value) {
            addCriterion("phone_pic =", value, "phonePic");
            return (Criteria) this;
        }

        public Criteria andPhonePicNotEqualTo(String value) {
            addCriterion("phone_pic <>", value, "phonePic");
            return (Criteria) this;
        }

        public Criteria andPhonePicGreaterThan(String value) {
            addCriterion("phone_pic >", value, "phonePic");
            return (Criteria) this;
        }

        public Criteria andPhonePicGreaterThanOrEqualTo(String value) {
            addCriterion("phone_pic >=", value, "phonePic");
            return (Criteria) this;
        }

        public Criteria andPhonePicLessThan(String value) {
            addCriterion("phone_pic <", value, "phonePic");
            return (Criteria) this;
        }

        public Criteria andPhonePicLessThanOrEqualTo(String value) {
            addCriterion("phone_pic <=", value, "phonePic");
            return (Criteria) this;
        }

        public Criteria andPhonePicLike(String value) {
            addCriterion("phone_pic like", value, "phonePic");
            return (Criteria) this;
        }

        public Criteria andPhonePicNotLike(String value) {
            addCriterion("phone_pic not like", value, "phonePic");
            return (Criteria) this;
        }

        public Criteria andPhonePicIn(List<String> values) {
            addCriterion("phone_pic in", values, "phonePic");
            return (Criteria) this;
        }

        public Criteria andPhonePicNotIn(List<String> values) {
            addCriterion("phone_pic not in", values, "phonePic");
            return (Criteria) this;
        }

        public Criteria andPhonePicBetween(String value1, String value2) {
            addCriterion("phone_pic between", value1, value2, "phonePic");
            return (Criteria) this;
        }

        public Criteria andPhonePicNotBetween(String value1, String value2) {
            addCriterion("phone_pic not between", value1, value2, "phonePic");
            return (Criteria) this;
        }

        public Criteria andBrandIdIsNull() {
            addCriterion("brand_id is null");
            return (Criteria) this;
        }

        public Criteria andBrandIdIsNotNull() {
            addCriterion("brand_id is not null");
            return (Criteria) this;
        }

        public Criteria andBrandIdEqualTo(Integer value) {
            addCriterion("brand_id =", value, "brandId");
            return (Criteria) this;
        }

        public Criteria andBrandIdNotEqualTo(Integer value) {
            addCriterion("brand_id <>", value, "brandId");
            return (Criteria) this;
        }

        public Criteria andBrandIdGreaterThan(Integer value) {
            addCriterion("brand_id >", value, "brandId");
            return (Criteria) this;
        }

        public Criteria andBrandIdGreaterThanOrEqualTo(Integer value) {
            addCriterion("brand_id >=", value, "brandId");
            return (Criteria) this;
        }

        public Criteria andBrandIdLessThan(Integer value) {
            addCriterion("brand_id <", value, "brandId");
            return (Criteria) this;
        }

        public Criteria andBrandIdLessThanOrEqualTo(Integer value) {
            addCriterion("brand_id <=", value, "brandId");
            return (Criteria) this;
        }

        public Criteria andBrandIdIn(List<Integer> values) {
            addCriterion("brand_id in", values, "brandId");
            return (Criteria) this;
        }

        public Criteria andBrandIdNotIn(List<Integer> values) {
            addCriterion("brand_id not in", values, "brandId");
            return (Criteria) this;
        }

        public Criteria andBrandIdBetween(Integer value1, Integer value2) {
            addCriterion("brand_id between", value1, value2, "brandId");
            return (Criteria) this;
        }

        public Criteria andBrandIdNotBetween(Integer value1, Integer value2) {
            addCriterion("brand_id not between", value1, value2, "brandId");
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