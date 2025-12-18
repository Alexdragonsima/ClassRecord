public record Product(String name,double price) {
    public Product{
        if(name==null||name.isBlank()){
            throw new IllegalArgumentException("Название не может быть пустым и/или null");
        }
        if(price<=0){
            throw new IllegalArgumentException("Товар не может ничего не стоить или быть с отрицательной стоимостью");
        }
    }
}
