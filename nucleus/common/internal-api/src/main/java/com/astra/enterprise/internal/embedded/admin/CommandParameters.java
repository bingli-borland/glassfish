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


package com.astra.enterprise.internal.embedded.admin;

import java.util.*;
import com.astra.enterprise.api.admin.ParameterMap;

/**
 * Command Parameters, needs to be refined...
 *
 * @author Jerome Dochez
 */
public class CommandParameters {

    private ParameterMap params = new ParameterMap();
    private List<String> operands = new ArrayList<String>();;

    /**
     * Sets the command primary (operand) parameter.
     * @param operand the command operand
     */
    public void setOperand(String operand) {
        operands.clear();
	operands.add(operand);
    }

    /**
     * Adds a command primary (operand) parameter.
     * @param operand the command operand
     */
    public void addOperand(String operand) {
	operands.add(operand);
    }

    /**
     * Get the first operand.
     */
    public String getOperand() {
        return operands.get(0);
    }

    /**
     * Get the operands.
     */
    public List<String> getOperands() {
	return new ArrayList<String>(operands);
    }

    /**
     * Sets a command option as the user would specify it using the
     * CLI command for instance
     *
     * @param optionName option name (without leading -- chars)
     * @param optionValue option value
     */
    public void setOption(String optionName, String optionValue) {
        params.set(optionName, optionValue);
    }

    /**
     * Adds a command option as the user would specify it using the
     * CLI command for instance
     *
     * @param optionName option name (without leading -- chars)
     * @param optionValue option value
     */
    public void addOption(String optionName, String optionValue) {
        params.add(optionName, optionValue);
    }

    public ParameterMap getOptions() {
        return new ParameterMap(params);
    }
}
