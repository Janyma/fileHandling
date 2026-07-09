public class Main {
    public static void main(String[] args) {
        IRepository<Group> groupRepository = new GroupRepository("db.file");
        groupRepository.Add(new Group(1, "Sept 2025", 25));
        groupRepository.Add(new Group(2, "March 2025", 24));
        for (Group group : groupRepository.getAll()) {
            System.out.println(group.getId() + " " + group.getName() + " " + group.getAverageAge());
        }

    }
}
