import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class GroupRepository implements IRepository<Group> {
    private final String FILENAME;

    public GroupRepository(String filename) {
        this.FILENAME = filename;
        createFileIfNotExists();
    }

    private void createFileIfNotExists() {
        File file = new File(FILENAME);
        if (!file.exists()) {
            try {
                if (file.createNewFile()) {
                    System.out.println("File created: " + file.getName());
                } else {
                    System.out.println("File already exists");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
//deserialisation
//bytes->object
    @Override
    public List<Group> getAll() {
        List<Group> groups = new ArrayList<>();
        File file = new File(FILENAME);
        if (file.length() == 0) {
            return groups;
        }
        try(ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(FILENAME))) {
            groups = (List<Group>) objectInputStream.readObject();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return groups;
    }

    @Override
    public Group GetById(int id) {
        List<Group> groups = getAll();
        for (Group group : groups) {
            if (group.getId() == id) {
                return group;
            }
        }
        return null;
    }

    @Override
    public void Update(Group entity) {
        List<Group> groups = getAll();
        for(int i = 0; i < groups.size(); i++) {
            if (groups.get(i).getId() == entity.getId()) {
                groups.set(i, entity);
                break;
            }
        }

        SaveChanges(groups);
    }

    @Override
    public void Remove(int id) {
        List<Group> groups = getAll();
        groups.removeIf(group -> group.getId() == id);
      }

    @Override
    public void Add(Group entity) {
        List<Group> groups = getAll();
        groups.add(entity);
        SaveChanges(groups);
     }
//you put your List<Group> into file
//int he files the objects (LIST<Group>) is in bytes
    private void SaveChanges(List<Group> groups) {
        try(ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(FILENAME))) {
            objectOutputStream.writeObject(groups);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}