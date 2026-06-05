package dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import dto.StudentDto;

// DAO 수정에 수정을 더해서

// Data Access Object
public class StudentDaoImpl implements StudentDao{
	Scanner sc = new Scanner(System.in); // 데이터를 입력받든 수정을 하든 뭘 해야 하기 때문에 스캐너
// list 선언
	private List<StudentDto> list = new ArrayList<StudentDto>();
	
	public StudentDaoImpl() {
		list.add(new StudentDto("홍길동", 24, 172.1, 100, 80, 70));
		list.add(new StudentDto("성춘향", 15, 154.3, 100, 90, 95));
		list.add(new StudentDto("일지매", 22, 180.2, 85, 95, 90));
		list.add(new StudentDto("홍길동", 26, 173.1, 90, 85, 60));
	}
	
	@Override
	public void insert() { // 학생 정보를 입력하는 메소드
		System.out.println("학생 정보 추가 >> ");
			System.out.print("이름: ");
			String name = sc.next();
			System.out.print("나이: ");
			int age = sc.nextInt();
			System.out.print("키: ");
			double height = sc.nextDouble();
			// 성적 입력
			System.out.print("국어: ");
			int kor = sc.nextInt();
			System.out.print("영어: ");
			int eng = sc.nextInt();
			System.out.print("수학: ");
			int math = sc.nextInt();
			
			list.add(new StudentDto(name, age, height, kor, eng, math));
	}
	
	// 내부 사용 함수기 때문에 interface override 아님
	private List<StudentDto> search() { // 일치하는 객체를 다~ 담아서.StudentDto list로 내보낸다.
		List<StudentDto> findList = new ArrayList<StudentDto>();
		String str = sc.next();
		for(int i = 0;i<list.size();i++) {
			if(str.equals(list.get(i).getName())) {
				findList.add(list.get(i));
			}
		}
		return findList;
	}
	
	@Override
	public void delete() { // 자료가 있으면 이름 -> "", 숫자 데이터 -> 0 으로 셋팅
		System.out.println("학생 정보 삭제 >> ");
		System.out.print("삭제할 학생의 이름을 입력하세요: ");
		List<StudentDto> list = search();
		if(list.size()==0) {
			System.out.println("일치하는 학생 정보가 없습니다.");
		}
		else if(list.size()==1) {
			System.out.println(list.remove(0)+"을 삭제하였습니다.");
		}
		else {
			System.out.println("중복된 학생 정보가 존재합니다");
			// 대충 다른 정보로 선택 매커니즘
		}
//		int index = search(); // 일치하는 게 있나 없나
//		if (index!=-1) { // 있다
//			list.remove(index);
//			System.out.println(">>삭제 완료<<");
//		}
	}
	
	@Override
	public void select() { // 이름 검색해서 출력 / 못 찾으면 없다고 출력
		System.out.println("학생 정보 검색 >> ");
		System.out.print("검색할 학생의 이름을 입력하세요: ");
		
		if(search().size()==0) {
			System.out.println("일치하는 학생 정보가 없습니다.");
		}
		for(StudentDto dto : search()) {
			System.out.println(dto);
		}
		
	}
	
