
public class courses {
	String CourseName;
	String CourseFees;
	String CourseDuration;
	String CourseId;

	
	
	public courses() {
		super();
	}

	public courses(String courseName, String courseFees, String courseDuration, String courseId) {
		super();
		CourseName = courseName;
		CourseFees = courseFees;
		CourseDuration = courseDuration;
		CourseId = courseId;
	}

	public String getCourseName() {
		return CourseName;
	}

	public void setCourseName(String courseName) {
		CourseName = courseName;
	}

	public String getCourseFees() {
		return CourseFees;
	}

	public void setCourseFees(String courseFees) {
		CourseFees = courseFees;
	}

	public String getCourseDuration() {
		return CourseDuration;
	}

	public void setCourseDuration(String courseDuration) {
		CourseDuration = courseDuration;
	}

	public String getCourseId() {
		return CourseId;
	}

	public void setCourseId(String courseId) {
		CourseId = courseId;
	}

	@Override
	public String toString() {
		return "courses [CourseName=" + CourseName + ", CourseFees=" + CourseFees + ", CourseDuration=" + CourseDuration
				+ ", CourseId=" + CourseId + ", getCourseName()=" + getCourseName() + ", getCourseFees()="
				+ getCourseFees() + ", getCourseDuration()=" + getCourseDuration() + ", getCourseId()=" + getCourseId()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString()
				+ "]";
	}

}
