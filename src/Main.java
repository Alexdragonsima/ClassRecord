//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    User user1=new User("Anna",36);
    User user2=new User("Alex",33);
    User user3=new User("Ulyana",10);

    System.out.println("=== Вывод обьектов ===");

    System.out.println("user1: " + user1);
    System.out.println("user2: " + user2);
    System.out.println("user3: " + user3);

    System.out.println("\n=== Проверка equals() ===");
    System.out.println("user1.equals(user2): " + user1.equals(user2));
    System.out.println("user2.equals(user3): " + user2.equals(user3));
    System.out.println("user1.equals(user3): " + user1.equals(user3));

    System.out.println("\n=== Хэш-коды ===");
    System.out.println("user1.hashCode(): " + user1.hashCode());
    System.out.println("user2.hashCode(): " + user2.hashCode());
    System.out.println("user3.hashCode(): " + user3.hashCode());

    System.out.println("\n=== Доступ к полям ===");
    System.out.println("Имя user1: " + user1.name() + user1.age());
    System.out.println("Имя user2: " + user2.name() + user2.age());
    System.out.println("Имя user3: " + user3.name() + user3.age());

    List<OrderItem>items=new ArrayList<>();
    items.add(new OrderItem("Вентиляторы",6,390));
    items.add(new OrderItem("Системный блок",1,80990));
    items.add(new OrderItem("Клавиатура",1,4990));
    items.add(new OrderItem("Монитор",2,24990));
    for(OrderItem o:items){
        System.out.println((o.pricePerUnit()));
        System.out.println((o.productName()));
        System.out.println((o.quantity()));
        System.out.println("========");
        System.out.println((o.totalPrice()));
    }
}