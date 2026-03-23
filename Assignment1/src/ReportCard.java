/*
 * A student has 5 subject marks (all hardcoded, test with different sets): Maths, Science, English, History, Java Programming.
Calculate total and percentage.
Assign grade using if-else: A+ (>=90), A (>=80), B (>=70), C (>=60), D (>=50), F (<50).
Check if the student passed: all subjects must be >= 40 to pass.
Identify: highest scoring subject, lowest scoring subject.
Check for scholarship: percentage >= 85 AND passed all subjects → 'Eligible for Merit Scholarship'.
Print a full report card: subject-wise marks, total, percentage, grade, pass/fail, scholarship status.
Use a ternary operator for at least 2 of the above checks.

Hint: Use separate int variables for each subject. Track max/min using if comparisons.
Expected Output (sample):
Maths: 88  Science: 76  English: 92  History: 68  Java: 95
Total: 419  Percentage: 83.8%
Grade: A  Status: PASS
Scholarship: Not Eligible (below 85%)

 */
public class ReportCard {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int maths = 88;
		int science = 76;
		int english = 92;
		int history = 68;
		int java = 95;
		
		System.out.println("Maths: "+maths+" Science: "+science+" English: "+english+" History: "+history+" Java: "+java);
		int total = maths + science + english + history +java;
		double percentage = total/5.0;
		System.out.println("Total: "+total + " Percentage: "+percentage + "%");
		
		String grade= "";
		if(percentage>=90) {
		grade = "A+";
		}else if(percentage>=80) {
			grade = "A";
		}else if(percentage>=70) {
			grade = "B";
		}else if(percentage>=60) {
			grade = "C";
		}else if(percentage>=50) {
			grade = "D";
		}else if(percentage>=40) {
			grade = "F";
		}
		
		
		String result = "";
		if(maths>=40 && science>=40 && english>=40 && history>=40 && java>=40) {
			result = "PASS";
		}else {
			result = "FAIL";
		}
		
		System.out.println("Grade: "+grade + " Status: "+result);
		
		String scholarship = "";
		if(percentage>=85 && result.equals("PASS")) {
			scholarship = "Eligible for Merit Scholarship";
		}else {
			scholarship = "Not Eligible (below 85%)";
		}
		System.out.println("Scholarship: "+scholarship);

	}

}
