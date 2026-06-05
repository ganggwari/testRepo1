package dto;

// Data Transfer Object
public class StudentDto {
// 멤버 변수 설정
	private String name;
	private int age;
	private double height;
	private int kor;
	private int eng;
	private int math;
	
	
// constructor	
	// 기본
	public StudentDto() {
		
	}
	// 다 초기값 넣어주는 거 
	public StudentDto(String name, int age, double height, int kor, int eng, int math) {
		this.name = name;
		this.age = age;
		this.height = height;
		this.kor = kor;
		this.eng = eng;
		this.math = math;
	}
	
// setter, getter
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public double getHeight() {
		return height;
	}

	public void setHeight(double height) {
		this.height = height;
	}

	public int getKor() {
		return kor;
	}

	public void setKor(int kor) {
		this.kor = kor;
	}

	public int getEng() {
		return eng;
	}

	public void setEng(int eng) {
		this.eng = eng;
	}

	public int getMath() {
		return math;
	}

	public void setMath(int math) {
		this.math = math;
	}
	
	public int getSubSco(int subNum) {
		if (subNum == 1) return getKor();
		else if (subNum == 2) return getEng();
		else if (subNum == 3) return getMath();
		return 0;
	}
	
// toString
	@Override
	public String toString() {
		return "StudentDto [name=" + name + ", age=" + age + ", height=" + height + ", kor=" + kor + ", eng=" + eng
				+ ", math=" + math + "]";
	}
}
