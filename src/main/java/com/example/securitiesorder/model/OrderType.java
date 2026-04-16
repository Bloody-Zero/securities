package com.example.securitiesorder.model;

import com.example.securitiesorder.enums.DealType;

/**
 * Сущность «Тип сделки» (OrderType) — справочник.
 *
 * Определяет, является ли сделка брокерской или дилерской.
 * В будущих лабораторных работах будет аннотирована @Entity
 * и связана с Order через внешний ключ orderTypeId.
 */
public class OrderType {

	/** Суррогатный первичный ключ */
	private Long id;

	/** Тип сделки: БРОКЕРСКАЯ или ДИЛЕРСКАЯ */
	private DealType type;

	// ───────────── Конструкторы ─────────────

	public OrderType() {
	}

	public OrderType(Long id, DealType type) {
		this.id = id;
		this.type = type;
	}

	// ───────────── Геттеры и сеттеры ─────────────

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public DealType getType() {
		return type;
	}

	public void setType(DealType type) {
		this.type = type;
	}

	// ───────────── toString ─────────────

	@Override
	public String toString() {
		return "OrderType{" +
				"id=" + id +
				", type=" + type +
				'}';
	}
}
