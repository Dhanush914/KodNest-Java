import java.util.*;

// 1. Binary Search
class BinarySearch {
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);
        System.out.println(al);
        System.out.println("Binary search......");
        int result = Collections.binarySearch(al, 50); // k = 50
        System.out.println("Element found at index : " + result);
    }
}

// 2. Shuffle
class Shuffle {
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);
        System.out.println(al);
        Collections.shuffle(al);
        System.out.println(al);
        // [30, 20, 10, 50, 40]
        // [40, 10, 20, 30, 50]
    }
}

// 3. Swap
class Swap {
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(10); // 0
        al.add(20); // 1
        al.add(30); // 2
        al.add(40); // 3
        System.out.println(al);
        Collections.swap(al, 0, 2);
        System.out.println(al);
    }
}

// 4. Frequency
class Frequency {
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(10);
        al.add(10);
        al.add(55);
        al.add(60);
        al.add(10);
        int count = Collections.frequency(al, 10);
        System.out.println("Frequency is : " + count);
    }
}