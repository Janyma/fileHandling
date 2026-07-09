import java.util.List;
public interface IRepository<T> {
    List<T> getAll();
    T GetById(int id);
    void Update(T entity);
    void Remove(int id);
    void Add(T entity);
    
}