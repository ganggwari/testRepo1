package main;

import java.util.Scanner;

import dao.StudentDao;
import dao.StudentDaoImpl;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// 학생정보 관리 클래스
		StudentDao dao = new StudentDaoImpl(); // DAO를 불러온다
		
		// menu
		out: while(true) { // 내내 돌리기
			System.out.println("=================학생 정보 관리 프로그램=================");
			System.out.println("1. 학생 정보 추가");
			System.out.println("2. 학생 정보 삭제");
			System.out.println("3. 학생 정보 검색");
			System.out.println("4. 학생 정보 수정");
			System.out.println("5. 학생 정보 출력");
			System.out.println("6. 학생 총합/평균");
			System.out.println("7. 학생 과목 1위 출력");
			System.out.println("8. 시스템 종료");
			System.out.println("====================================================");
			System.out.print("사용할 메뉴 >> ");
			int work = sc.nextInt(); // 메뉴 입력을 받는다.
			
			switch(work) {
			case 1: // 1을 입력받으면 이런 걸 실행
				dao.insert();
				break;
			case 2:
				dao.delete();
				break;
			case 3:
				dao.select();
				break;
			case 4:
				dao.update();
				break;
			case 5:
				dao.allprint();
				break;
			case 6:
				dao.sum_avg();
				break;
			case 7:
				dao.top();
				break;
			default: // 안 고르면 종료
				System.out.println("프로그램을 종료합니다...");
				break out;
			}
			
			
			
			
			
			
		}
		
		
		
		

	}
}
