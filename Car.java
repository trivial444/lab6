import java.time.Year;

public class Car {
    private int id;
    private String brand;
    private String model;
    private int year;
    private String color;
    private double price;
    private String registrationNumber;

    // Конструктор
    public Car(int id, String brand, String model, int year, String color, double price, String registrationNumber) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.price = price;
        this.registrationNumber = registrationNumber;
    }

    // Геттеры
    public int getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public String getColor() { return color; }
    public double getPrice() { return price; }
    public String getRegistrationNumber() { return registrationNumber; }

    // Переопределяем toString для удобного вывода
    @Override
    public String toString() {
        return "Car{" +
                "id=" + id +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", color='" + color + '\'' +
                ", price=" + price +
                ", registrationNumber='" + registrationNumber + '\'' +
                '}';
    }

    /**
     * Статический метод: возвращает массив автомобилей заданной марки,
     * которые эксплуатируются больше указанного числа лет.
     *
     * @param cars массив автомобилей (может содержать null)
     * @param brand марка автомобиля (если null — возвращает пустой массив)
     * @param years количество лет эксплуатации (строго больше)
     * @return массив подходящих автомобилей (без null)
     */
    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brand, int years) {
        // Обрабатываем null-входы
        if (cars == null || brand == null) {
            return new Car[0];
        }

        // Текущий год
        int currentYear = Year.now().getValue();

        // Считаем, сколько автомобилей подходят под условие
        int count = 0;
        for (Car car : cars) {
            if (car != null && car.getBrand().equals(brand)) {
                int age = currentYear - car.getYear();
                if (age > years) {
                    count++;
                }
            }
        }

        // Создаем результат и заполняем
        Car[] result = new Car[count];
        int index = 0;
        for (Car car : cars) {
            if (car != null && car.getBrand().equals(brand)) {
                int age = currentYear - car.getYear();
                if (age > years) {
                    result[index++] = car;
                }
            }
        }

        return result;
    }

    // Тестовый метод main
  public static void main(String[] args) {
    // 1. Создаем тестовые данные
    Car[] testCars = {
        new Car(1, "Toyota", "Camry", 2018, "Белый", 1500000, "A111AA123"),
        new Car(2, "Toyota", "Corolla", 2020, "Чёрный", 1200000, "B222BB456"),
        new Car(3, "Honda", "Civic", 2015, "Серый", 1000000, "C333CC789"),
        new Car(4, "Toyota", "Prius", 2017, "Синий", 1300000, "D444DD012"),
        new Car(5, "Honda", "Accord", 2022, "Красный", 1800000, "E555EE345"),
        null,  // null-элемент
        new Car(7, "Toyota", "Yaris", 2016, "Зелёный", 900000, "G777GG901")
    };

    System.out.println("=== Тестирование метода getCarByBrendAndYearOperational ===\n");

    // Тест 1: Toyota старше 5 лет (на 2025 год)
    System.out.println("1. Toyota старше 5 лет:");
    Car[] result1 = getCarByBrendAndYearOperational(testCars, "Toyota", 5);
    for (Car car : result1) {
        int age = Year.now().getValue() - car.getYear();
        System.out.println(car + " (возраст: " + age + " лет)");
    }
    System.out.println();

    // Тест 2: Honda старше 10 лет (должно быть пусто)
    System.out.println("2. Honda старше 10 лет (ожидается пусто):");
    Car[] result2 = getCarByBrendAndYearOperational(testCars, "Honda", 10);
    if (result2.length == 0) {
        System.out.println("  Результат: пустой массив (OK)");
    } else {
        for (Car car : result2) {
            int age = Year.now().getValue() - car.getYear();
            System.out.println(car + " (возраст: " + age + " лет)");
        }
    }
    System.out.println();

    // Тест 3: Граничный случай — Toyota старше 7 лет
    System.out.println("3. Toyota старше 7 лет (граница: 2018 год не входит):");
    Car[] result3 = getCarByBrendAndYearOperational(testCars, "Toyota", 7);
    for (Car car : result3) {
        int age = Year.now().getValue() - car.getYear();
        System.out.println(car + " (возраст: " + age + " лет)");
    }
    System.out.println();

    // Тест 4: Пустой массив
    System.out.println("4. Пустой входной массив:");
    Car[] result4 = getCarByBrendAndYearOperational(new Car[0], "Toyota", 5);
    System.out.println("  Размер результата: " + result4.length + " (ожидается 0)\n");

    // Тест 5: brand = null
    System.out.println("5. brand = null:");
    Car[] result5 = getCarByBrendAndYearOperational(testCars, null, 5);
    System.out.println("  Размер результата: " + result5.length + " (ожидается 0)\n");

    // Тест 6: cars = null
    System.out.println("6. cars = null:");
    Car[] result6 = getCarByBrendAndYearOperational(null, "Toyota", 5);
    System.out.println("  Размер результата: " + result6.length + " (ожидается 0)\n");

    // Тест 7: Не существующая марка
    System.out.println("7. Марка BMW (не существует):");
    Car[] result7 = getCarByBrendAndYearOperational(testCars, "BMW", 5);
    System.out.println("  Размер результата: " + result7.length + " (ожидается 0)\n");
}

}
