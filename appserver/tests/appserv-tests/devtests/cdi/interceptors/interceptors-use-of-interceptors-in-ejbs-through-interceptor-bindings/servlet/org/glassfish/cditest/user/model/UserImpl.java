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


/*
 * To change this template, choose Tools | Templates and open the template in
 * the editor.
 */

package com.astra.enterprise.cditest.user.model;

import com.astra.enterprise.cditest.user.api.model.Gender;
import com.astra.enterprise.cditest.user.api.model.User;

/**
 * <p>
 * Client-side implementation of {@link User}.
 * </p>
 * 
 * @author chaoslayer
 */
public class UserImpl implements User
{

    private static final long serialVersionUID = 1L;

    private Long id;
    private String lastName;
    private String firstName;
    private Gender gender;
    private String username;
    private String emailAddress;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    /**
     * <p>
     * Get the username used for login
     * </p>
     * 
     * @return the value of username
     */
    public String getUsername()
    {
        return username;
    }

    /**
     * <p>
     * Set the username
     * </p>
     * 
     * @param username
     *            new value of username
     */
    public void setUsername(String username)
    {
        this.username = username;
    }

    /**
     * <p>
     * Get the gender for the user
     * </p>
     * 
     * <p>
     * A gender is much better suited to our needs here as the pure biological
     * sex is.
     * </p>
     * 
     * @return the value of gender
     */
    public Gender getGender()
    {
        return gender;
    }

    /**
     * <p>
     * Set the gender for the user
     * </p>
     * 
     * <p>
     * A gender is much better suited to our needs here as the pure biological
     * sex is.
     * </p>
     * 
     * @param gender
     *            new value of gender
     */
    public void setGender(Gender gender)
    {
        this.gender = gender;
    }

    /**
     * Get the value of firstName
     * 
     * @return the value of firstName
     */
    public String getFirstName()
    {
        return firstName;
    }

    /**
     * Set the value of firstName
     * 
     * @param firstName
     *            new value of firstName
     */
    public void setFirstName(String firstName)
    {
        this.firstName = firstName;
    }

    /**
     * Get the value of lastName
     * 
     * @return the value of lastName
     */
    public String getLastName()
    {
        return lastName;
    }

    /**
     * Set the value of lastName
     * 
     * @param lastName
     *            new value of lastName
     */
    public void setLastName(String lastName)
    {
        this.lastName = lastName;
    }

    /**
     * Get the value of emailAddress
     * 
     * @return the value of emailAddress
     */
    public String getEmailAddress()
    {
        return emailAddress;
    }

    /**
     * Set the value of emailAddress
     * 
     * @param emailAddress
     *            new value of emailAddress
     */
    public void setEmailAddress(String emailAddress)
    {
        this.emailAddress = emailAddress;
    }

    /**
     * String representation of the object data
     * 
     * @return The object data as String
     */
    @Override
    public String toString()
    {
        return "UserImpl [id=" + id +
                ", emailAddress=" + emailAddress +
                ", firstName=" + firstName +
                ", gender=" + gender +
                ", lastName=" + lastName +
                ", username=" + username + "]";
    }

}
