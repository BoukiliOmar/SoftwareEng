import java.util.ArrayList;
import java.util.List;
public class Polynomial {
    public int a;
    public int b;
    public int c;

    public Polynomial(int a, int b, int c){
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public List<Double> roots(){
        List<Double> res = new ArrayList<>();
        double delta = this.b*this.b - 4*this.a*this.c;

        if(delta > 0){
            res.add((-b - Math.sqrt(delta))/(2*this.a));
            res.add((-b + Math.sqrt(delta))/(2*this.a));
            return res;
        }
        else if (delta == 0){
            res.add(-((double)this.b/(2*this.a)));
            return res;
        }
        else{
            return res;
        }
    }
}
