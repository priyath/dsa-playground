package dev.priyathgregory.dsa;

/*
    1. add an element to the array
    2. get an element from the array based on index
    3. delete an element from the array
    4. get size of the array
 */
public class DSADynamicArray {
    private int[] arr;
    private int itemCount;

    public DSADynamicArray(int n) {
        this.arr = new int[n];
    }

    public int getSize() {
        return itemCount;
    }

    public void append(int item) {
        if (this.arr.length == this.itemCount) {
            int[] newArr = new int[this.arr.length * 2];
            for (int i = 0; i < this.arr.length; i++) {
                newArr[i] = this.arr[i];
            }
            this.arr = newArr;
        }
        this.arr[itemCount++] = item;
    }

    /*
        requires a left shift of the array. O(n) complexity
     */
    public void removeAt(int index) {
        if (index >= itemCount) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + itemCount);
        }
        for (int i = index; i < itemCount - 1; i++) {
            this.arr[i] = this.arr[i + 1];
        }

        this.itemCount--;
    }

    /*
        constant time operation since we are setting at a specific index
     */
    public void setAt(int index, int item) {
        if (index >= itemCount) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + itemCount);
        }
        this.arr[index] = item;
    }

    /*
        constant time operation since we are getting at a specific index
     */
    public int getAt(int index) {
        if (index >= itemCount) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + itemCount);
        }
        return this.arr[index];
    }

    /*
        Complexity is O(n) do to right shift
        Amortized space complexity is O(1) since array size increase only happens when needed
     */
    public void insertAt(int index, int item) {
        if (index > itemCount) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + itemCount);
        }

        // we need one additional slot. if not enough space, double it
        if (this.arr.length == this.itemCount) {
            int[] newArr = new int[this.arr.length * 2];
            for (int i = 0; i < this.arr.length; i++) {
                newArr[i] = this.arr[i];
            }
            this.arr = newArr;
        }

        // right shift
        for (int i = itemCount - 1; i >= index; i--) {
            this.arr[i + 1] = this.arr[i];
        }

        // set
        this.arr[index] = item;
        this.itemCount++;

    }


}
