package service;

import models.Rose;

import java.util.List;

public interface RoseService extends FlowerService<Rose>{
    List<Rose> getByCountry(String country);
    double getAveragePrice();
    //ortocho baasyn chygarat

}
