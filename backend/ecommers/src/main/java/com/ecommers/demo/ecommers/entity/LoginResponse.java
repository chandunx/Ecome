package com.ecommers.demo.ecommers.entity;

public class LoginResponse {
	
	private String status;
    private String message;
    
    private String userId;
    private Long id;
   public  LoginResponse() {};
	public LoginResponse(String status, String message, String userId,Long id) {
		super();
		this.status = status;
		this.message = message;
		this.userId = userId;
		this.id=id;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	
	

	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}
	@Override
	public String toString() {
		return "LoginResponse [status=" + status + ", message=" + message + ", userId=" + userId + ", id=" + id + "]";
	}



 

}
