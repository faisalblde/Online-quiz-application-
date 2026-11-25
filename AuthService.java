
import java.io.*;

public class AuthService {

    private final String FILE_NAME = "users.txt";

    // Student Registration
    public boolean register(String username, String password) {

        try {
            File file = new File(FILE_NAME);

            if (file.exists()) {
                BufferedReader br =
                    new BufferedReader(new FileReader(file));

                String line;

                while ((line = br.readLine()) != null) {
                    String[] data = line.split("\\|", -1);

                    if (data.length == 2 &&
                        data[0].equals(username)) {
                        br.close();
                        return false;
                    }
                }

                br.close();
            }

            // Save student details
            FileWriter fw = new FileWriter(FILE_NAME, true);

            fw.write(username + "|" + password +
                     System.lineSeparator());

            fw.close();

            return true;

        } catch (IOException e) {
            System.out.println("Registration error: " +
                               e.getMessage());
            return false;
        }
    }

    // Student Login
    public boolean login(String username, String password) {

        try {
            BufferedReader br =
                new BufferedReader(new FileReader(FILE_NAME));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 2 &&
                    data[0].equals(username) &&
                    data[1].equals(password)) {

                    br.close();
                    return true;
                }
            }

            br.close();

        } catch (IOException e) {
            return false;
        }

        return false;
    }
}
