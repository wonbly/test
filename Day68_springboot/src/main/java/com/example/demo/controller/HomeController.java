package com.example.demo.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.PageRequest;

// 리액트랑 스프링부트랑 연결해서 데이터를 주고 받고 싶을
// 경우에는 문자 또는 JSON으로 통신하는 RestController
// 를 사용하면 된다.!

// CORS는 자바나 스프링의 문제가 아니라
//  브라우저 보안 정책!
//  통신은 되는데 중간에서 브라우저가 막고 있다. 
// 서버랑 통신을 하려면 8080포트 번호를 사용해야되는데
// 다른 포트에서 5173에서 8080포트에 접근하려고 하니깐
// 어! 이거 혹시 바이러스인가? 다른 포트에서 요청을 하니깐
// 브라우저 이상한 요청이야 그래서 중간에서 막아버린다!


// @Controller는 HTML 파일명
// @RestController url요청시 데이터를 주고 받을 떄
@RestController
// homeController입장에서는 http://localhost:5173
// 요청하는 내용은 접근할 수있도록 허용할께!
@CrossOrigin(origins = "http://localhost:5173")
public class HomeController {
	
	// GET방식으로 들어오는 URL 요청은 이 메서드가
	// 받아서 실행하겠다!
	// @RequestMapping(value="/",method=RequestMethod.GET)
	// 너무 길어서 간단하게 GetMapping()
	
	@GetMapping("/")
	public String home() {
		return "메인 페이지";
	}
	
	@GetMapping("/hello")
	public String hello() {
		return "Hello Spring Boot!";
	}
	
	//  /mypage?num=10 전달되는 변수가 있다.
	//  현재는 메서드가 실행할 때 무조건 num 전달해야된다.
	//  안 하면 에러가 발생한다. 
	//  num을 안 받아도 기본값을 세팅해주고 싶다. 
	// @RequestParam(defaultValue = "값")
	// 문자로 세팅해도 자동으로 스프링부트가 변경해준다!
	
	// 실무추천하는 조합
	// required= true(기본값) 값이 없으면 에러!
	// 버전에 따라서 에러 유발될 수있다. 
	//  @RequestParam(required = false, defaultValue = "값")
//                     값이 없어도 에러 안생김!
//  @RequestParam URL뒤에 ? 뒤에 전달되는 변수들을 자동으로
//	받아서 저장하는 어노테이션
	@GetMapping("/mypage")
	public String mypage(
			@RequestParam(defaultValue = "0")int num) {
		return "mypage의 값: " +num;
	}
	
	@GetMapping("/list")
	public String list(@RequestParam(defaultValue = "1") int page,
			           @RequestParam(defaultValue = "10")int count) {
		return "내가 받은 페이지: "+ page +
				"보여질 개수:" + count;
	}
	
	// 전달되는 변수가 2개 이상일 경우
	// 의미있는 데이터 묶음 할때
	// 유지보수를 고려해야될때
	//  DTO 역할 
	
	@GetMapping("/list2")
	public String list2(PageRequest board) {
		// 스프링부트는 자동으로 get을 호출하지 않는다.
		// 그래서 내가 직접 getXX변수명을 호출해야된다.
		// 자바에서는 클래스 객체를 만들면 기본적으로 값이 
		// 자동으로 초기화기능을 가지고 있다.
		// int 0 ,double 0.0 , boolean false
		// String , 내가만든 객체타입들은 null
			return "내가 받은 전달값: " + board.getPage();
	}	
}

/*
 *  1. springio들어가서 기본 세팅
 *     프로젝트명은 Day68_springboot2
 *     버전 : 3.5.9
 *     언어 : java
 *     다운로드받은 패키지: Maven
 *     라이브러리 : spring web
 *     
 *  2. 압축 풀고 file->import -> maven projects
 *     
 *  3. 컨트롤러 만들기 
 *     패키지명: controller
 *     
 *     @RestController 이용해서 문자로 데이터 받기!
 *     클래스 : FrontController
 *       /        -> 환영합니다. 스프링부트에 오신걸!
 *       /front   -> 리액트 곧 사용합니다!
 */





