package utilities;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class readPropertyFile {
    public static void main(String[] args) throws IOException {

        FileReader fr = new FileReader("C:\\Users\\a\\IdeaProjects\\Maven_Framework_4\\src\\test\\resources\\configFiles\\config.properties");

        Properties prop = new Properties();

        prop.load(fr);

        System.out.println(prop.getProperty("browser"));
        System.out.println(prop.getProperty("url"));
    }
}
