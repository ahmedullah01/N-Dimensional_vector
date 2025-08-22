public class Runner {
    public void run(){
   //creating vector
        vectors v1 = new vectors();
        //modifying
        v1.addinlist(1);
        v1.addinlist(3);
        v1.addinlist(6);
        v1.set(0,9);
//iterator
        for (int  i  = 0 ; i<v1.length(); i++){
            double ans = v1.get(i);
            System.out.println(ans);
        }
//equal
        vectors v2 = new vectors();
        boolean check = v2.equals(v1);
        System.out.println(check);

        //cloning
        vectors v3 = v1.clone();
        System.out.println(v3);
    }
}
