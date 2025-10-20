package com.ndc.tests;

import com.ndc.automation.base.BaseTest;
import com.ndc.automation.pages.*;
import com.ndc.automation.utils.ConfigReader;

public class RunAutomation extends BaseTest {

    public static void main(String[] args) throws Exception {
        RunAutomation test = new RunAutomation();
        test.run();
    }

    public void run() throws Exception {
        setUp();

        ConfigReader config = new ConfigReader();
        String zohoEmail = config.get("zoho.email");
        String zohoPassword = config.get("zoho.password");
        String ndcEmail = config.get("ndc.email");
        String ndcPassword = config.get("ndc.password");
        String targetEmail = config.get("target.email");

        ZohoLoginPage zohoLogin = new ZohoLoginPage(driver);
        zohoLogin.login(zohoEmail, zohoPassword);

        ZohoDataPage zohoData = new ZohoDataPage(driver);
        String extractedData = zohoData.extractData(targetEmail);

        NDCLoginPage ndcLogin = new NDCLoginPage(driver);
        ndcLogin.login(ndcEmail, ndcPassword);

        NDCFormPage ndcForm = new NDCFormPage(driver);
        ndcForm.fillForm(extractedData);

        tearDown();
    }
}
