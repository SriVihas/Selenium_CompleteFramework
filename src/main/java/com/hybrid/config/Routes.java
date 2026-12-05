package com.hybrid.config;

public class Routes {
    public static final String UI_BASE_URL="https://www.saucedemo.com/";
    public static final String API_BASE_URL="https://petstore.swagger.io/v2";

    public static final String FIND_BY_STATUS = API_BASE_URL + "/pet/findByStatus";
    public static final String CREATE_PET= API_BASE_URL+"/pet";
    public static final String GET_PET=API_BASE_URL+"/pet/{petId}";
    public static final String  UPDATE_PET=API_BASE_URL+"/pet";
    public static final String DELETE_PET=API_BASE_URL+"/pet/{petId}";
}
