import java.util.ArrayList;

public class Traversals {
  public static void main(String[] args) {
    Node<Integer> root = new Node<>(88);


    Node<Integer> child1 = new Node<>(17);
    Node<Integer> child2 = new Node<>(58);
    Node<Integer> child3 = new Node<>(33);

    root.children.add(child1);
    root.children.add(child2);
    root.children.add(child3);

    Node<Integer> child1_1 = new Node<>(5);
    Node<Integer> child1_2 = new Node<>(99);
    child1.children.add(child1_1);
    child1.children.add(child1_2);


    Node<Integer> child2_1 = new Node<>(73);
    child2.children.add(child2_1);

    Node<Integer> child3_1 = new Node<>(24);
    Node<Integer> child3_2 = new Node<>(61);
    Node<Integer> child3_3 = new Node<>(12);
    child3.children.add(child3_1);
    child3.children.add(child3_2);
    child3.children.add(child3_3);


    Node<Integer> child3_1_1 = new Node<>(83);
    Node<Integer> child3_1_2 = new Node<>(6);
    child3_1.children.add(child3_1_1);
    child3_1.children.add(child3_1_2);
    //preOrder(root);
    System.out.println(max(root));
  }
  static void preOrder(Node<?> x) {
  if (x == null) return;
  System.out.println(x.value);
    for(Node<?> y : x.children) {
      preOrder(y);
    }
}
  static int max(Node<Integer> x) {
    if (x == null) return Integer.MIN_VALUE;
    int y = x.value;
    for (Node<Integer> z : x.children) {
      int a = max(z); 
      if (a > y) {
        y = a;
      }
    }
    return y;
  }
}
