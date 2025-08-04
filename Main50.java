class Main50 { 
    public boolean isSubset(int a[], int b[]) {
        for (int i = 0; i < b.length; i++) {
            boolean found = false;
            for (int j = 0; j < a.length; j++) {
                if (b[i] == a[j]) {
                    found = true;
                    break;
                }
            }
            if (!found) return false;  // If any element in b is not found in a, return false
        }
        return true;  // All elements in b exist in a
    }

    public static void main(String[] args) {
        int a[] = {10,5,2,23,19};
        int b[] = {11, 3, 7, 1, 7};

        Main50 obj = new Main50();
        System.out.println(obj.isSubset(a, b));  // Expected output: true (all elements of b are in a)
    }
}

