import java.util.*;
public class edgesexists {
    ArrayList<List<Integer>> list=new ArrayList<>();
    edgesexists(int v) {
        for (int i = 0; i < v; i++) {
            list.add(new ArrayList<>());
        }
    }
        public  void addingedges(int u, int v){
            list.get(u).add(v);
            list.get(v).add(u);
        }
        //is the edge exists
//        public void isedge(int u,int v){
//            if(list.get(u).contains(v)){
//                System.out.println("True");
//            }
//            else{
//                System.out.println("False");
//            }
//        }
    //remove the vertex and its paticular edges also
        public void remove(int v){
        for(int i=0;i<list.size();i++){
            for(int j=0;j<list.get(i).size();j++){
                if(list.get(i).get(j)==v){
                    list.get(i).remove(j);
                }
            }
        }
        list.remove(v);
        }
        public void display(){
            for(int i=0;i<list.size();i++) {
                System.out.print(i + "--> ");
                System.out.print(list.get(i));
                System.out.println();
            }

        }

    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int v=in.nextInt();
        edgesexists g=new edgesexists(v);

        //g.isedge(2,3);
        int r=in.nextInt();
        g.remove(r);
        //g.remove(4,2);
        g.display();
    }
}
