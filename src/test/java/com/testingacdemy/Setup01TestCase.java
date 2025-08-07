package com.testingacdemy;
/*
1. Setup - Open browser and Application
2. Login
3. Close
*/

import org.testng.annotations.Test;

public class Setup01TestCase {
    @Test
    void setup()
    {
        System.out.println("Opening browser");
    }

    @Test
    void login()
    {
        System.out.println("This is Login Test");
    }

    @Test
    void teardown()
    {
        System.out.println("Closing browser");
    }
}
