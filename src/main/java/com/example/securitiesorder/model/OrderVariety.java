package com.example.securitiesorder.model;

import com.example.securitiesorder.enums.OrderDirection;

/**
 * Сущность «Вид сделки» (OrderVariety) — справочник.
 *
 * Определяет направление сделки: покупка или продажа.
 * В будущих лабораторных работах будет аннотирована @Entity
 * и связана с Order через внешний ключ orderVarietyId.
 */
public class OrderVariety {

	/** Суррогатный первичный ключ */
	private Long id;

	/** Вид сделки: ПОКУПКА или ПРОДАЖА */
	private OrderDirection variety;

	// ───────────── Конструкторы ─────────────

	public OrderVariety() {
	}

	public OrderVariety(Long id, OrderDirection variety) {
		this.id = id;
		this.variety = variety;
	}

	// ───────────── Геттеры и сеттеры ─────────────

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public OrderDirection getVariety() {
		return variety;
	}

	public void setVariety(OrderDirection variety) {
		this.variety = variety;
	}

	// ───────────── toString ─────────────

	@Override
	public String toString() {
		return "OrderVariety{" +
				"id=" + id +
				", variety=" + variety +
				'}';
	}
}
