package com.hybrid.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;

public class ExtentReportManager {
    private static ExtentReports extent;
    public static ExtentReports getInstance(){
        if(extent == null) {
          String reportDirPath=System.getProperty("users.dir")+"/reports";
            File reportDir=new File(reportDirPath);
            if (!reportDir.exists()) {
                reportDir.mkdirs();
            }
            String reportPath=reportDirPath+"/HybridExtentReport.html";
            ExtentSparkReporter spark=new ExtentSparkReporter(reportPath);
            spark.config().setDocumentTitle("Hybrid Automation Report");
            spark.config().setReportName("UI & API Regression Results");
            spark.config().setTheme(Theme.DARK);

            extent=new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Framework", "Hybrid (Selenium + Rest Assured)");
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        }
        return extent;
    }
}
