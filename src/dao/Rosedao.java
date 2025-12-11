package dao;

import models.Rose;

import java.util.ArrayList;
import java.util.List;

public interface Rosedao extends FlowerDao<Rose>{
    List<Rose> getByCountry(String country);
    double getAveragePrice();
    //ortocho baasyn chygarat

}
