
package utility;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class CucumberReport {

    public static void generateReport() {

        File reportOutputDirectory =
                new File("target/cucumber-reports");

        List<String> jsonFiles = Collections.singletonList("target/cucumber-reports/cucumber.json");
        Configuration configuration =new Configuration(reportOutputDirectory,"Project Name");

        ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, configuration);
        reportBuilder.generateReports();

        System.out.println("Report generated at: "+ reportOutputDirectory.getAbsolutePath());
    }
}