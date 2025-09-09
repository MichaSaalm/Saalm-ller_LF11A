import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Collections;
import java.util.Scanner;

/*Deklaration einer Liste vom Typ int, die mit 20 Zufallszahlen zwischen 1 und 9 initialisiert wird.
Ausgabe der Liste. CHECK
Benutzereingabe, der Benutzer soll eine beliebige Suchzahl zwischen 1 und 9 eingeben.
Ausgabe, wie oft sich die Zahl in der Liste befindet.
Ausgabe aller Indices, an denen die Suchzahl auftritt.

Löschen aller Elemente der Liste, die die Suchzahl enthalten.

Ausgabe der Liste.

Einfügen einer 0 als neues Element hinter jeder 5 in der Liste.
Ausgabe der Liste.*/
public class Main {
    public static void main(String[] args){
        ArrayList<Integer> list = init();
        output(list);
        int searchInt = askInputSearch();
        SearchForNumberCount(list,searchInt);
        SearchForNumberIndexes(list, searchInt);
        list = DeleteTarget(list, searchInt);
        AddZeroIfFive(list);
    }
    private static void AddZeroIfFive(ArrayList<Integer> list){
        for (int i = 0; i < list.size();i++) {
            if (list.get(i) == 5) {
                list.add(i+1, 0);
            }
        }
        System.out.println("Liste nach Einfuegen von 0 hinter jeder 5");
        output(list);
    }
    private static ArrayList<Integer> DeleteTarget(ArrayList<Integer>list, int deleteInt)
    {
        for (int i = 0; i < list.size();i++) {
            if (list.get(i) == deleteInt) {
            list.remove(i);
            }
        }
        System.out.printf("Liste nach Löschung von %d:", deleteInt);
        System.out.println();
        output(list);
        return list;
    }
    private static void SearchForNumberIndexes(ArrayList<Integer> list, int searchInt){
        System.out.println("Die Zahl kommt an folgenden Indices in der Liste vor:");
        for (int i = 0; i < list.size();i++) {
            if (list.get(i) == searchInt) {
                outputSingle(list, i);
            }
        }
    }

    private static void SearchForNumberCount(ArrayList<Integer> list, int searchInt){
        int count = 0;
        for (Integer integer : list) {
            if (integer == searchInt) {
                count++;
            }
        }
        String output = String.format("Die Zahl %d kommt %d mal in der Liste vor.", searchInt, count);
        System.out.println(output);
    }

    private static int askInputSearch(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Eine Zahl zwischen 1 und 9:");
        String input = scanner.next();

        return Integer.parseInt(input);
    }

  private static  ArrayList<Integer> init(){
        ArrayList<Integer> list = new ArrayList<Integer>();
        //20 zufällig erzeugten Zahlen zwischen 1 und 9 in der Liste hinzufügen.
        for (int i = 0; i <= 20; i++) {
            list.add((int) (Math.random() * 9 + 1));
        }
        return list;
    }
    private static void output(ArrayList<Integer> list)
    {
        //Formatierte Ausgabe einer Liste
        for(int i = 0; i < list.size(); i++)
            System.out.printf("myList[%2d]: %3d\n", i, list.get(i));

    }
    private static void outputSingle(ArrayList<Integer> list, Integer index)
    {
        System.out.printf("myList[%2d]: %3d\n", index, list.get(index));
    }

}