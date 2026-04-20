public class AdoptionApp {
    public static void main(String[] args) {
        String[][] records = {
                {"Buddy", "3", "dog"},
                {"Whiskers", "5", "cat"},
                {"Carrot", "2", "rabbit"}
        };

        for (String[] oneRecord : records) {
            Animal a = AnimalFactory.createAnimal(
                    oneRecord[0], Integer.parseInt(oneRecord[1]), oneRecord[2]
            );
            System.out.println(a.describe());
        }
    }
}
