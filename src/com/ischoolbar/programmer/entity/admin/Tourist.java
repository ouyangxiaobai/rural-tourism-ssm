package com.ischoolbar.programmer.entity.admin;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Component;

/**
 * 游客实体类
 * @author llq
 *
 */
@Component
public class Tourist {
	
	public static final int TOURIST_STATUS_ON=0;
	public static final int TOURIST_STATUS_OFF=1;
	
	private Long id;
	
	private String name;//用户名称
	
	private String password;//密码
	
	private String phone;//手机号
	
	private String email;//邮箱
	
	private int age;//年龄
	
	private String gender;//性别
	
	private String introduce;//介绍
	
	private String realName;//真实姓名
	
	private String photo;//头像
	
	@DateTimeFormat(pattern="yyyy-MM-dd")
	private Date birthday;//生日
	
	
	private Date createTime;
	
	private Date updateTime;
	
	private int status;//状态
	
	private String birthdays;
	
	

	public String getBirthdays() {
		return birthdays;
	}

	public void setBirthdays(String birthdays) {
		this.birthdays = birthdays;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public Date getCreateTime() {
		return createTime;
	}

	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	public Date getUpdateTime() {
		return updateTime;
	}

	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getIntroduce() {
		return introduce;
	}

	public void setIntroduce(String introduce) {
		this.introduce = introduce;
	}

	public String getRealName() {
		return realName;
	}

	public void setRealName(String realName) {
		this.realName = realName;
	}

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	public Date getBirthday() {
		return birthday;
	}

	public void setBirthday(Date birthday) {
		this.birthday = birthday;
	}

	@Override
	public String toString() {
		return "Tourist [id=" + id + ", name=" + name + ", password=" + password + ", phone=" + phone + ", email="
				+ email + ", age=" + age + ", gender=" + gender + ", introduce=" + introduce + ", realName=" + realName
				+ ", photo=" + photo + ", birthday=" + birthday + "]";
	}
	
	
	
}
