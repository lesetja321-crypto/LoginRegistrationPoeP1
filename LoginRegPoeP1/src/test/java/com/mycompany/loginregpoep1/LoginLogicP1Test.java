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
public class LoginLogicP1Test {

    public LoginLogicP1Test() {
    }

    /**
     * Test of checkUserName method, of class LoginLogicP1.
     */
    @Test
    public void testCheckUserNameTrue() {
        System.out.println("checkUserName");
        String username = "kyl_1";
        LoginLogicP1 instance = new LoginLogicP1("", "", "", "", "");
        boolean expResult = true;
        boolean result = instance.checkUserName(username);
        assertEquals(expResult, result);
    }

    @Test
    public void testCheckUserNameFalse() {
        System.out.println("checkUserName");
        String username = "kyle!!!!!!!!!!!!!!!!!";
        LoginLogicP1 instance = new LoginLogicP1("", "", "", "", "");
        boolean expResult = false;
        boolean result = instance.checkUserName(username);
        assertEquals(expResult, result);
    }

    /**
     * Test of checkPasswordComplexity method, of class LoginLogicP1.
     */
    @Test // True
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        String password = "Ch&&sec@ke99!";
        LoginLogicP1 instance = new LoginLogicP1("", "", "", "", "");
        boolean expResult = true;
        boolean result = instance.checkPasswordComplexity(password);
        assertEquals(expResult, result);
    }

    @Test //False
    public void testCheckPasswordComplexityfalse() {
        System.out.println("checkPasswordComplexity");
        String password = "password";
        LoginLogicP1 instance = new LoginLogicP1("", "", "", "", "");
        boolean expResult = false;
        boolean result = instance.checkPasswordComplexity(password);
        assertEquals(expResult, result);

    }

    /**
     * Test of checkCellPhoneNumbers method, of class LoginLogicP1.
     */
    @Test
    public void testCheckCellPhoneNumbers() {
        System.out.println("checkCellPhoneNumbers");
        String phoneNumbers = "+27838968976";
        LoginLogicP1 instance = new LoginLogicP1("", "", "", "", "");
        boolean expResult = true;
        boolean result = instance.checkCellPhoneNumbers(phoneNumbers);
        assertEquals(expResult, result);

    }
    @Test
  public void testCheckCellPhoneNumbersFalse() {
        System.out.println("checkCellPhoneNumbers");
        String phoneNumbers = "08966553";
        LoginLogicP1 instance = new LoginLogicP1("", "", "", "", "");
        boolean expResult = false;
        boolean result = instance.checkCellPhoneNumbers(phoneNumbers);
        assertEquals(expResult, result);
    /**
     * Test of loginUser method, of class LoginLogicP1.
     */}
  
    @Test
    public void testLoginUser() {
        System.out.println("loginUser");
        String username = "kyl_1";
        String password = "Ch&&sec@ke99";
        LoginLogicP1 instance = new LoginLogicP1("", "", "", "", "");
        boolean expResult = true;
        boolean result = instance.loginUser(username, password);
        assertEquals(expResult, result);

    }
public void testLoginUserFalse() {
        System.out.println("loginUser");
        String username = "kyl!!!";
        String password = "L-EEEK";
        LoginLogicP1 instance = new LoginLogicP1("", "", "", "", "");
        boolean expResult = false;
        boolean result = instance.loginUser(username, password);
        assertEquals(expResult, result);
}
    /**
     * Test of returnLoginStatus method, of class LoginLogicP1.
     */
    @Test
    public void testReturnLoginStatus_5args() {
        System.out.println("returnLoginStatus");
        String username = "L_eet";
        String password = "Lesetj@7";
        String Username = "Set_j";
        String Password = "Teff@321";
        String PhoneNumber = "+27740106139";
        LoginLogicP1 instance = new LoginLogicP1("", "", "", "", "");
        boolean expResult = true;
        String result = instance.returnLoginStatus(username, password, Username, Password, PhoneNumber);
        assertEquals(expResult, result);

    }
    public void testReturnLoginStatus_5argsFalse() {
        System.out.println("returnLoginStatus");
        String username = "Leet";
        String password = "Lesetj7";
        String Username = "Setj";
        String Password = "Teff321";
        String PhoneNumber = "0740106139";
        LoginLogicP1 instance = new LoginLogicP1("", "", "", "", "");
        boolean expResult = false;
        String result = instance.returnLoginStatus(username, password, Username, Password, PhoneNumber);
        assertEquals(expResult, result);
    }
    /**
     * Test of returnLoginStatus method, of class LoginLogicP1.
     */
    @Test
    public void testReturnLoginStatus_String_String() {
        System.out.println("returnLoginStatus");
        String username = "";
        String password = "";
        LoginLogicP1 instance = null;
        String expResult = "";
        String result = instance.returnLoginStatus(username, password);
        assertEquals(expResult, result);

    }

    /**
     * Test of registerUser method, of class LoginLogicP1.
     */
    @Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        String username = "";
        String password = "";
        LoginLogicP1 instance = null;
        String expResult = "";
        String result = instance.registerUser(username, password);
        assertEquals(expResult, result);

    }

    /**
     * Test of registered method, of class LoginLogicP1.
     */
    @Test
    public void testRegistered() {
        System.out.println("registered");
        LoginLogicP1 instance = null;
        boolean expResult = false;
        boolean result = instance.registered();
        assertEquals(expResult, result);

    }

}
