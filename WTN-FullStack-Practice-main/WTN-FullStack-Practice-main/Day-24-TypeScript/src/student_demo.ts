// Exercise 2: Variables, Data Types, Arrays, Functions, Loops, Conditions
console.log('=== Exercise 2: TypeScript Basics ===');
const studentName: string = 'Raghavendra';
const studentId: number = 1;
const isActive: boolean = true;
const departments: string[] = ['CSE', 'ECE', 'IT', 'MECH'];
const marksList: number[] = [92, 88, 95, 84, 79, 91];

function calculateGrade(marks: number): string {
  if (marks >= 90) return 'A+';
  if (marks >= 80) return 'A';
  if (marks >= 70) return 'B+';
  return 'B';
}

console.log(`Student: ${studentName} (ID: ${studentId}) | Active: ${isActive}`);
console.log('Departments:', departments.join(', '));
let total = 0;
for (const m of marksList) total += m;
console.log(`Total Marks: ${total} | Average: ${(total / marksList.length).toFixed(2)} | Grade: ${calculateGrade(92)}`);

// Exercise 5: Interface
export interface IStudent {
  studentId: number;
  studentName: string;
  department: string;
  email: string;
  marks: number;
  display(): string;
}

// Exercise 3: Student Class (Properties, Constructor, Methods)
export class Student implements IStudent {
  constructor(
    public studentId: number,
    public studentName: string,
    public department: string,
    public email: string,
    public marks: number
  ) {}

  getGrade(): string {
    return calculateGrade(this.marks);
  }

  display(): string {
    return `#${this.studentId} ${this.studentName} | ${this.department} | ${this.email} | Marks: ${this.marks} (${this.getGrade()})`;
  }
}

// Exercise 4: Inheritance
export class GraduateStudent extends Student {
  constructor(
    studentId: number,
    studentName: string,
    department: string,
    email: string,
    marks: number,
    public specialization: string
  ) {
    super(studentId, studentName, department, email, marks);
  }

  override display(): string {
    return `${super.display()} | Specialization: ${this.specialization}`;
  }
}

// Exercise 6: Array of Student objects
console.log('\n=== Exercises 3, 4, 5 & 6: Class, Inheritance, Interface & Student Array ===');
const students: IStudent[] = [
  new GraduateStudent(1, 'Raghavendra', 'CSE', 'raghavendra@example.edu', 92, 'Cloud & FullStack'),
  new Student(2, 'Ram', 'CSE', 'ram@example.edu', 88),
  new Student(3, 'Sita', 'ECE', 'sita@example.edu', 95),
  new Student(4, 'Laxman', 'IT', 'laxman@example.edu', 84),
  new Student(5, 'Roy', 'MECH', 'roy@example.edu', 79),
  new Student(6, 'Sunny', 'ECE', 'sunny@example.edu', 91),
];

for (const s of students) {
  console.log(s.display());
}
