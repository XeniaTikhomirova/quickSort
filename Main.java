import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.Arrays;
import java.io.FileWriter;
import java.nio.file.Files;

public static void main (String[] args) {

//  String[] test = {"g", "i", "a", "d", "b"};
//  System.out.println("TEST Before: " + Arrays.toString(test));
//  quickSort(test, 0, test.length-1);
//  System.out.println("TEST After:  " + Arrays.toString(test));  // [a,b,d,g,i]

//  Path path = Paths.get("/Users/kseniatikhomirova/IdeaProjects/QuickSort2.0/src/lowercase_letters_20000.csv");
//  Path path = Paths.get("/Users/kseniatikhomirova/IdeaProjects/QuickSort2.0/src/char_array_short.csv");
  Path path = Paths.get("//Users/kseniatikhomirova/IdeaProjects/QuickSort2.0/src/lowercase_letters_10.csv");

  String[] strArray;
  String textFile = "";
  int lengthStringToSort = 0;

  try {
    textFile = Files.readString(path);
  }
  catch(IOException e) {
    e.printStackTrace();
    System.out.println("Error reading file.");
    return;
  }

  strArray = textFile.split(",");
  lengthStringToSort = strArray.length;
  System.out.println("Length: " + lengthStringToSort);

  //Borders:
  int leftBorder = 0;
  int rightBorder = lengthStringToSort - 1;

//  System.out.println("Raw textFile: '" + textFile + "'");
  System.out.println("Before Sorting: " + Arrays.toString(strArray));
//  System.out.println("Before Sorting (first 30): " + Arrays.toString(Arrays.copyOf(strArray, Math.min(30, strArray.length))));

  System.out.println("== START SORT ==");

  quickSort(strArray, leftBorder, rightBorder);
//  Arrays.sort(strArray);
  System.out.println("== END SORT ==");

  System.out.println("After Sorting: " + Arrays.toString(strArray));

  writeFile(strArray);
}

// 2. To start sorting - to define indexes:
public static int getNewPivotIndex(String[] strArray, int leftBorder, int rightBorder){

  //Set random numb between FIX start of the array and the RANDOM end:
  int setRandomIndexForPivot = leftBorder + (int)(Math.random() * (rightBorder - leftBorder + 1));
  System.out.println("Random Index: " + setRandomIndexForPivot);

  //Get value on this RANDOM position:
  String pivotValue = strArray[setRandomIndexForPivot];
  System.out.println("Random Pivot: " + pivotValue);

  //Copy reference on the new pivot value in temp:
  String tempForRandomPivot = strArray[setRandomIndexForPivot];

  //Set Pivot Value to the right border (in other words - swap):
  strArray[setRandomIndexForPivot] = strArray[rightBorder];

  //Set ex-last value to the place of RANDOM pivot value (in other words - swap):
  strArray[rightBorder] = tempForRandomPivot;

  System.out.println("After SWAP with Random Pivot: " + Arrays.toString(strArray));

  int leftIndex = leftBorder;
  int rightIndex = rightBorder;
  int bevorPivotPosition = rightBorder - 1;
//  String pivotValue = strArray[rightBorder];
  pivotValue = strArray[rightBorder];
  System.out.println("Pivot value is: "+ pivotValue);

  while (leftIndex < bevorPivotPosition) {

    //for the left side (element on the left side + it's value is less then pivot's value):
    while (leftIndex < rightIndex && strArray[leftIndex].compareTo(pivotValue) < 0) {
      leftIndex++;
    }
    //for the right side:
    while (bevorPivotPosition > leftBorder && strArray[bevorPivotPosition].compareTo(pivotValue) > 0) {
      bevorPivotPosition--;
    }

    //Swap left to right only when value > Pivot value:
    if(leftIndex < bevorPivotPosition){
      String tempOne = strArray[leftIndex];
      strArray[leftIndex] = strArray[bevorPivotPosition];
      strArray[bevorPivotPosition] = tempOne;
    }

  }
  //The last swap ...
  if(strArray[leftIndex].compareTo(pivotValue) > 0) {
    String tempTwo = strArray[leftIndex];
    strArray[leftIndex] = pivotValue;
    strArray[rightBorder] = tempTwo;
  }
  return leftIndex;
}

static void quickSort(String[] strArray, int leftBorder, int rightBorder){

  if(leftBorder>=rightBorder) return;

  if (leftBorder < rightBorder){

    int pivot = getNewPivotIndex(strArray, leftBorder, rightBorder);

    quickSort(strArray, leftBorder, pivot - 1);

    quickSort(strArray,pivot + 1, rightBorder);

  }
}

public static void writeFile(String[] strArray)  {
  try{
    FileWriter fileWriter = new FileWriter("sorted_array_letters_short.csv");
//    fileWriter.write(Arrays.toString(strArray));
    fileWriter.write(String.join(",", strArray));
    fileWriter.close();
  }
  catch (IOException e){
    System.out.println("An error occurred.");
  }

}