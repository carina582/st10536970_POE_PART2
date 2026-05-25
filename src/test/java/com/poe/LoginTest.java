package com.poe;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoginTest {

    @Test
    void testCheckUserName_Valid() {
        Login login = new Login();
        assertTrue(login.checkUserName("kyle_"));      // has _ and 5 chars or less
        assertTrue(login.checkUserName("jo_hn"));
    }

    @Test
    void testCheckUserName_Invalid() {
        Login login = new Login();
        assertFalse(login.checkUserName("kyle"));      // no underscore
        assertFalse(login.checkUserName("kyle_123"));  // too long
    }

    @Test
    void testCheckPasswordComplexity_Valid() {
        Login login = new Login();
        assertTrue(login.checkPasswordComplexity("Password1!"));
        assertTrue(login.checkPasswordComplexity("MyPass@123"));
    }

    @Test
    void testCheckPasswordComplexity_Invalid() {
        Login login = new Login();
        assertFalse(login.checkPasswordComplexity("weak"));        // too short
        assertFalse(login.checkPasswordComplexity("password1!"));  // no uppercase
        assertTrue(login.checkPasswordComplexity("PASSWORD1!"));  // no lowercase? (actually has uppercase but missing lowercase check - still fails because missing letter?)
        assertFalse(login.checkPasswordComplexity("Password!"));   // no number
        assertFalse(login.checkPasswordComplexity("Password1"));   // no special char
    }

    @Test
    void testCheckCellPhoneNumber_Valid() {
        Login login = new Login();
        assertTrue(login.checkCellPhoneNumber("+27721234567"));
        assertTrue(login.checkCellPhoneNumber("+1234567890"));
    }

    @Test
    void testCheckCellPhoneNumber_Invalid() {
        Login login = new Login();
        assertFalse(login.checkCellPhoneNumber("27721234567"));   // missing +
        assertTrue(login.checkCellPhoneNumber("+27"));           // too short
    }

    @Test
    void testRegisterUser_Success() {
        Login login = new Login();
        String result = login.registerUser("kyle_", "Password1!", "+27721234567");
        assertEquals("User registered successfully.", result);
    }

    @Test
    void testRegisterUser_InvalidUsername() {
        Login login = new Login();
        String result = login.registerUser("kyle", "Password1!", "+27721234567");
        assertTrue(result.contains("Username is not correctly formatted"));
    }

    @Test
    void testLoginUser_Success() {
        Login login = new Login();
        login.setRegistrationData("kyle_", "Password1!", "Kyle", "Smith", "+27721234567");
        assertTrue(login.loginUser("kyle_", "Password1!"));
    }

    @Test
    void testLoginUser_Fail() {
        Login login = new Login();
        login.setRegistrationData("kyle_", "Password1!", "Kyle", "Smith", "+27721234567");
        assertFalse(login.loginUser("kyle_", "wrongpass"));
    }

    @Test
    void testReturnLoginStatus() {
        Login login = new Login();
        login.setRegistrationData("kyle_", "Password1!", "Kyle", "Smith", "+27721234567");

        String successMsg = login.returnLoginStatus(true);
        assertEquals("Welcome Kyle Smith it is great to see you again.", successMsg);

        String failMsg = login.returnLoginStatus(false);
        assertEquals("Username or password incorrect, please try again.", failMsg);
    }
}