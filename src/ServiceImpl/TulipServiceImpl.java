package ServiceImpl;

import dao.TulipDao;
import daoImpl.TulipDaoImpl;
import models.Tulip;
import service.TulipService;

import java.util.List;
import java.util.Map;

public class TulipServiceImpl implements TulipService {

    private TulipDao tulipDao = new TulipDaoImpl();

    @Override
    public String addFlowers(List<Tulip> flowers) {
        return tulipDao.addFlowers(flowers);
    }

    @Override
    public List<Tulip> getAllFlowers() {
        return tulipDao.getAllFlowers();
    }

    @Override
    public List<Tulip> getFlowersFinByColor(String color) {
        return tulipDao.getFlowersFinByColor(color);
    }

    @Override
    public Map<String, List<Tulip>> groupingFlowersByColor() {
        return tulipDao.groupingFlowersByColor();
    }

    @Override
    public int getSumAllFlowers() {
        return tulipDao.getSumAllFlowers();
    }

    @Override
    public List<Tulip> getAllFlowersSortByPrice(String ascendingOrDescending) {
        return tulipDao.getAllFlowersSortByPrice(ascendingOrDescending);
    }

    @Override
    public List<Tulip> getFromEurope() {
        return tulipDao.getFromEurope();
    }

    @Override
    public Tulip getCheapestTulip() {
        return tulipDao.getCheapestTulip();
    }
}
