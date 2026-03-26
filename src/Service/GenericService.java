package Service;

public interface GenericService <T> {
    String add(Long  hospitalId, T t);
    String updateById(Long id, T t);
    void removeById(Long id);
}
