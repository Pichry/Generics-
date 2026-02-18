import java.util.Arrays;

public class Main {

    public static void main(String[] args){

        Integer[] numbers1 = {0,2,4};
        Integer[] numbers2 = {3,5,7};

        Integer[] mergedNumbers = GenericArrayUtility.mergeArrays(numbers1, numbers2);

        System.out.println("Merged Integer Array: " + Arrays.toString(mergedNumbers));

        String[] name1 = {"Eddy", "Rona"};
        String[] name2 = {"Chanisse", " Clesence"};

        String[] mergedFruits = GenericArrayUtility.mergeArrays(name1, name2);

        System.out.println("Merged String Array: " + Arrays.toString(mergedFruits));
    }
}

