import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
class Main {
     private static final String DEFAULT_SEPARATORS = ",|\n";
    public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string of numbers");
        String input = sc.nextLine().replaceAll("\"", "").trim();


        try {
            int result =add(input);
            System.out.println("Sum: " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
      
    }

     public static int add(String numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0;
        }

        String numbersPart = numbers;
        String customDelimiterRegex = null;

      
        if (numbers.startsWith("//")) {
            int newlineIndex = numbers.indexOf('\n');
            if (newlineIndex == -1) {
            
                return 0;
            }
            String delimiterSpec = numbers.substring(2, newlineIndex);
            numbersPart = numbers.substring(newlineIndex + 1);

         
            if (delimiterSpec.startsWith("[") && delimiterSpec.endsWith("]")) {
              
                List<String> delims = new ArrayList<>();
                int i = 0;
                while (i < delimiterSpec.length()) {
                    int start = delimiterSpec.indexOf('[', i);
                    if (start == -1) break;
                    int end = delimiterSpec.indexOf(']', start);
                    if (end == -1) break;
                    delims.add(Pattern.quote(delimiterSpec.substring(start + 1, end)));
                    i = end + 1;
                }
                customDelimiterRegex = String.join("|", delims);
            } else {
                customDelimiterRegex = Pattern.quote(delimiterSpec);
            }
        }

        String splitRegex;
        if (customDelimiterRegex != null) {
            splitRegex = customDelimiterRegex + "|,|\n";
        } else {
            splitRegex = DEFAULT_SEPARATORS;
        }

        String[] tokens = numbersPart.split(splitRegex);
        List<Integer> negatives = new ArrayList<>();
        int sum = 0;
        for (String t : tokens) {
            if (t == null || t.trim().isEmpty()) continue;
            int n;
            try {
                n = Integer.parseInt(t.trim());
            } catch (NumberFormatException e) {
              
                continue;
            }
            if (n < 0) {
                negatives.add(n);
            } else {
                sum += n;
            }
        }

        if (!negatives.isEmpty()) {
            String msg = negatives.stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", "));
            throw new IllegalArgumentException("Negative numbers not allowed: " + msg);
        }

        return sum;
    }


}
