package solved0629;

public class PRGMS_181850_정수부분 {
    public static void main(String args[]){
        System.out.println(solution(2.2));
        System.out.println(solution(2.7));
    }

    static int solution(double math){
        return (int) Math.floor(math);
    }
}
