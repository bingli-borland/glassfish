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


package com.astra.enterprise.api.event;

/**
 * Code that wish to listen to glassfish events should implement this interface
 * and register it to the Events contract implementation.
 * 
 * User: Jerome Dochez
 */
public interface EventListener {

    public void event(Event event);

    public class Event<T> {
        final long inception;
        final EventTypes<T> type;
        final T hook;

        public Event(EventTypes<T> type) {
            if (type.getHookType()!=null) {
                throw new IllegalArgumentException("Null event hook [" + type.getHookType() + "]");
            }
            inception = System.currentTimeMillis();
            this.type = type;
            this.hook = null;
        }

        public Event(EventTypes<T> type, T hook) {
            inception = System.currentTimeMillis();
            this.type = type;
            this.hook = hook;
        }

        public long inception() {
            return inception;
        }

        public String name() {
            return type.type();
        }

        public boolean is(EventTypes type) {
            return type==this.type;
        }

        public T hook() {
            return type.getHookType().cast(hook);
        }

        public EventTypes<T> type() {
            return type;
        }
    }

}
