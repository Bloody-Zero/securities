package com.example.securitiesorder.model;

/**
 * Сущность «Валюта» (Currency) — справочник валют.
 *
 * Содержит полное наименование и ISO-код валюты
 * (например, «Российский рубль» / "RUB").
 * В будущих лабораторных работах будет аннотирована @Entity
 * и связана с Order через внешний ключ currencyId.
 */
public class Currency {

	/** Суррогатный первичный ключ */
	private Long id;

	/** Полное наименование валюты (например, «Доллар США») */
	private String currencyFull;

	/** Краткий ISO-код валюты (например, "USD", "RUB") */
	private String currencyShort;

	// ───────────── Конструкторы ─────────────

	public Currency() {
	}

	public Currency(Long id, String currencyFull, String currencyShort) {
		this.id = id;
		this.currencyFull = currencyFull;
		this.currencyShort = currencyShort;
	}

	// ───────────── Геттеры и сеттеры ─────────────

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCurrencyFull() {
		return currencyFull;
	}

	public void setCurrencyFull(String currencyFull) {
		this.currencyFull = currencyFull;
	}

	public String getCurrencyShort() {
		return currencyShort;
	}

	public void setCurrencyShort(String currencyShort) {
		this.currencyShort = currencyShort;
	}

	// ───────────── toString ─────────────

	@Override
	public String toString() {
		return "Currency{" +
				"id=" + id +
				", currencyFull='" + currencyFull + '\'' +
				", currencyShort='" + currencyShort + '\'' +
				'}';
	}
}
