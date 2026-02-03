//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
//    List<Integer> list = List.of(1, 2, 3, 4);
//    int result = 0;
//    List<Integer> resultList = list.stream()
//            .filter(s->s%2==0)
//            .map(s->s*s)
//            .collect(Collectors.toList());
//    System.out.println(resultList);
//    System.out.println(resultList.stream().mapToInt(Integer::intValue).sum());


    List<Person> person = Arrays.asList(
            new Person ("Никита", "Новый уренгой", 24),
            new Person ("Даниил", "Екатеринбург", 23),
            new Person ("Вячеслав", "Пермь", 27),
            new Person ("Денис", "Тюмень", 27)
    );
    Map<String, Double> result = person.stream()
            .filter(a -> a.getAge() > 18)
            .collect(Collectors.groupingBy(Person::getCity, Collectors.averagingDouble(Person::getAge)));
    result.forEach((city, getAge) ->
            System.out.println("Город: " + city + ", возраст: " + getAge));
}
