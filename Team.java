public class Team {
    private String name;
    private String constructor;

    public Team(String name, String constructor) {
        this.name = name;
        this.constructor = constructor;
    }

    public String getName() {
        return name;
    }
    public String getConstructor() {
        return constructor;
    }
}