package com.authservice.payload;
//will structure this class with the content that u want to send every time u call an Api.
//to make the response easier and send to angular/android team 
public class APIResponse<T> {
	
	private String message;
	private int status;//used for to get response in status code thatsy int
	private T data;//generics// here this T can be replaced with String, ClassName,int,boolean
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public T getData() {
		return data;
	}
	public void setData(T data) {
		this.data = data;
	}

}
