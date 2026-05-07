package org.apidemo.utils;

import org.apidemo.models.testdata.CreateUserScenario;
import org.apidemo.models.testdata.DeleteUserScenario;
import org.apidemo.models.testdata.GetUserScenario;
import org.apidemo.models.testdata.LoginScenario;
import org.apidemo.models.testdata.MockUserScenario;
import org.apidemo.models.testdata.UpdateUserScenario;
import org.testng.annotations.DataProvider;

public final class TestDataProviders {

    private TestDataProviders() {
    }

    @DataProvider(name = "loginSuccessData")
    public static Object[][] loginSuccessData() {
        return TestDataLoader.toDataProvider(
                TestDataLoader.loadArray("testdata/auth/login-success.json", LoginScenario[].class)
        );
    }

    @DataProvider(name = "loginNegativeData")
    public static Object[][] loginNegativeData() {
        return TestDataLoader.toDataProvider(
                TestDataLoader.loadArray("testdata/auth/login-negative.json", LoginScenario[].class)
        );
    }

    @DataProvider(name = "createUserData")
    public static Object[][] createUserData() {
        return TestDataLoader.toDataProvider(
                TestDataLoader.loadArray("testdata/users/create-user.json", CreateUserScenario[].class)
        );
    }

    @DataProvider(name = "getUserData")
    public static Object[][] getUserData() {
        return TestDataLoader.toDataProvider(
                TestDataLoader.loadArray("testdata/users/get-user.json", GetUserScenario[].class)
        );
    }

    @DataProvider(name = "getMissingUserData")
    public static Object[][] getMissingUserData() {
        return TestDataLoader.toDataProvider(
                TestDataLoader.loadArray("testdata/users/get-missing-user.json", GetUserScenario[].class)
        );
    }

    @DataProvider(name = "deleteUserData")
    public static Object[][] deleteUserData() {
        return TestDataLoader.toDataProvider(
                TestDataLoader.loadArray("testdata/users/delete-user.json", DeleteUserScenario[].class)
        );
    }

    @DataProvider(name = "putUserData")
    public static Object[][] putUserData() {
        return TestDataLoader.toDataProvider(
                TestDataLoader.loadArray("testdata/users/update-user-put.json", UpdateUserScenario[].class)
        );
    }

    @DataProvider(name = "patchUserData")
    public static Object[][] patchUserData() {
        return TestDataLoader.toDataProvider(
                TestDataLoader.loadArray("testdata/users/update-user-patch.json", UpdateUserScenario[].class)
        );
    }

    @DataProvider(name = "mockGetUserData")
    public static Object[][] mockGetUserData() {
        return TestDataLoader.toDataProvider(
                TestDataLoader.loadArray("testdata/mock/users/mock-get-user.json", MockUserScenario[].class)
        );
    }

    @DataProvider(name = "mockCreateUserData")
    public static Object[][] mockCreateUserData() {
        return TestDataLoader.toDataProvider(
                TestDataLoader.loadArray("testdata/mock/users/mock-create-user.json", MockUserScenario[].class)
        );
    }

    @DataProvider(name = "mockErrorData")
    public static Object[][] mockErrorData() {
        return TestDataLoader.toDataProvider(
                TestDataLoader.loadArray("testdata/mock/users/mock-error.json", MockUserScenario[].class)
        );
    }
}
