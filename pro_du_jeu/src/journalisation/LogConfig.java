package journalisation;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.logging.*;

public class LogConfig
{
    private static final Logger logger = Logger.getLogger(LogConfig.class.getName());

    public static void init() 
    {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream("config.properties")) 
        {
            // 1. Charger le fichier de propriétés
            props.load(fis);
            
            String fileName = props.getProperty("log.filename", "default.log");
            Level level = Level.parse(props.getProperty("log.level", "INFO"));

            // 2. Configurer le Logger racine (Root Logger)
            Logger rootLogger = LogManager.getLogManager().getLogger("");
            rootLogger.setLevel(level);

            // 3. Ajouter un FileHandler pour écrire dans le fichier
            // le paramètre 'true' permet d'écrire à la suite du fichier (append)
            FileHandler fileHandler = new FileHandler(fileName, true);
            fileHandler.setFormatter(new SimpleFormatter()); // Format lisible
            fileHandler.setLevel(level);
            
            rootLogger.addHandler(fileHandler);

        } 
        catch (IOException e) 
        {
            System.err.println("Impossible de charger la config des logs : " + e.getMessage());
        }
    }
}