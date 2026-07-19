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


package testmbeans;

/**
 * Interface MicrowaveOven
 * MicrowaveOven Description
 * @author kedarm
 */
public interface MicrowaveOven
{
   /**
    * Get Color of the oven
    */
    public String getColor();

   /**
    * Get Number of functions in the oven
    */
    public int getNoFunctions();

   /**
    * Get Make of the oven
    */
    public String getMake();

   /**
    * Get How long it should be heated in seconds
    */
    public int getTimer();

   /**
    * Set How long it should be heated in seconds
    */
    public void setTimer(int value);

   /**
    * Get NewAttribute4 Description
    */
    public boolean getState();

   /**
    * Starts the Oven
    *
    */
    public void start();

   /**
    * Stops the Oven
    *
    */
    public void stop();

}
