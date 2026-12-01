import java.util.Scanner;

class Main {
    /*
    Функцията описва логиката за намиране на дълбочината на първия възел с дадена стойност в двоично дърво.
    Ако възелът не съществува се връща -1.
    */
    static int findDepth(Node root, int target){
        if(root == null){ return -1; }

        if(root.data == target) { return 0; }

        int leftDepth = findDepth(root.left, target);
        if (leftDepth != -1){
            return leftDepth + 1;
        }

        int rightDepth = findDepth(root.right, target);
        if(rightDepth != -1){
            return rightDepth + 1;
        }

        return -1;
    }

    public static void main(String[] args) {
        //Пример с дървото от условието
        Node root = new Node(1,
                new Node(7,
                        new Node(2),
                        new Node(6,
                                new Node(5),
                                new Node(11)
                        )
                ),
                new Node(9,
                        null,
                        new Node(9,
                                new Node(5),
                                null
                        )
                )
        );

        Scanner sc = new Scanner(System.in);
        System.out.print("Въведете стойността на търсения възел: ");
        int target = sc.nextInt();
        int targetDepth = findDepth(root, target);
        if(targetDepth != -1) {
            System.out.println("Дълбочината на възела е: " + targetDepth);
        }
        else{
            System.out.println("Няма намерен възел със стойност " + target);
        }

        sc.close();
    }
}
