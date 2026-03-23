package com.example.demo.dto;

// 게시글을 보여줄 때 몇 페이지를 보여주고 
// 몇개씩 보여줄지 요청할 때 사용하는 DTO클래스!
public class PageRequest {

	private int page;
	private int count;
	public int getPage() {
		return page;
	}
	public void setPage(int page) {
		this.page = page;
	}
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
	}
	
	// 클래스 멤버들을 문자로 변경하는 특별한 메서드!
	@Override
	public String toString() {
		return "PageRequest [page=" + page + ", count=" + count + "]";
	}
	
	// 스프링때 객체를 자동으로 저장!
	
	
}
