package daoImpl;

import dao.FlowerDao;
import dao.Rosedao;
import database.Database;
import models.Rose;

import java.util.*;

public class RoseDaoImpl implements Rosedao {

    @Override
    public String addFlowers(List<Rose> t) {
        Database.roses.addAll(t);
        return "Roses added!";
    }

    @Override
    public List<Rose> getAllFlowers() {
        return Database.roses;
    }

    @Override
    public List<Rose> getFlowersFinByColor(String color) {
        List<Rose> result = new ArrayList<>();
        for (Rose r : Database.roses) {
            if (r.getColour().equalsIgnoreCase(color)) {
                result.add(r);
            }
        }
        return result;
    }

    @Override
    public Map<String, List<Rose>> groupingFlowersByColor() {
        Map<String, List<Rose>> map = new HashMap<>();

        for (Rose r : Database.roses) {
            String col = r.getColour();

            if (!map.containsKey(col)) {
                map.put(col, new ArrayList<>());
            }
            map.get(col).add(r);
        }
        return map;
    }

    @Override
    public int getSumAllFlowers() {
        int sum = 0;
        for (Rose r : Database.roses) {
            sum += r.getPrice();
        }
        return sum;
    }

    @Override
    public List<Rose> getAllFlowersSortByPrice(String ascendingOrDescending) {
        List<Rose> sorted = new ArrayList<>(Database.roses);

        if (ascendingOrDescending.equalsIgnoreCase("asc")) {
            for (int i = 0; i < sorted.size(); i++) {
                for (int j = i + 1; j < sorted.size(); j++) {
                    if (sorted.get(i).getPrice() > sorted.get(j).getPrice()) {
                        Rose tmp = sorted.get(i);
                        sorted.set(i, sorted.get(j));
                        sorted.set(j, tmp);
                    }
                }
            }
        } else {
            for (int i = 0; i < sorted.size(); i++) {
                for (int j = i + 1; j < sorted.size(); j++) {
                    if (sorted.get(i).getPrice() < sorted.get(j).getPrice()) {
                        Rose tmp = sorted.get(i);
                        sorted.set(i, sorted.get(j));
                        sorted.set(j, tmp);
                    }
                }
            }
        }

        return sorted;
    }


    @Override
    public List<Rose> getByCountry(String country) {
        List<Rose> result = new ArrayList<>();

        for (Rose r : Database.roses) {
            if (r.getManufacturerCountry().equalsIgnoreCase(country)) {
                result.add(r);
            }
        }

        return result;
    }

    @Override
    public double getAveragePrice() {
        if (Database.roses.isEmpty()) {
            return 0;
        }

        int sum = 0;
        for (Rose r : Database.roses) {
            sum += r.getPrice();
        }
        return 0;
    }
}
