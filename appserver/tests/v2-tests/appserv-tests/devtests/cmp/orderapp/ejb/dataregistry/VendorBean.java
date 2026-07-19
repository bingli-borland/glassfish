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


package dataregistry;

import java.util.Collection;

import javax.ejb.*;


public abstract class VendorBean implements EntityBean {

    private EntityContext context;


    /**
     * @see EntityBean#setEntityContext(EntityContext)
     */
    public void setEntityContext(EntityContext aContext) {
        context=aContext;
    }


    /**
     * @see EntityBean#ejbActivate()
     */
    public void ejbActivate() {

    }


    /**
     * @see EntityBean#ejbPassivate()
     */
    public void ejbPassivate() {

    }


    /**
     * @see EntityBean#ejbRemove()
     */
    public void ejbRemove() {

    }


    /**
     * @see EntityBean#unsetEntityContext()
     */
    public void unsetEntityContext() {
        context=null;
    }


    /**
     * @see EntityBean#ejbLoad()
     */
    public void ejbLoad() {

    }


    /**
     * @see EntityBean#ejbStore()
     */
    public void ejbStore() {

    }

    public abstract int getVendorId();
    public abstract void setVendorId(int vendorId);

    public abstract String getName();
    public abstract void setName(String name);

    public abstract String getAddress();
    public abstract void setAddress(String address);

    public abstract String getContact();
    public abstract void setContact(String contact);

    public abstract String getPhone();
    public abstract void setPhone(String phone);

    public abstract Collection getVendorParts();
    public abstract void setVendorParts(Collection vendorParts);

    public VendorKey ejbCreate(int vendorId, String name, String address,
            String contact, String phone) throws CreateException {

        setVendorId(vendorId);
        setName(name);
        setAddress(address);
        setContact(contact);
        setPhone(phone);

        return null;
    }

    public void ejbPostCreate(int vendorId, String name, String address,
            String contact, String phone) throws CreateException {
    }

    public void addVendorPart(LocalVendorPart part) {
        getVendorParts().add(part);
    }
}
