import java.nio.file.Files;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.util.Random;

// Taken from https://github.com/PaperMC/Velocity/blob/4bc3f00424380da339dae3be346c0b84f0fbd1c3/proxy/src/main/java/com/velocitypowered/proxy/config/VelocityConfiguration.java#L489
public class GenerateSecret {
    public static String generateRandomString(int length) {
        final String chars = "AaBbCcDdEeFfGgHhIiJjKkLlMmNnOoPpQqRrSsTtUuVvWwXxYyZz1234567890";
        final StringBuilder builder = new StringBuilder();
        final Random rnd = new SecureRandom();
        for (int i = 0; i < length; i++) {
          builder.append(chars.charAt(rnd.nextInt(chars.length())));
        }
        return builder.toString();
    }

    public static void main (String[] args) throws Exception {
	final Path dataDirectory = Path.of("data");
	if (Files.notExists(dataDirectory)) {
            Files.createDirectory(dataDirectory);
        }

        final Path path = Path.of("data/forwarding.secret");
        if (Files.notExists(path)) {
          Files.writeString(path, generateRandomString(12));
        }
    }
}