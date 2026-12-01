class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();

            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    row.add(1);
                } else {
                    int leftParent = triangle.get(i - 1).get(j - 1);
                    int rightParent = triangle.get(i - 1).get(j);
                    row.add(leftParent + rightParent);
                }
            }

            triangle.add(row);
        }

        return triangle;
    }
}