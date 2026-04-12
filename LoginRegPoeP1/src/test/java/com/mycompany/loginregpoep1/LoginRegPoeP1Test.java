/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.loginregpoep1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author William
 */
public class LoginRegPoeP1Test {
    
    public LoginRegPoeP1Test() {
    }
    
   // Tests foe checkUserName
    
    @Test
    public void testCheckUserName_ValidUsername_ReturnsTrue() {
        LoginLogicP1 logic = new LoginLogicP1("", "", "", "", "");
        boolean result = logic.checkUserName("kyl_1");
        assertTrue(result, "Username 'kyl_1' should be valid (contains _ and ≤5 chars)");
    }
    
    @Test
    public void testCheckUserName_InvalidUsername_ReturnsFalse() {
        LoginLogicP1 logic = new LoginLogicP1("", "", "", "", "");
        boolean result = logic.checkUserName("kyle!!!!!!!");
        assertFalse(result, "Username 'kyle!!!!!!!' should be invalid (no underscore)");
    }
    
    @Test
    public void testCheckUserName_TooLong_ReturnsFalse() {
        LoginLogicP1 logic = new LoginLogicP1("", "", "", "", "");
        boolean result = logic.checkUserName("kyl_123");
        assertFalse(result, "Username 'kyl_123' should be invalid (more than 5 chars)");
    }
    
    @Test
    public void testCheckUserName_NoUnderscore_ReturnsFalse() {
        LoginLogicP1 logic = new LoginLogicP1("", "", "", "", "");
        boolean result = logic.checkUserName("kyl1");
        assertFalse(result, "Username 'kyl1' should be invalid (no underscore)");
    }

    //Tests checkPasswordComplexity() 
    
    @Test
    public void testCheckPasswordComplexity_ValidPassword_ReturnsTrue() {
        LoginLogicP1 logic = new LoginLogicP1("", "", "", "", "");
        boolean result = logic.checkPasswordComplexity("Ch&&sec@ke99!");
        assertTrue(result, "Password 'Ch&&sec@ke99!' should be valid");
    }
    
    @Test
    public void testCheckPasswordComplexity_InvalidPassword_ReturnsFalse() {
        LoginLogicP1 logic = new LoginLogicP1("", "", "", "", "");
        boolean result = logic.checkPasswordComplexity("password");
        assertFalse(result, "Password 'password' should be invalid (no capital, number, or special)");
    }
    
    @Test
    public void testCheckPasswordComplexity_TooShort_ReturnsFalse() {
        LoginLogicP1 logic = new LoginLogicP1("", "", "", "", "");
        boolean result = logic.checkPasswordComplexity("Pas1!");
        assertFalse(result, "Password 'Pas1!' should be invalid (less than 8 chars)");
    }
    
    @Test
    public void testCheckPasswordComplexity_NoCapital_ReturnsFalse() {
        LoginLogicP1 logic = new LoginLogicP1("", "", "", "", "");
        boolean result = logic.checkPasswordComplexity("pass@1234");
        assertFalse(result, "Password 'pass@1234' should be invalid (no capital letter)");
    }
    
    @Test
    public void testCheckPasswordComplexity_NoNumber_ReturnsFalse() {
        LoginLogicP1 logic = new LoginLogicP1("", "", "", "", "");
        boolean result = logic.checkPasswordComplexity("Password@!");
        assertFalse(result, "Password 'Password@!' should be invalid (no number)");
    }
    
    @Test
    public void testCheckPasswordComplexity_NoSpecial_ReturnsFalse() {
        LoginLogicP1 logic = new LoginLogicP1("", "", "", "", "");
        boolean result = logic.checkPasswordComplexity("Password123");
        assertFalse(result, "Password 'Password123' should be invalid (no special character)");
    }

    //  tests checkCellPhoneNumbers()
    
    @Test
    public void testCheckCellPhoneNumbers_ValidNumber_ReturnsTrue() {
        LoginLogicP1 logic = new LoginLogicP1("", "", "", "", "");
        boolean result = logic.checkCellPhoneNumbers("+27838968976");
        assertTrue(result, "Phone number '+27838968976' should be valid");
    }
    
    @Test
    public void testCheckCellPhoneNumbers_InvalidNumber_ReturnsFalse() {
        LoginLogicP1 logic = new LoginLogicP1("", "", "", "", "");
        boolean result = logic.checkCellPhoneNumbers("08966553");
        assertFalse(result, "Phone number '08966553' should be invalid (no +27 code)");
    }
    
    @Test
    public void testCheckCellPhoneNumbers_NoCountryCode_ReturnsFalse() {
        LoginLogicP1 logic = new LoginLogicP1("", "", "", "", "");
        boolean result = logic.checkCellPhoneNumbers("0834567890");
        assertFalse(result, "Phone number '0834567890' should be invalid (no +27)");
    }
    
