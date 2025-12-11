package ServiceImpl;

import dao.CarnationDao;
import daoImpl.CarnationDaoImpl;
import models.Carnation;
import service.CarnationService;

import java.util.List;
import java.util.Map;

public class CarnationServiceImpl implements CarnationService {
    private CarnationDao carnationDao = new CarnationDaoImpl();

    @Override
    public String addFlowers(List<Carnation> flowers) {
        return carnationDao.addFlowers(flowers);
    }

    @Override
    public List<Carnation> getAllFlowers() {
        return carnationDao.getAllFlowers();
    }

    @Override
    public List<Carnation> getFlowersFinByColor(String color) {
        return carnationDao.getFlowersFinByColor(color);
    }

    @Override
    public Map<String, List<Carnation>> groupingFlowersByColor() {
        return carnationDao.groupingFlowersByColor();
    }

    @Override
    public int getSumAllFlowers() {
        return carnationDao.getSumAllFlowers();
    }

    @Override
    public List<Carnation> getAllFlowersSortByPrice(String ascendingOrDescending) {
        return carnationDao.getAllFlowersSortByPrice(ascendingOrDescending);
    }

    @Override
    public List<Carnation> getByShelfLifeMoreThan(int days) {
        return carnationDao.getByShelfLifeMoreThan(days);
    }

    @Override
    public boolean hasRedCarninations() {
        return carnationDao.hasRedCarninations();
    }


}
