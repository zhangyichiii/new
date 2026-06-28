package demo;

public class Test {
    public static void main(String[] args){
        Movie[] arr = new Movie[6];

        arr[0] = new Movie(1, "唐顿庄园", 9.5, "唐顿·戴维森");
        arr[1] = new Movie(2, "唐顿庄园2", 9.5, "唐顿·戴维森");
        arr[2] = new Movie(3, "唐顿庄园3", 9.5, "唐顿·戴维森");
        arr[3] = new Movie(4, "唐顿庄园4", 9.5, "唐顿·戴维森");
        arr[4] = new Movie(5, "唐顿庄园5", 9.5, "唐顿·戴维森");
        arr[5] = new Movie(6, "唐顿庄园6", 9.5, "唐顿·戴维森");

        MovieOperator mo = new MovieOperator(arr);
        mo.printAllMovies(arr);//ALT+SHIFT
        mo.searchMovieById();
    }
}
