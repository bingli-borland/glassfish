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


package com.astra.enterprise.api.admin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;

/**
 * This holds the late status of the instance, the commands that are Queued up while the instance was starting
 * etc.
 *
 * @author Vijay Ramachandran
 */
public class InstanceState {
    public enum StateType {
        NO_RESPONSE {
            public String getDescription() {
                return "NO_RESPONSE";
            }

            public String getDisplayString() {
                return " no response";
            }
        },
        NOT_RUNNING {
            public String getDescription() {
                return "NOT_RUNNING";
            }

            public String getDisplayString() {
                return " not running";
            }
        },
        STARTING {
            public String getDescription() {
                return "STARTING";
            }

            public String getDisplayString() {
                return " starting";
            }
        },
        RUNNING {
            public String getDescription() {
                return "RUNNING";
            }

            public String getDisplayString() {
                return " running";
            }
        },
        RESTART_REQUIRED {
            public String getDescription() {
                return "REQUIRES_RESTART";
            }

            public String getDisplayString() {
                return " requires restart";
            }
        },
        NEVER_STARTED {
            public String getDescription() {
                return "NEVER_STARTED";
            }

            public String getDisplayString() {
                return " never started";
            }
        };

        public String getDescription() {
            return null;
        }

        public String getDisplayString() {
            return "NONE";
        }

        public static StateType makeStateType(String s) {
            for (StateType st : StateType.values()) {
                if (s.equals(st.getDescription())) return st;
            }
            return null;
        }
    };

    private StateType currentState;
    private List<String> failedCommands;

    public InstanceState(StateType st) {
        currentState = st;
        failedCommands = new ArrayList<String>();
    }

    public StateType getState() {
        return currentState;
    };

    public void setState(StateType state) {
        currentState = state;
    };

    public List<String> getFailedCommands() {
        return failedCommands;
    }

    public void addFailedCommands(String cmd) {
        if (currentState == StateType.NEVER_STARTED) {
            // do not keep track of failed commands for instances that
            // have never been started
            return;
        }
        failedCommands.add(cmd);
    }

    public void removeFailedCommands() {
        failedCommands.clear();
    }
}
