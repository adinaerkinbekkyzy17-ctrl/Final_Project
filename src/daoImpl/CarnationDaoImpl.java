package daoImpl;

import dao.CarnationDao;
import database.Database;
import models.Carnation;
import models.Flower;
import models.Rose;

import java.util.*;

public class CarnationDaoImpl implements CarnationDao {
    @Override
    public String addFlowers(List<Carnation> t) {
        Database.carnations.addAll(t);
        return "Carnations added!";
    }

    @Override
    public List<Carnation> getAllFlowers() {
        return Database.carnations;
    }

    @Override
    public List<Carnation> getFlowersFinByColor(String color) {
         List<Carnation> result = new ArrayList<>();
        for (Carnation c : Database.carnations) {
            if (c.getColour().equalsIgnoreCase(color)) {
                result.add(c);
            }
        }
        return result;
    }

    @Override
    public Map<String, List<Carnation>> groupingFlowersByColor() {
        Map<String, List<Carnation>> map = new HashMap<>();

        for (Carnation c : Database.carnations) {
            String col = c.getColour();

            if (!map.containsKey(col)) {
                map.put(col, new ArrayList<>());
            }
            map.get(col).add(c);
        }
        return map;
    }

    @Override
    public int getSumAllFlowers() {
        int sum = 0;
        for (Carnation c : Database.carnations) {
            sum += c.getPrice();
        }
        return sum;
    }

    @Override
    public List<Carnation> getAllFlowersSortByPrice(String ascendingOrDescending) {
        List<Carnation> sorted = new ArrayList<>(Database.carnations);

        if (ascendingOrDescending.equalsIgnoreCase("asc")) {
            for (int i = 0; i < sorted.size(); i++) {
                for (int j = i + 1; j < sorted.size(); j++) {
                    if (sorted.get(i).getPrice() > sorted.get(j).getPrice()) {
                        Carnation tmp = sorted.get(i);
                        sorted.set(i, sorted.get(j));
                        sorted.set(j, tmp);
                    }
                }
            }
        } else {
            for (int i = 0; i < sorted.size(); i++) {
                for (int j = i + 1; j < sorted.size(); j++) {
                    if (sorted.get(i).getPrice() < sorted.get(j).getPrice()) {
                        Carnation tmp = sorted.get(i);
                        sorted.set(i, sorted.get(j));
                        sorted.set(j, tmp);
                    }
                }
            }
        }
        return sorted;
    }

    @Override
    public List<Carnation> getByShelfLifeMoreThan(int days) {
        List<Carnation> result = new ArrayList<>();
        for (Carnation c : Database.carnations) {
            if (c.getShelfLifeInDays() > days) {
                result.add(c);
            }
        }
        return result;
    }

    @Override
    public boolean hasRedCarninations() {
        for (Carnation c : Database.carnations) {
            if (c.getColour().equalsIgnoreCase("red")) {
                return true;
            }
        }
        return false;
    }
    }

