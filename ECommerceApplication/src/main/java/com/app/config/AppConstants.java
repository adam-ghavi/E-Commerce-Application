package com.app.config;

import java.util.Map;

public class AppConstants {

	public static final String PAGE_NUMBER = "0";
	public static final String PAGE_SIZE = "2";
	public static final String SORT_CATEGORIES_BY = "categoryId";
	public static final String SORT_PRODUCTS_BY = "productId";
	public static final String SORT_USERS_BY = "userId";
	public static final String SORT_ORDERS_BY = "totalAmount";
	public static final String SORT_DIR = "asc";
	public static final Long ADMIN_ID = 101L;
	public static final Long USER_ID = 102L;
	public static final long JWT_TOKEN_VALIDITY = 5 * 60 * 60;
	public static final String[] PUBLIC_URLS = { "/v3/api-docs/**", "/swagger-ui/**", "/api/register/**", "/api/login" };
	public static final String[] USER_URLS = { "/api/public/**" };
	public static final String[] ADMIN_URLS = { "/api/admin/**" };
	public static final String BANK_TRANSFER = "BANK_TRANSFER";
	public static final String[] ALLOWED_METHODS = { BANK_TRANSFER };
	public static final Map<String, String> BANK_ACCOUNTS = Map.of(
			"Bank Mandiri", "1234567890",
			"Bank BCA", "9876543210",
			"Bank BRI", "4567891230",
			"Bank BNI", "3216549870",
			"CIMB Niaga", "7891234560");
}
