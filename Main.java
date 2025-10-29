public class Main {
    public static void main(String args) {
        // Точка входа в программу
    }
public static Car[] getCarByBrand(Car[] cars, String brand) {
        // Обработка граничных случаев
        if (cars == null || cars.length == 0 || brand == null) {
            return new Car[0]; // Возвращаем пустой массив
        }

        // Подсчёт количества автомобилей с указанной маркой
        int count = 0;
        for (Car car : cars) {
            if (car != null && car.getBrand() != null && car.getBrand().equals(brand)) {
                count++;
            }
        }

        // Создаём результирующий массив нужного размера
        Car[] result = new Car[count];
        int index = 0;

        // Заполняем результирующий массив
        for (Car car : cars) {
            if (car != null && car.getBrand() != null && car.getBrand().equals(brand)) {
                result[index++] = car;
            }
        }

        return result;
    }
public static void main(String[] args) {
        // Создаём массив машин для тестирования
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2020, "Белый", 25000.0, "A123BC"),
            new Car(2, "BMW", "X5", 2021, "Чёрный", 60000.0, "B456DE"),
            new Car(3, "Toyota", "Corolla", 2019, "Серый", 18000.0, "C789FG"),
            new Car(4, "Audi", "A4", 2022, "Синий", 45000.0, "D012HI"),
            new Car(5, "BMW", "3 Series", 2020, "Красный", 35000.0, "E345JK")
        };

        // Тестируем метод для марки "Toyota"
        System.out.println("Машины марки Toyota:");
        Car[] toyotaCars = getCarByBrand(cars, "Toyota");
        for (Car car : toyotaCars) {
            System.out.println(car);
        }

        // Тестируем для марки "BMW"
        System.out.println("\nМашины марки BMW:");
        Car[] bmwCars = getCarByBrand(cars, "BMW");
        for (Car car : bmwCars) {
            System.out.println(car);
        }

        // Тестируем для несуществующей марки
        System.out.println("\nМашины марки Ferrari (нет в массиве):");
        Car[] ferrariCars = getCarByBrand(cars, "Ferrari");
        if (ferrariCars.length == 0) {
            System.out.println("Машин марки Ferrari не найдено.");
        } else {
            for (Car car : ferrariCars) {
                System.out.println(car);
            }
        }
    }
}
