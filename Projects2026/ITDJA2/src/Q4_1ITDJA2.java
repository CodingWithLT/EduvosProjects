import java.util.LinkedList;

public class Q4_1ITDJA2 {
    //Binary search tree
    static class BSTNode {
        String clientName;
        BSTNode left, right;

        public BSTNode(String name) {
            this.clientName = name;
            this.left = this.right = null;
        }
    }

    static class BinarySearchTree {
        private BSTNode root;

        //Add a client
        public void insert(String name) {
            root = insertRec(root, name);
        }

        private BSTNode insertRec(BSTNode root, String name) {
            if (root == null) {
                return new BSTNode(name);
            }
            if (name.compareToIgnoreCase(root.clientName) < 0) {
                root.left = insertRec(root.left, name);
            }
            else if (name.compareToIgnoreCase(root.clientName) > 0) {
                root.right = insertRec(root.right, name);
            }
            return root;
        }

        //Find a specified client
        public boolean find(String name) {
            return findRec(root, name);
        }

        private boolean findRec(BSTNode root, String name) {
            if (root == null) {
                return false;
            }
            if (root.clientName.equalsIgnoreCase(name)) {
                return true;
            }
            if (name.compareToIgnoreCase(root.clientName) < 0) {

                return findRec(root.left, name);
            }
            return findRec(root.right, name);
        }

        // Print current tree contents
        public void displayTree() {
            displayTreeRec(root);
            System.out.println();

        }

        private void displayTreeRec(BSTNode root) {
            if (root != null) {
                displayTreeRec(root.left);
                System.out.print("[" + root.clientName + "] ");
                displayTreeRec(root.right);
            }
        }

        public java.util.List<String> produceAlphabeticalListing() {
            java.util.List<String> list = new java.util.ArrayList<>();
            inOrderTraversal(root, list);
            return list;
        }

        private void inOrderTraversal(BSTNode node, java.util.List<String> list) {
            if (node != null) {
                inOrderTraversal(node.left, list);
                list.add(node.clientName);
                inOrderTraversal(node.right, list);
            }
        }




    }

    // Hash table
    static class HashTable {
        private final int capacity;
        private final LinkedList<String>[] table;

        @SuppressWarnings("unchecked")
        public HashTable(int capacity) {

            this.capacity = capacity;
            this.table = new LinkedList[capacity];
            for (int i = 0; i < capacity; i++) {

                table[i] = new LinkedList<>();

            }
        }

        private int hash(String key) {
            return Math.abs(key.toLowerCase().hashCode()) % capacity;
        }

        //Add a client
        public void insert(String name) {
            int index = hash(name);
            if (!table[index].contains(name)) {
                table[index].add(name);
            }
        }

        //Find a specified client
        public boolean find(String name) {
            int index = hash(name);
            return table[index].contains(name);
        }

        public java.util.List<String> dumpElementsUnsorted() {
            java.util.List<String> list = new java.util.ArrayList<>();
            for (LinkedList<String> bucket : table) {
                list.addAll(bucket);
            }
            return list;
        }

    }

    //Execution and verify
    public static void main(String[] args) {

        // Populate with 8 client company names
        String[] initialClients = {
                "RiverPortLogistics", "JohnCorp", "BobCorp", "FiveIndustries",
                "ManyMoreCompanies", "ICantThinkOfAnyCorp", "TemuShipping", "LastIndustries"
        };

        BinarySearchTree bst = new BinarySearchTree();
        HashTable hashTable = new HashTable(11);

        for (String client : initialClients) {
            bst.insert(client);
            hashTable.insert(client);
        }
        System.out.println("Successfully populated BST and Hash table with " + initialClients.length + " clients.\n");

        // Demonstration of Adding a Client
        System.out.println("Testing adding");
        String addition = "NewOneCorp";
        System.out.println("Adding client: " + addition);
        bst.insert(addition);
        hashTable.insert(addition);

        System.out.print("Current BST nodes: ");
        bst.displayTree();

        //Demonstration Finding Clients
        System.out.println("\nTesting find clients");
        String target1 = "JohnCorp";
        String target2 = "MissingLink Inc";

        System.out.println("BST: Search " + target1 + " Found: " + bst.find(target1));
        System.out.println("BST: Search " + target2 + " Found: " + bst.find(target2));

        System.out.println("Hash Table: Search " + target1 + " Found: " + hashTable.find(target1));
        System.out.println("Hash Table: Search " + target2 + " Found: " + hashTable.find(target2));

        //4.2 Alphabetical generation
        System.out.println("\n4.2 Alphabetical List ");
        System.out.println("BST Native alphabetical listing:");
        System.out.println(bst.produceAlphabeticalListing());

        System.out.println("\nHash table sequential dump:");
        java.util.List<String> hashList = hashTable.dumpElementsUnsorted();
        System.out.println(hashList);

        System.out.println("Hash Table output:");
        java.util.Collections.sort(hashList);
        System.out.println(hashList);

    }
}
