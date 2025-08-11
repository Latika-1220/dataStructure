package non_linear;

import java.util.LinkedList;
import java.util.Queue;

public class GrapMatrix {
	static int[][] matrix;
	static int vertices;
	public GrapMatrix(int vert) {
		vertices=vert;
		matrix=new int[vertices][vertices];
	}
	public static void print() {
		for(int i=0;i<vertices;i++) {
			for(int j=0;j<vertices;j++) {
				System.out.print(matrix[i][j]+" ");
			}
			System.out.println();
		}
	}
	public static void addEdges(int src,int des) {
		matrix[src][des]=1;
		matrix[des][src]=1;
	}
	public static void bfs(int start) {
		boolean[] visited = new boolean[vertices];
		Queue<Integer> data=new LinkedList<>();
		visited[start]=true;
		data.add(start);
		while(!data.isEmpty()) {
			int current=data.poll();
			System.out.print(current+" ");
			for(int i=0;i<vertices;i++) {
				if(matrix[current][i]==1 && !visited[i]) {
					visited[i]=true;
					data.add(i);
				}
			}
		}
	}
	public static void dfsUtil(int start,boolean visited[]) {
		visited[start]=true;
		System.out.print(start+" ");
		for(int i=0;i<vertices;i++) {
			if(matrix[start][i]==1 && !visited[i]) {
				dfsUtil(i,visited);
			}
		}
	}
	public static void dfs(int start) {
		boolean[] visited = new boolean[vertices];
		dfsUtil(start,visited);
	}
	public static void main(String[] args) {
		GrapMatrix as=new GrapMatrix(5);
		addEdges(0,1);
		addEdges(0,2);
		addEdges(2,1);
		addEdges(2,3);
		addEdges(3,4);
		addEdges(4,1);
		print();
		System.out.println("Breadth First Search:");
		bfs(0);
		System.out.println();
		System.out.println("Deapth First Search:");
		dfs(4);
	}

}
