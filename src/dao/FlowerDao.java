package dao;

import models.Flower;

import java.util.List;
import java.util.Map;

public interface FlowerDao <T> {
    String addFlowers(List<T> t);
    List<T> getAllFlowers();
    List<T> getFlowersFinByColor(String color);
    Map<String, List<T>> groupingFlowersByColor();
    int getSumAllFlowers();
    List<T> getAllFlowersSortByPrice(String ascendingOrDescending);


}
