import java.util.Scanner;

class Main {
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
        Node root = new Node(1);
        root.left = new Node(7);
        root.right = new Node(9);

        root.left.left = new Node(2);
        root.left.right = new Node(6);

        root.left.right.left = new Node(5);
        root.left.right.right= new Node(11);

        root.right.right = new Node(9);
        root.right.right.left = new Node(5);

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
    }
}
