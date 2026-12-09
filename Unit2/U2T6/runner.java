package Unit2.U2T6;

public class runner {
  public static void main(String[] args) {
//    for (int i = 1; i < 7; i++) {
//  for (int j = 1; j <= 5; j++) {
//    System.out.print("*");
//  }
//  System.out.println();

 
// for (int i2 = 0; i2 <= 5; i2++) {
//  for (int j = 3; j > 1; j--) {
//    System.out.print("*");
//  }
//  System.out.println();
// }

/*for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 6; j++) {
        System.out.print("*");
    }
    System.out.println();
}

for (int i = 0; i < 4; i++) {
    for (int j = 1; j <= 3; j++) {
        System.out.print(j + " ");
    }
*/

    for (int row = 1; row <= 6; row++) {
    for (int col = 1; col <= 5; col++) {
        System.out.print(row * col + " ");
    }
    System.out.println();
}

/* for (int j = 0; j < 5; j++) {
  for (int i = 0; i <= j; i++) {
    System.out.print("*");
  }
  System.out.println();
}*/
/* for (int i = 0; i < 6; i++) {
    for (int j = 0; j <= i; j++) {
        System.out.print(" ");
        System.out.print("*");
    }
    
    System.out.println();
} 
int result = 0;
    int k = 0;
    while (k < 4) {
      int m = 0;
      while (m < 3) {  // nested while loop
        result++;
        m++;
        System.out.println("k " + k + ", m " + m);
      }
      k++;
    }
    System.out.println("result: " + result);
*/

int result = 0;
    int m = 0;
    while (m < 3) {
      int k = 0;
      while (k < 4) {
        result++;
        k++;
        System.out.print("k: " + k);
        System.out.println(", m: " + m);
      }
      m++;
    }
    System.out.println("result: " + result);

}

}
// }