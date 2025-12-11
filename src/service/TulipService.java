package service;

import models.Tulip;

import java.util.List;

public interface TulipService extends FlowerService<Tulip>{
    //Европадан келген тюльпандарды чыгарат
    List<Tulip> getFromEurope();
    //Эң арзан тюльпанды табат.
    Tulip getCheapestTulip();

}
