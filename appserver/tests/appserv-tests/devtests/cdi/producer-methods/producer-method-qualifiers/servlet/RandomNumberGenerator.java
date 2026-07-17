/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.inject.Produces;
import javax.inject.Named;


@ApplicationScoped
public class RandomNumberGenerator {
    private static int lessThan100 = 99;
    private static int greaterThan100 = 101;

    //Generate a number less than or equal to hundred
    @Produces @Named @RandomLessThanOrEqualToHundred int getRandomNumber(){
        return lessThan100--;
    }
    
    //Generate a number greater than 100
    @Produces @Named @RandomGreaterThanHundred int getRandomNumberGreatherThanHundred(){
        return greaterThan100++;
    }
    
}
