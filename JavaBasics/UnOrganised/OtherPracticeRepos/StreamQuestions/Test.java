public class Test {
    public static void main(String[] args) {

        // Q - 1)
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        List<Integer> ans =  numbers.stream()filter(elem -> elem>5).collect(Collectors.toList());

        List<String> stringList = Arrays.asList("banana", "apple", "orange", "grapes");
        List<String> uppercaseList = stringList.stream().map(s -> s.toUppercase()).collect(Collectors.toList());

        List<List<String>> words = List.of(
                Arrays.asList("one", "two"),
                Arrays.asList("three", "four"),
                Arrays.asList("five","six")
        );

        List<String> flattenList = words.stream().flatMap(lst -> lst.stream()).collect(Collectors.toList());
    }
}