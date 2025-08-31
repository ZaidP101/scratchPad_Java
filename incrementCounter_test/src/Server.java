public class Server {
    private int  count =0;
    private int sum = 0;
    public Integer generate(){
        count++;
        sum += count;

        return sum;

    }
}
