public class Piramida {
 private int n;
 public Piramida(int n) {
  this.n = n;
}

public void tipareste() {
for (int i = 1; i <= n; i++) {
    for (int j = 0; j < n - i + 1; j++) {
    System.out.println(i);
    }
    System.out.println();
    }
}
}
