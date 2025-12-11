package dao;

import models.Tulip;

import java.util.List;

public interface TulipDao extends FlowerDao<Tulip>{
   //Европадан келген тюльпандарды чыгарат
    List<Tulip> getFromEurope();
    //Эң арзан тюльпанды табат.
    Tulip getCheapestTulip();

}
