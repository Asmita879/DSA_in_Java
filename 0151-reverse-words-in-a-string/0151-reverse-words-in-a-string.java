class Solution {
    public String reverseWords(String s) {

        char[] arr = s.toCharArray();

        // Step 1: Reverse the entire character array
        reverse(arr, 0, arr.length - 1);

        // Step 2: Reverse each individual word
        int start = 0;

        for (int i = 0; i <= arr.length; i++) {

            if (i == arr.length || arr[i] == ' ') {

                reverse(arr, start, i - 1);
                start = i + 1;
            }
        }

        // Step 3: Remove extra spaces and build result
        StringBuilder result = new StringBuilder();

        int i = 0;

        while (i < arr.length) {

            if (arr[i] == ' ') {
                i++;
                continue;
            }

            if (result.length() > 0) {
                result.append(' ');
            }

            while (i < arr.length && arr[i] != ' ') {
                result.append(arr[i]);
                i++;
            }
        }

        return result.toString();
    }

    public void reverse(char[] arr, int left, int right) {

        while (left < right) {

            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}