package demo;

import java.util.Scanner;

public class MovieOperator {
    private Movie[] movies;
    public MovieOperator(Movie[] movies){
        this.movies = movies;
    }
    public void printAllMovies(Movie[] movies) {
        for(int i = 0; i<movies.length; i++){
            Movie m =movies[i];
            System.out.println(m.getId()+"\t"+m.getName()+"\t"+m.getPrice()+"\t"+m.getActor());
        }
    }
    public void searchMovieById() {
        System.out.println("请输入要查询的编号：");
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        for(int i = 0; i<movies.length; i++){
            Movie m = movies[i];
            if(m.getId()==id){
                System.out.println(m.getId()+"\t"+m.getName()+"\t"+m.getPrice()+"\t"+m.getActor());
                return;
            }
        }
        System.out.println("没有找到该编号对应的电影");
    }


}
