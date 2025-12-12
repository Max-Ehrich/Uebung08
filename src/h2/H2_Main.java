package h2;

public class H2_Main {
    public static void main(String[] args) {
        SimpleList myList = new SimpleList();

        myList.append(12);
        myList.append(45);
        myList.append(66);
        myList.append(12);
        myList.append(45);
        myList.append(60);

        System.out.println("Nach append:");
        printList(myList);

        myList.insertAfter(45, 4);
        System.out.println("Nach insertAfter(45, 4):");
        printList(myList);

        myList.delete(45);
        System.out.println("Nach delete(45):");
        printList(myList);
    }

    public static void printList(SimpleList list) {
        Node curr = list.getFirst();

        while (curr != null) {
            System.out.print(curr.value + " ");
            curr = curr.next;
        }
        System.out.println();
    }
}
