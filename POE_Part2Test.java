package com.mycompany.poe_part2;

import org.junit.*;
import static org.junit.Assert.*;
import java.io.File;
import java.lang.reflect.Method;

public class POE_Part2Test {

    @BeforeClass
    public static void setUpClass() {
        System.out.println("Starting POE_Part2 Tests...");
    }

    @AfterClass
    public static void tearDownClass() {
        System.out.println("Finished all tests.");
    }

    @Before
    public void setUp() {
        System.out.println("Setting up test...");
    }

    @After
    public void tearDown() {
        System.out.println("Tear down after test.\n");
    }

    // ---------------------------
    // LOGIN TESTS
    // ---------------------------

    @Test
    public void testLoginSuccess() {
        System.out.println("Testing login with correct credentials...");
        boolean result = POE_Part2.login("admin", "password123");
        assertTrue("Expected login to succeed with valid credentials.", result);
    }

    @Test
    public void testLoginFailure() {
        System.out.println("Testing login with incorrect credentials...");
        boolean result = POE_Part2.login("wrongUser", "wrongPass");
        assertFalse("Expected login to fail with invalid credentials.", result);
    }

    // ---------------------------
    // SEND MESSAGE TEST
    // ---------------------------

    @Test
    public void testSendMessageDoesNotThrowError() {
        System.out.println("Testing sendMessage() executes without exception...");
        try {
            POE_Part2.sendMessage();
        } catch (Exception e) {
            fail("sendMessage() should not throw an exception. Error: " + e.getMessage());
        }
    }

    // ---------------------------
    // SAVE MESSAGES TO JSON TEST
    // ---------------------------

    @Test
    public void testSaveMessagesToJSONCreatesFile() {
        System.out.println("Testing saveMessagesToJSON()...");
        try {
            POE_Part2.saveMessagesToJSON();
            File jsonFile = new File("messages.json");
            assertTrue("messages.json file should be created after saving.", jsonFile.exists());
        } catch (Exception e) {
            fail("saveMessagesToJSON() should not throw an exception. Error: " + e.getMessage());
        }
    }

    // ---------------------------
    // SHOW RECENT MESSAGES TEST
    // ---------------------------

    @Test
    public void testShowRecentlySentMessagesDoesNotThrowError() {
        System.out.println("Testing showRecentlySentMessages()...");
        try {
            POE_Part2.showRecentlySentMessages();
        } catch (Exception e) {
            fail("showRecentlySentMessages() should not throw an exception. Error: " + e.getMessage());
        }
    }

    // ---------------------------
    // MAIN METHOD TEST
    // ---------------------------

    @Test
    public void testMainRunsWithoutErrors() {
        System.out.println("Testing main() method...");
        try {
            POE_Part2.main(null);
        } catch (Exception e) {
            fail("main() should run without throwing an exception. Error: " + e.getMessage());
        }}
   @Test
public void testCheckRecipient() {
    try {
        Method m = POE_Part2.class.getDeclaredMethod("CheckRecipient", String.class);
        m.setAccessible(true);

        // Valid input
        assertEquals("+27821234567", m.invoke(null, "+27821234567"));

        // Invalid input
        assertNull(m.invoke(null, "27821234567"));

    } catch (Exception e) {
        fail("Reflection call failed: " + e.getMessage());
    }
}

    /**
     * Test of main method, of class POE_Part2.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        POE_Part2.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of login method, of class POE_Part2.
     */
    @Test
    public void testLogin() {
        System.out.println("login");
        String administrator = "";
        String password = "";
        boolean expResult = false;
        boolean result = POE_Part2.login(administrator, password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of sendMessage method, of class POE_Part2.
     */
    @Test
    public void testSendMessage() {
        System.out.println("sendMessage");
        POE_Part2.sendMessage();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of saveMessagesToJSON method, of class POE_Part2.
     */
    @Test
    public void testSaveMessagesToJSON() {
        System.out.println("saveMessagesToJSON");
        POE_Part2.saveMessagesToJSON();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of showRecentlySentMessages method, of class POE_Part2.
     */
    @Test
    public void testShowRecentlySentMessages() {
        System.out.println("showRecentlySentMessages");
        POE_Part2.showRecentlySentMessages();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of createHash method, of class POE_Part2.
     */
    @Test
    public void testCreateHash() {
        System.out.println("createHash");
        int messageId = 0;
        int counter = 0;
        String msg = "";
        String expResult = "";
        String result = POE_Part2.createHash(messageId, counter, msg);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displaySenderAndRecipients method, of class POE_Part2.
     */
    @Test
    public void testDisplaySenderAndRecipients() {
        System.out.println("displaySenderAndRecipients");
        POE_Part2.displaySenderAndRecipients();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of DisplayLongestMessage method, of class POE_Part2.
     */
    @Test
    public void testDisplayLongestMessage() {
        System.out.println("DisplayLongestMessage");
        POE_Part2.DisplayLongestMessage();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of Search_Recipient method, of class POE_Part2.
     */
    @Test
    public void testSearch_Recipient() {
        System.out.println("Search_Recipient");
        POE_Part2.Search_Recipient();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of DeleteUsingHash method, of class POE_Part2.
     */
    @Test
    public void testDeleteUsingHash() {
        System.out.println("DeleteUsingHash");
        POE_Part2.DeleteUsingHash();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of ReportwithFullDetails method, of class POE_Part2.
     */
    @Test
    public void testReportwithFullDetails() {
        System.out.println("ReportwithFullDetails");
        POE_Part2.ReportwithFullDetails();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of search_MessagesID method, of class POE_Part2.
     */
    @Test
    public void testSearch_MessagesID() {
        System.out.println("search_MessagesID");
        POE_Part2.search_MessagesID();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
}


    
    