    @Test
    public void testCheckCellPhoneNumbers_WrongFormat_ReturnsFalse() {
        LoginLogicP1 logic = new LoginLogicP1("", "", "", "", "");
        boolean result = logic.checkCellPhoneNumbers("+2712345");
        assertFalse(result, "Phone number '+2712345' should be invalid (too short)");
    }

    //Test for registerUser()
    
    @Test
    public void testRegisterUser_ValidCredentials_ReturnsSuccessMessage() {
        LoginLogicP1 logic = new LoginLogicP1("Kyle", "Smith", "", "", "");
        String result = logic.registerUser("kyl_1", "Valid99!");
        assertEquals("The two above conditions have been met, and the user has been registered successfully", result);
    }
    
    @Test
    public void testRegisterUser_InvalidUsername_ReturnsErrorMessage() {
        LoginLogicP1 logic = new LoginLogicP1("Kyle", "Smith", "", "", "");
        String result = logic.registerUser("kyle!!!!!!!", "Valid99!");
        assertEquals("The username is incorrectly formatted or the password does not meet the complexity requirements", result);
    }
    
    @Test
    public void testRegisterUser_InvalidPassword_ReturnsErrorMessage() {
        LoginLogicP1 logic = new LoginLogicP1("Kyle", "Smith", "", "", "");
        String result = logic.registerUser("kyl_1", "password");
        assertEquals("The username is incorrectly formatted or the password does not meet the complexity requirements", result);
    }

    //Test for loginUser
    
    @Test
    public void testLoginUser_CorrectCredentials_ReturnsTrue() {
        LoginLogicP1 logic = new LoginLogicP1("Kyle", "Smith", "kyl_1", "Valid99!", "+27831234567");
        logic.registerUser("kyl_1", "Valid99!");
        boolean result = logic.loginUser("kyl_1", "Valid99!");
        assertTrue(result, "Login should succeed with correct credentials");
    }
    
    @Test
    public void testLoginUser_WrongPassword_ReturnsFalse() {
        LoginLogicP1 logic = new LoginLogicP1("Kyle", "Smith", "kyl_1", "Valid99!", "+27831234567");
        logic.registerUser("kyl_1", "Valid99!");
        boolean result = logic.loginUser("kyl_1", "WrongPass123!");
        assertFalse(result, "Login should fail with wrong password");
    }
    
    @Test
    public void testLoginUser_WrongUsername_ReturnsFalse() {
        LoginLogicP1 logic = new LoginLogicP1("Kyle", "Smith", "kyl_1", "Valid99!", "+27831234567");
        logic.registerUser("kyl_1", "Valid99!");
        boolean result = logic.loginUser("wrongUser", "Valid99!");
        assertFalse(result, "Login should fail with wrong username");
    }

    // Tests for returnLoginStatus() 
    
    @Test
    public void testReturnLoginStatus_SuccessfulLogin_ReturnsWelcomeMessage() {
        LoginLogicP1 logic = new LoginLogicP1("Kyle", "Smith", "kyl_1", "Valid99!", "+27831234567");
        logic.registerUser("kyl_1", "Valid99!");
        String result = logic.returnLoginStatus("kyl_1", "Valid99!");
        assertEquals("Welcome Kyle, Smith it is great to see you again.", result);
    }
    
    @Test
    public void testReturnLoginStatus_FailedLogin_ReturnsErrorMessage() {
        LoginLogicP1 logic = new LoginLogicP1("Kyle", "Smith", "kyl_1", "Valid99!", "+27831234567");
        logic.registerUser("kyl_1", "Valid99!");
        String result = logic.returnLoginStatus("wrong", "wrong");
        assertEquals("Username or password incorrect, please try again.", result);
    }

    // Test for setter and getter
    
    @Test
    public void testGettersAndSetters() {
        LoginLogicP1 logic = new LoginLogicP1("", "", "", "", "");
        
        // Test setters
        logic.setFirstname("John");
        logic.setLastname("Doe");
        logic.setUsername("j_ohn");
        logic.setPassword("Pass@123");
        logic.setPhoneNumber("+27741234567");
        logic.setRegistered(true);
        
        // Test getters
        assertEquals("John", logic.getFirstname());
        assertEquals("Doe", logic.getLastname());
        assertEquals("j_ohn", logic.getUsername());
        assertEquals("Pass@123", logic.getPassword());
        assertEquals("+27741234567", logic.getPhoneNumber());
        assertTrue(logic.isRegistered());
    }
    
    @Test
    public void testConstructorStoresValues() {
        LoginLogicP1 logic = new LoginLogicP1("Jane", "Smith", "j_ane", "Test@456", "+27839876543");
        
        assertEquals("Jane", logic.getFirstname());
        assertEquals("Smith", logic.getLastname());
        assertEquals("j_ane", logic.getUsername());
        assertEquals("Test@456", logic.getPassword());
        assertEquals("+27839876543", logic.getPhoneNumber());
    }
}
