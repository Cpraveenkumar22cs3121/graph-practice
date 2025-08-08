import java.sql.SQLOutput;
import java.util.*;
class graph{
    ArrayList<ArrayList<Integer>> list=new ArrayList<>();
    graph(int v){
        for(int i=0;i<v;i++){
            list.add(new ArrayList<Integer>());
        }
    }
    public void addingedges(int u,int v){
        list.get(u).add(v);
        list.get(v).add(u);
    }
    public void bfs(int v){
        System.out.println("BFS");
        Queue<Integer> q=new LinkedList();
        boolean visited[]=new boolean[list.size()];
        q.add(v);
        visited[v]=true;
        while(q.size()!=0){
            int vertex=q.remove();
            System.out.print(vertex+" ");
            for(int i=0;i<list.get(vertex).size();i++){
                int av=list.get(vertex).get(i);
                if(!visited[av]){
                    visited[av]=true;
                    q.add(av);
                }
            }
        }
    }
    public void dfs(int v){
        System.out.println("DFS");
        Stack<Integer> s=new Stack<>();
        boolean visited[]=new boolean[list.size()];
        s.push(v);
        visited[v]=true;
        while(s.size()!=0){
            int vertex=s.pop();
            System.out.print(vertex+" ");
            for(int i=0;i<list.get(vertex).size();i++){
                int av=list.get(vertex).get(i);
                if(!visited[av]){
                    visited[av]=true;
                    s.push(av);
                }
            }
        }
    }
    public void display(){
        for(int i=0;i<list.size();i++){
            System.out.print(i+"-> ");
            for(int j=0;j<list.get(i).size();j++){
                System.out.print(list.get(i).get(j)+" ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        graph g=new graph(5);
        g.addingedges(0,1);
        g.addingedges(0,3);
        g.addingedges(1,2);
        g.addingedges(1,3);
        g.addingedges(2,4);
        g.addingedges(3,4);
        System.out.println("Adjancency list:");
        g.display();
        g.bfs(0);
        System.out.println();
        g.dfs(0);
        System.out.println();
    }
}