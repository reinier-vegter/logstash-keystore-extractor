package LogstashKeystoreExtractor;

import org.logstash.secret.SecretIdentifier;
import org.logstash.secret.store.SecureConfig;
import org.logstash.secret.store.backend.JavaKeyStore;

import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collection;

public class Extractor {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Usage: java KeystoreExtractor <keystorepath> <keystorepassword (optional)>");
            return;
        }

        Path keyStoreFile = Paths.get(args[0]);
        SecureConfig config = new SecureConfig();
        config.add("keystore.file", keyStoreFile.toAbsolutePath().toString().toCharArray());

        if ( args.length >= 2)
            config.add("keystore.password", args[1].toCharArray());

        JavaKeyStore keyStore = new JavaKeyStore().load(config);

        Collection<SecretIdentifier> ids = keyStore.list();
        ids.forEach((id) -> {
            String alias = id.getKey();
            String secret = new String(keyStore.retrieveSecret(id), StandardCharsets.UTF_8);
            System.out.printf("%s, %s%n", alias, secret);
        });
    }
}
