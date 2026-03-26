package Dao;

public interface GenericDao <T> {
    String add(Long  hospitalId, T t);
    String updateById(Long id, T t);
    void removeById(Long id);
}
