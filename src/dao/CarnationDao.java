package dao;

import models.Carnation;

import java.util.List;

public interface CarnationDao extends FlowerDao<Carnation> {
    //Сактоо мөөнөтү белгиленген күндөн узун болгон гвоздикаларды табат
    List<Carnation> getByShelfLifeMoreThan(int days);
    //Кызыл түстөгү гвоздика бар-жогун текшерет.
    boolean hasRedCarninations();
}

