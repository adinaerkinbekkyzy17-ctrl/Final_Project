package ServiceImpl;

import dao.Rosedao;
import daoImpl.RoseDaoImpl;
import models.Rose;
import service.RoseService;

import java.util.List;
import java.util.Map;

public class RoseServiceImpl implements RoseService {
    private Rosedao roseDao = new RoseDaoImpl();

    @Override
    public String addFlowers(List<Rose> flowers) {
        return roseDao.addFlowers(flowers);
    }

    @Override
    public List<Rose> getAllFlowers() {
        return roseDao.getAllFlowers();
    }

    @Override
    public List<Rose> getFlowersFinByColor(String color) {
        return roseDao.getFlowersFinByColor(color);
    }

    @Override
    public Map<String, List<Rose>> groupingFlowersByColor() {
        return roseDao.groupingFlowersByColor();
    }

    @Override
    public int getSumAllFlowers() {
        return roseDao.getSumAllFlowers();
    }

    @Override
    public List<Rose> getAllFlowersSortByPrice(String ascendingOrDescending) {
        return roseDao.getAllFlowersSortByPrice(ascendingOrDescending);
    }

    @Override
    public List<Rose> getByCountry(String country) {
        return roseDao.getByCountry(country);
    }

    @Override
    public double getAveragePrice() {
        return roseDao.getAveragePrice();
    }
}