	@Override
	public void update() { // 이름으로 찾고 -> 수정: 국영수 점수 중 하나 수정
		System.out.println("학생 정보 수정 >> ");
		System.out.print("수정할 학생의 이름을 입력하세요: ");
		List<StudentDto> find = search();
		if(find.size()==0) {
			System.out.println("일치하는 학생 정보가 없습니다.");
			return;
		}
		else if(find.size()>1) {
			System.out.println("중복되는 학생 정보가 존재합니다.");
			for(int i=0;i<find.size();i++) {
				System.out.println(i+1+"번째 학생: "+find.get(i));
			}
			System.out.println("어떤 학생의 정보를 수정하시겠습니까?");
			int stu = sc.nextInt();
			StudentDto target = find.get(stu-1);
		}
		else {
			StudentDto target = find.get(0);
			System.out.println("확인되었습니다.");
		}
	//	System.out.println(target.toString()); // 있으면 열로 와서 학생 정보 출력
		System.out.println("수정할 정보를 선택해주세요");
		System.out.println("1. 국어 | 2. 영어 | 3. 수학");
		String arr[] = {"국어", "영어", "수학"};
		int type = sc.nextInt(); // 답 입력받아서
		if(type>=1&&type<=3) { // 범위 안이면
			System.out.println(arr[(type-1)]+" 점수 수정을 진행합니다."); // 인덱스 번호로 과목 출력하고
			System.out.print("점수를 새로 입력해주세요: ");
			int score; // 점수 입력 받기
			score = sc.nextInt();
//			switch(type) {
//			case 1: // 1이면 국어 -> setter로 점수 바꾸기
//				list.get(index).setKor(score);
//				break;
//			case 2: // 2면 영어
//				list.get(index).setEng(score);
//				break; 
//			case 3: // 3이면 수학
//				list.get(index).setMath(score);
//				break;
//			}
//			System.out.println(">>수정 결과<<");
//			// 수정한 거 출력
//			System.out.println(list.get(index).toString());
		}
	}
	
// 전체 출력	
	@Override
	public void allprint() { // 전체 출력
		if (list.size() == 0) {
	        System.out.println("등록된 학생 정보가 없습니다.");
	        return; 
	    }
		for(StudentDto dto:list) { // 배열 돌아가면서 출력
			System.out.println(dto.toString());
		}
	}
	
// 과목 1등 출력 or 총점/평균 1등 
	@Override
	public void top() { // 과목 1등
		if (list.size() == 0) {
	        System.out.println("등록된 학생 정보가 없어 순위를 매길 수 없습니다.");
	        return; 
	    }
		String arr[] = {"국어", "영어", "수학"};
		System.out.println("과목에 대한 top학생");
		System.out.println("원하는 부문을 선택해주세요");
		System.out.println("1. 국어 | 2. 영어 | 3. 수학");
		int subject_number = sc.nextInt();
		
		// 터지지 마
		if(subject_number>3||subject_number<1) {
			System.out.println("1, 2, 3 중에서 입력해주세요");
			return;
		}
		int max = list.get(0).getSubSco(subject_number); // 최댓값 저장할 변수
		for (int i = 0; i < list.size(); i++) {
			int score = list.get(i).getSubSco(subject_number);
			if (score > max) {
				max = score;
			}
		}
		for (int i = 0; i < list.size(); i++) {
			if ( max == list.get(i).getSubSco(subject_number)) {
			System.out.print(arr[subject_number-1]+" 최고 점수는 "+max+"이고 ");
			System.out.println("학생 이름은 "+list.get(i).getName()+"입니다.");
			}
		}
		
//		int top_index =0;
//		for (int i = 0; i < list.size(); i++) {
//			StudentDto dto = list.get(i);
//			
//			if(dto.getKor()>max) {
//				max = dto.getKor();
//				top_index = i; // 여러 명은 못 한다!!
//			}
//		}
//		for (int i = 0; i < list.size(); i++) {
//			if(list.get(i).getKor()==max) {
//				System.out.println("최고 점수는 "+max+"점이고 학생의 이름은 "
//											+list.get(i).getName());
//			}
//		}
	}
	
	@Override
	public void sum_avg() { // 총점, 평균 출력
		if (list.size() == 0) {
	        System.out.println("등록된 학생 정보가 없습니다.");
	        return; 
	    }
		System.out.println("학생 점수의 총점과 평균입니다");
		for (StudentDto i :list) { // 돌아가면서~
			// 합: 국영수 더하기
			// 평균은 합을 3으로 나눈다
			int sum = i.getKor()+i.getEng()+i.getMath();
			double avg = Math.round(((double)sum/3.0)*10)/10;
			// 출력 -> 돌아갈 때마다 출력하니까 3명 다 함
			System.out.println(i.getName()+">> 총점: "+sum+" 평균: "+avg);
		}
	}
	
		
	
	
	
}
