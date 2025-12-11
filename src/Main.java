import ServiceImpl.CarnationServiceImpl;
import ServiceImpl.RoseServiceImpl;
import ServiceImpl.TulipServiceImpl;
import models.Carnation;
import models.Rose;
import models.Tulip;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner sc = new Scanner(System.in);

    RoseServiceImpl roseService = new RoseServiceImpl();
    CarnationServiceImpl carnationService = new CarnationServiceImpl();
    TulipServiceImpl tulipService = new TulipServiceImpl();

    while (true) {
        System.out.println("\n======== МЕНЮ УПРАВЛЕНИЯ ЦВЕТАМИ ========");
        System.out.println("1. Добавить розы");
        System.out.println("2. Показать все розы");
        System.out.println("3. Найти розы по цвету");
        System.out.println("4. Группировка роз по цвету");
        System.out.println("5. Общая стоимость роз");
        System.out.println("6. Сортировать розы по цене");
        System.out.println("7. Розы по стране производителя");
        System.out.println("8. Средняя цена роз");

        System.out.println("\n9. Добавить гвоздики");
        System.out.println("10. Показать все гвоздики");
        System.out.println("11. Гвоздики с большим сроком хранения");
        System.out.println("12. Есть ли красные гвоздики?");

        System.out.println("\n13. Добавить тюльпаны");
        System.out.println("14. Показать все тюльпаны");
        System.out.println("15. Европейские тюльпаны");
        System.out.println("16. Самый дешёвый тюльпан");

        System.out.println("\n0. Выйти");
        System.out.print("Выберите действие: ");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            // ---------------- РОЗЫ ----------------

            case 1:
                System.out.println("Сколько роз хотите добавить?");
                int countR = sc.nextInt();
                sc.nextLine();

                List<Rose> roses = new ArrayList<>();

                for (int i = 0; i < countR; i++) {
                    System.out.println("Страна производителя:");
                    String country = sc.nextLine();

                    System.out.println("Срок хранения (дни):");
                    int shelf = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Цвет:");
                    String color = sc.nextLine();

                    System.out.println("Цена:");
                    int price = sc.nextInt();


                    roses.add(new Rose(country, shelf, color, price));
                }

                System.out.println(roseService.addFlowers(roses));
                break;

            case 2:
                System.out.println("Все розы: " + roseService.getAllFlowers());
                break;

            case 3:
                System.out.println("Введите цвет:");
                String c = sc.nextLine();
                System.out.println("Розы цвета " + c + ": " + roseService.getFlowersFinByColor(c));
                break;

            case 4:
                System.out.println("Группировка роз по цвету: " + roseService.groupingFlowersByColor());
                break;

            case 5:
                System.out.println("Общая стоимость роз: " + roseService.getSumAllFlowers());
                break;

            case 6:
                System.out.println("Введите порядок (asc/desc): ");
                String order = sc.nextLine();
                System.out.println("Сортировка: " + roseService.getAllFlowersSortByPrice(order));
                break;

            case 7:
                System.out.println("Введите страну:");
                String cn = sc.nextLine();
                System.out.println("Розы из " + cn + ": " + roseService.getByCountry(cn));
                break;

            case 8:
                System.out.println("Средняя цена роз: " + roseService.getAveragePrice());
                break;


            case 9:
                System.out.println("Сколько гвоздик добавить?");
                int countC = sc.nextInt();
                sc.nextLine();

                List<Carnation> carnations = new ArrayList<>();

                for (int i = 0; i < countC; i++) {
                    System.out.println("Страна производителя:");
                    String country = sc.nextLine();

                    System.out.println("Срок хранения (дни):");
                    int shelf = sc.nextInt();

                    sc.nextLine();
                    System.out.println("Цвет:");
                    String color = sc.nextLine();

                    System.out.println("Цена:");
                    int price = sc.nextInt();
                    sc.nextLine();

                    carnations.add(new Carnation(country, shelf, color, price));
                }

                System.out.println(carnationService.addFlowers(carnations));
                break;

            case 10:
                System.out.println("Все гвоздики: " + carnationService.getAllFlowers());
                break;

            case 11:
                System.out.println("Введите минимальный срок хранения:");
                int days = sc.nextInt();
                sc.nextLine();
                System.out.println("Гвоздики (> " + days + " дней): " + carnationService.getByShelfLifeMoreThan(days));
                break;

            case 12:
                System.out.println("Есть ли красные гвоздики? " + carnationService.hasRedCarninations());
                break;


            case 13:
                System.out.println("Сколько тюльпанов добавить?");
                int countT = sc.nextInt();
                sc.nextLine();

                List<Tulip> tulips = new ArrayList<>();

                for (int i = 0; i < countT; i++) {
                    System.out.println("Страна производителя:");
                    String country = sc.nextLine();

                    System.out.println("Срок хранения (дни):");
                    int shelf = sc.nextInt();

                    sc.nextLine();
                    System.out.println("Цвет:");
                    String color = sc.nextLine();

                    System.out.println("Цена:");
                    int price = sc.nextInt();
                    sc.nextLine();

                    tulips.add(new Tulip(country, shelf, color, price));
                }

                System.out.println(tulipService.addFlowers(tulips));
                break;

            case 14:
                System.out.println("Все тюльпаны: " + tulipService.getAllFlowers());
                break;

            case 15:
                System.out.println("Европейские тюльпаны: " + tulipService.getFromEurope());
                break;

            case 16:
                System.out.println("Самый дешёвый тюльпан: " + tulipService.getCheapestTulip());
                break;


            case 0:
                System.out.println("Выход из программы...");
                return;

            default:
                System.out.println("Неверный выбор!");
        }
    }
}







