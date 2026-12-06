public class Q4_3ITDJA2 {

    //extended node
    static class ExtendedBSTNode {
        String clientName;
        int deliveryCount;
        ExtendedBSTNode left, right;

        public ExtendedBSTNode(String name) {
            this.clientName = name;
            this.deliveryCount = 0;
            this.left = this.right = null;
        }
    }

    static class ExtendedBST {
        private ExtendedBSTNode root;

        public void insert(String name) {
            root = insertRec(root, name);
        }

        private ExtendedBSTNode insertRec(ExtendedBSTNode root, String name) {
            if (root == null) {
                return new ExtendedBSTNode(name);
            }
            if (name.compareToIgnoreCase(root.clientName) < 0) {
                root.left = insertRec(root.left, name);
            } else if (name.compareToIgnoreCase(root.clientName) > 0) {
                root.right = insertRec(root.right, name);
            }
            return root;
        }

        //Finds a client node
        public boolean recordDelivery(String name) {
            ExtendedBSTNode target = searchRec(root, name);
            if (target != null) {
                target.deliveryCount++;
                return true;
            }
            return false;
        }

        private ExtendedBSTNode searchRec(ExtendedBSTNode root, String name) {
            if (root == null || root.clientName.equalsIgnoreCase(name)) {
                return root;
            }
            if (name.compareToIgnoreCase(root.clientName) < 0)
            {
                return searchRec(root.left, name);
            }
            return searchRec(root.right, name);
        }

        public void printDeliveryReport() {
            printReportRec(root);
        }

        private void printReportRec(ExtendedBSTNode root) {
            if (root != null) {
                printReportRec(root.left);
                System.out.println("   Client: " + root.clientName + " Deliveries Processed: " + root.deliveryCount);
                printReportRec(root.right);
            }
        }
    }

    public static void main(String[] args) {

        ExtendedBST systemTree = new ExtendedBST();
        systemTree.insert("RiverPortLogistics");
        systemTree.insert("JohnCorp");
        systemTree.insert("BobCorp");

        System.out.println("Logging freight delivery arrivals...");
        systemTree.recordDelivery("BobCorp");
        systemTree.recordDelivery("JohnCorp");
        systemTree.recordDelivery("BobCorp");

        System.out.println("\nGenerated delivery tally:");
        systemTree.printDeliveryReport();
    }
}
