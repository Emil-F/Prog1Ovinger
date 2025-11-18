package classes;

import java.util.Arrays;

public class Matrise {
  private int[][] matrise;

  public Matrise(int[][] matrise) {
    this.matrise = matrise;
  }

  public int[][] getMatrise() {
    return this.matrise;
  }

  public void printMatrise(int[][] mat) {
    for(int[] row : mat) {
      System.out.println(Arrays.toString(row));
    }
  }

  public void addereMatriser(int[][] mat) {
    int[][] sluttMatrise = new int[this.matrise.length][this.matrise.length];

    for(int y = 0; y < this.matrise.length; y++) {
      for(int x = 0; x < this.matrise.length; x++) {
        sluttMatrise[y][x] = matrise[y][x] + mat[y][x];
      }
    }

    this.printMatrise(sluttMatrise);
  }

  public void multiplisereMatriser(int[][] mat) {
    int[][] sluttMatrise = new int[this.matrise.length][this.matrise.length];

    for(int y1 = 0; y1 < this.matrise.length; y1++) {
      for(int x2 = 0; x2 < mat.length; x2++) {
        int resultat = 0;
        for(int i = 0; i < mat.length; i++) {
          resultat += this.matrise[y1][i] * mat[i][x2];
        }
        sluttMatrise[y1][x2] = resultat;
      }
    }

    this.printMatrise(sluttMatrise);
  }

  public void transponerMatrise() {
    int[][] sluttMatrise = new int[this.matrise.length][this.matrise.length];

    for(int y = 0; y < this.matrise.length; y++) {
      for(int x = 0; x < this.matrise.length; x++) {
        sluttMatrise[y][x] = this.matrise[x][y];
      }
    }
    
    this.printMatrise(sluttMatrise);
  }
}
