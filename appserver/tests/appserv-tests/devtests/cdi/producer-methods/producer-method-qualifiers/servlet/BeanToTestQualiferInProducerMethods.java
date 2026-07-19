/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * bing.li                            2026-07-17                              Initial version
 *
 */


import javax.enterprise.inject.Produces;
import javax.inject.Named;

@Named
public class BeanToTestQualiferInProducerMethods {

    private static final boolean lesserThanHundred = true;
    //choose a number lesser than hundred

    @Produces
    int getRandomInt(
            @RandomGreaterThanHundred int greater,
            @RandomLessThanOrEqualToHundred int lesser) {
        if (lesserThanHundred) {
            return lesser;
        } else {
            return greater;
        }
    }
}
