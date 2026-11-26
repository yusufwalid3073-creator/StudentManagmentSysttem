import java.util.Scanner;

public class Main {
    public static void showAllStudentNames(String[] studnetName) {
        for (int i = 0; i < studnetName.length; i++) {
            System.out.println(studnetName[i]);
        }
    }

    public static void showAllStudnetGradesInEachSubject(String[] studnetName, double[][] studnetMarks, int subjectNum) {

        for (int i = 0; i < studnetName.length; i++) {
            System.out.print(studnetName[i] + " ");
            for (int j = 0; j < subjectNum; j++) {
                System.out.print("(" + studnetMarks[i][j] + ") ");
            }
            System.out.println();
        }

    }

    public static void searchStudentByName(String[] studnetName, String input) {
        String existential = input + " not Exist";
        for (int i = 0; i < studnetName.length; i++) {
            if (input.equalsIgnoreCase(studnetName[i])) {
                existential = "Yes " + input + " is Exist ";
                break;
            }

        }
        System.out.println(existential);

    }

    public static int countPassedStudents(double[][] studnetMarks, int subjectNum,int studentNum) {

        int passed = 0;
        for (int i = 0; i < studentNum; i++) {
            int count = 0;
            for (int j = 0; j < subjectNum; j++) {
                if (studnetMarks[i][j] >= 50) {
                    count++;
                }
            }
            if (count == subjectNum) {
                passed++;
            }
        }
        return passed;
    }

    public static void displayAverageForEachSubject(double[][] studnetMarks, int subjectNum, int studentNum) {
        for (int i = 0; i < subjectNum; i++) {
            double sum = 0;
            double avg;
            for (int j = 0; j < studentNum; j++) {
                sum += studnetMarks[j][i];
            }
            avg = sum / studentNum;
            System.out.println("The Average Of Marks in Subject Number (" + (i + 1) + ") is " + avg);

        }


    }

    public static void displayHighestGradeInEachSubject( double[][] studnetMarks, int subjectNum,int studentNum) {
        for (int i = 0; i < subjectNum; i++) {
            double max = studnetMarks[0][i];

            for (int j = 0; j < studentNum; j++) {
                if (max < studnetMarks[j][i])
                    max = studnetMarks[j][i];
            }

            System.out.println("The Maximum  Mark in Subject Number (" + (i + 1) + ") is " + max);

        }


    }

    public static void displayLetterGrades(String[] studnetName, double[][] studnetMarks, int subjectNum) {
        for (int i = 0; i < studnetName.length; i++) {
            char grade;
            System.out.print(studnetName[i] + " ");
            for (int j = 0; j < subjectNum; j++) {
                if (studnetMarks[i][j] >= 85) {
                    grade = 'A';
                } else if (studnetMarks[i][j] >= 75) {
                    grade = 'B';
                } else if (studnetMarks[i][j] >= 65) {
                    grade = 'C';
                } else if (studnetMarks[i][j] >= 50) {
                    grade = 'D';
                } else {
                    grade = 'F';
                }
                System.out.print("(" + grade + ") ");
            }
            System.out.println();
        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int studentNum=5;
        int subjectsNum = 3;
        String[] studentName = new String[studentNum];
        double[][] subjectMarks = new double[studentNum][subjectsNum];
        double marks; // I use it for testing validation be for store grades data in array
        boolean state = true;
        int input;
        for (int i = 0; i < studentName.length; i++) {
            System.out.println("Enter Name for Student Number (" + (i + 1) + ")");
            studentName[i] = sc.next();
            int j = 0;
            while (j < subjectsNum) {

                System.out.println("Enter The marks for Subject Number (" + (j + 1) + ")");
                marks = sc.nextDouble();
                if (marks >= 0 && marks <= 100) {
                    subjectMarks[i][j] = marks;
                    j++;
                } else {
                    System.out.println("Invalid grade \nplease Enter right marks which should be betweem 0 to 100 for subject number (" + (j + 1) + ") .");

                }
            }


        }


        do {
            System.out.println("============================");
            System.out.println("1.Show All Students Names.\n2.Show All Studnet Grades In Each Subject.\n3.Search Student By Name.\n4.Count Passed Students.\n5.Display Average For Each Subject\n6.Display Highest Grade In Each Subject\n7.Display Letter Grades (A-F).\n0.Exit");
            System.out.println("============================");
            input = sc.nextInt();
            switch (input) {
                case 0:
                    state = false;
                    break;
                case 1:
                    showAllStudentNames(studentName);
                    break;
                case 2:
                    showAllStudnetGradesInEachSubject(studentName, subjectMarks, subjectsNum);
                    break;
                case 3:
                    System.out.println("Enter The Name Of Student You Want search ");
                    String searchName = sc.next();
                    searchStudentByName(studentName, searchName);
                    break;
                case 4:

                    int passed = countPassedStudents(subjectMarks,subjectsNum,studentNum);
                    if (passed >0) {
                        System.out.println("we have " + passed+" passed in their exam");
                    }else {
                        System.out.println("no one passed in his exam");
                    }


                    break;
                case 5:
                    displayAverageForEachSubject( subjectMarks, subjectsNum,studentNum);
                    break;
                case 6:
                    displayHighestGradeInEachSubject( subjectMarks, subjectsNum,studentNum);
                    break;
                case 7:
                    displayLetterGrades(studentName, subjectMarks, subjectsNum);
                    break;
                default:
                    System.out.println("Enter valid Input...");


            }

        } while (state);

    }

}
