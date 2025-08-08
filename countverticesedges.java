import org.w3c.dom.ls.LSOutput;

import java.sql.SQLOutput;
import java.util.*;
public class countverticesedges {
    HashMap<Integer,Set<Integer>> map=new HashMap<>();
    public void addingedges(int u, int v){
        if(!map.containsKey(u)){
            map.put(u,new HashSet<>());
        }
        map.get(u).add(v);
        if(!map.containsKey(v)){
            map.put(v,new HashSet<>());
        }
        map.get(v).add(u);
    }

    public void  countvertices(){
        System.out.println(map);
        int countvertice =map.size();
        int countedges=0;
        for(Set<Integer> i:map.values()){
            countedges+=i.size();
        }
        int sumedges=countedges/2;
        System.out.println(countvertice);
        System.out.println(sumedges);
    }

    public static void main(String[] args) {
        countverticesedges g=new countverticesedges();
        g.addingedges(0,1);
        g.addingedges(0,3);
        g.addingedges(1,2);
        g.addingedges(1,3);
        g.addingedges(2,4);
        g.addingedges(3,4);
        g.addingedges(4,3);
        g.countvertices();
    }
}