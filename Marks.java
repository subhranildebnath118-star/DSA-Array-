public class Marks {
    public static void main(String[] args) {
        int[]marks = {100,34,56,27,89,90};
        for (int i = 0; i < marks.length; i++) {
            if(marks[i]<=35){//print only those value that are less than 35
                System.out.println(marks[i]+" ");//value assigned to the indices
                System.out.println(i+" ");//indices

            }
        }
    }
}
