package report;

import house.House;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ReportGenerator {
    private House house;

    public ReportGenerator(House house) {
        this.house = house;
    }

    public static void saveReport(String reportText, String filename) {
        Path path = Paths.get(filename);
        try {
            Files.write(path, reportText.getBytes());
            System.out.println("Report uložen do: " + path.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("Chyba při ukládání reportu: " + e.getMessage());
        }
    }

    public void generateHouseConfigurationReport(){
        HouseConfigurationReportVisitor reportVisitor = new HouseConfigurationReportVisitor();
        house.accept(reportVisitor);
        String report = reportVisitor.getReport();
        saveReport(report, "HouseConfigurationReport.txt");
    }

    public void generateEventReport(){
        EventReportGenerator eventReportGenerator = new EventReportGenerator(house);
        String report = eventReportGenerator.getEventReport();
        saveReport(report, "EventReport.txt");
    }

    public void generateActivityAndUsageReport(){
        ActivityAndUsageVisitor reportVisitor = new ActivityAndUsageVisitor();
        house.accept(reportVisitor);
        String report = reportVisitor.getReport();
        saveReport(report, "ActivityAndUsageReport.txt");
    }

    public void generateConsumptionReport(){
        ConsumptionVisitor reportVisitor = new ConsumptionVisitor();
        house.accept(reportVisitor);
        String report = reportVisitor.getReport();
        saveReport(report, "ConsumptionReport.txt");
    }


}
