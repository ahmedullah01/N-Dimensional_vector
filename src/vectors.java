import java.lang.foreign.ValueLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Vector;

 class vectors implements  Cloneable , Iterable<Double> {
    double V;


    private ArrayList<Double> vectors1 = new ArrayList<Double>();


    public void addinlist(double value) {
        vectors1.add(value);
    }


    public double get(int i){
        double getter = vectors1.get(i);
        return getter;
    }


    public void set(int i , double value) {
        vectors1.set(i,value);
        System.out.println("value updated");
    }


    public int length() {
        int len = vectors1.size();
        return len ;
    }


    public vectors add(vectors other){
        int size;
        vectors result = new vectors();
        if(this.vectors1.size()>other.vectors1.size()){
            size = this.vectors1.size();
        }
        else{
            size = other.vectors1.size();
        }
        for(int i  = 0 ; i  < size ; i++) {
            double a;
            if(i<this.vectors1.size()){
                a = this.vectors1.get(i);
            }
            else{
                a = 0.0;
            }

            double b;
            if(i<other.vectors1.size()){
                b =  other.vectors1.get(i);
            }
            else{
                b = 0.0;
            }



            result.vectors1.add(a + b);
        }
        return result ;
    }

    public vectors clone() {
        vectors copy = new vectors();
        copy.vectors1 = new ArrayList<>(this.vectors1); // deep copy of list
        copy.V = this.V; // primitive value direct copy
        return copy;
    }



    public String toString(){
        return  vectors1.toString();
    }


    public boolean equals(vectors other) {          //manually
        boolean check = true;
        if (this.vectors1.size() == other.vectors1.size()) {
            for (int i = 0; i < this.vectors1.size(); i++) {
                if (this.vectors1.get(i).equals(other.vectors1.get(i))) {
                    check = true;
                }
                else{
                    check = false;
                    return check;
                }

            }
        }
        else {
            check = false;
        }
        return check;
    }


    @Override
    public boolean equals(Object obj) {                 //builtin method from object
        if(this == obj) //for ssamw reference
            return true;
        if(!(obj instanceof vectors)) // agar type hi alag hai to false
            return false;
        vectors v = (vectors) obj;
        return this.vectors1.equals(v.vectors1);
    }

     @Override
     public Iterator<Double> iterator() {
         return vectors1.iterator();
     }
}
