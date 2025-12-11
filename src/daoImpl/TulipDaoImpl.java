package daoImpl;

import dao.TulipDao;
import database.Database;
import models.Tulip;

import java.util.*;

public class TulipDaoImpl implements TulipDao {
    private final List<String> europe = Arrays.asList(
            "Netherlands", "Germany", "France", "Italy", "Belgium", "Spain", "Poland", "Austria"
    );
    @Override
    public String addFlowers(List<Tulip> t) {
        Database.tulips.addAll(t);
        return "Tulips added!";
    }

    @Override
    public List<Tulip> getAllFlowers() {
        return Database.tulips;
    }

    @Override
    public List<Tulip> getFlowersFinByColor(String color) {
        List<Tulip> result = new ArrayList<>();
        for (Tulip t : Database.tulips) {
            if (t.getColour().equalsIgnoreCase(color)) {
                result.add(t);
            }
        }
        return result;
    }

    @Override
    public Map<String, List<Tulip>> groupingFlowersByColor() {
        Map<String, List<Tulip>> map = new HashMap<>();

        for (Tulip t : Database.tulips) {
            String col = t.getColour();

            // создаём новую категорию, если её ещё нет
            if (!map.containsKey(col)) {
                map.put(col, new ArrayList<>());
            }

            // добавляем туда тюльпан
            map.get(col).add(t);
        }

        return map;
    }

    @Override
    public int getSumAllFlowers() {
        int sum = 0;
        for (Tulip t : Database.tulips) {
            sum += t.getPrice();
        }
        return sum;
    }

    @Override
    public List<Tulip> getAllFlowersSortByPrice(String ascendingOrDescending) {
        List<Tulip> sorted = new ArrayList<>(Database.tulips);

        if (ascendingOrDescending.equalsIgnoreCase("asc")) {
            // сортировка по возрастанию
            for (int i = 0; i < sorted.size(); i++) {
                for (int j = i + 1; j < sorted.size(); j++) {
                    if (sorted.get(i).getPrice() > sorted.get(j).getPrice()) {
                        Tulip temp = sorted.get(i);
                        sorted.set(i, sorted.get(j));
                        sorted.set(j, temp);
                    }
                }
            }
        } else {
            // сортировка по убыванию
            for (int i = 0; i < sorted.size(); i++) {
                for (int j = i + 1; j < sorted.size(); j++) {
                    if (sorted.get(i).getPrice() < sorted.get(j).getPrice()) {
                        Tulip temp = sorted.get(i);
                        sorted.set(i, sorted.get(j));
                        sorted.set(j, temp);
                    }
                }
            }
        }

        return sorted;
    }

    @Override
    public List<Tulip> getFromEurope() {
        List<Tulip> result = new ArrayList<>();

        for (Tulip t : Database.tulips) {
            if (europe.contains(t.getManufacturerCountry())) {
                result.add(t);
            }
        }

        return result;
    }

    @Override
    public Tulip getCheapestTulip() {
        if (Database.tulips.isEmpty()) {
            return null;
        }

        Tulip min = Database.tulips.get(0);

        for (Tulip t : Database.tulips) {
            if (t.getPrice() < min.getPrice()) {
                min = t;
            }
        }

        return min;
    }
}
