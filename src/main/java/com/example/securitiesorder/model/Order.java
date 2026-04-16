package com.example.securitiesorder.model;

import java.time.LocalDateTime;

import com.example.securitiesorder.enums.OperationType;

/**
 * Сущность «Поручение» (Order) — центральная модель подсистемы.
 *
 * Хранит информацию о поручении на сделку с ценной бумагой:
 * тикер, количество, тип операции, дату получения, срок действия
 * и ссылки на справочники (валюта, вид сделки, тип сделки).
 *
 * В будущих лабораторных работах будет аннотирована @Entity для
 * маппинга на таблицу БД.
 */
public class Order {

	/** Суррогатный первичный ключ */
	private Long id;

	/** Внешний ключ на справочник OrderVariety (вид сделки) */
	private Long orderVarietyId;

	/** Внешний ключ на справочник OrderType (тип сделки: брокерская/дилерская) */
	private Long orderTypeId;

	/** Внешний ключ на справочник Currency (валюта расчётов) */
	private Long currencyId;

	/** Тикер ценной бумаги (например, "GAZP", "SBER") */
	private String ticker;

	/** Количество ценных бумаг */
	private Integer count;

	/** Тип операции: ПОКУПКА или ПРОДАЖА */
	private OperationType type;

	/** Последовательный номер поручения */
	private String number;

	/** Дата и время получения поручения */
	private LocalDateTime data;

	/** Срок действия поручения (в минутах или как Duration) */
	private Integer duration;

	// ───────────── Конструкторы ─────────────

	public Order() {
	}

	public Order(Long id, Long orderVarietyId, Long orderTypeId, Long currencyId,
				 String ticker, Integer count, OperationType type, String number,
				 LocalDateTime data, Integer duration) {
		this.id = id;
		this.orderVarietyId = orderVarietyId;
		this.orderTypeId = orderTypeId;
		this.currencyId = currencyId;
		this.ticker = ticker;
		this.count = count;
		this.type = type;
		this.number = number;
		this.data = data;
		this.duration = duration;
	}

	// ───────────── Геттеры и сеттеры ─────────────

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getOrderVarietyId() {
		return orderVarietyId;
	}

	public void setOrderVarietyId(Long orderVarietyId) {
		this.orderVarietyId = orderVarietyId;
	}

	public Long getOrderTypeId() {
		return orderTypeId;
	}

	public void setOrderTypeId(Long orderTypeId) {
		this.orderTypeId = orderTypeId;
	}

	public Long getCurrencyId() {
		return currencyId;
	}

	public void setCurrencyId(Long currencyId) {
		this.currencyId = currencyId;
	}

	public String getTicker() {
		return ticker;
	}

	public void setTicker(String ticker) {
		this.ticker = ticker;
	}

	public Integer getCount() {
		return count;
	}

	public void setCount(Integer count) {
		this.count = count;
	}

	public OperationType getType() {
		return type;
	}

	public void setType(OperationType type) {
		this.type = type;
	}

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public LocalDateTime getData() {
		return data;
	}

	public void setData(LocalDateTime data) {
		this.data = data;
	}

	public Integer getDuration() {
		return duration;
	}

	public void setDuration(Integer duration) {
		this.duration = duration;
	}

	// ───────────── toString ─────────────

	@Override
	public String toString() {
		return "Order{" +
				"id=" + id +
				", ticker='" + ticker + '\'' +
				", type=" + type +
				", number='" + number + '\'' +
				", data=" + data +
				'}';
	}
}
