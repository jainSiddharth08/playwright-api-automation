package org.apidemo.models.testdata;

public class BaseScenario {
    public String testName;
    public int expectedStatus;

    @Override
    public String toString() {
        return testName == null || testName.trim().isEmpty() ? super.toString() : testName;
    }
}
