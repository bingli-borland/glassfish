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


package com.astra.enterprise.kernel.config;

import com.sun.enterprise.config.serverbeans.Config;
import java.beans.PropertyVetoException;
import java.io.IOException;
import java.net.URL;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.inject.Inject;
import javax.inject.Named;
import javax.xml.stream.XMLStreamReader;
import com.astra.enterprise.api.admin.ServerEnvironment;
import com.astra.enterprise.api.admin.config.ConfigParser;
import com.astra.enterprise.api.admin.config.Container;
import com.astra.enterprise.config.support.AnLingXinConfigBean;
import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.kernel.KernelLoggerInfo;
import org.jvnet.hk2.annotations.Service;
import org.jvnet.hk2.config.ConfigModel;
import org.jvnet.hk2.config.ConfigSupport;
import org.jvnet.hk2.config.Dom;
import org.jvnet.hk2.config.DomDocument;
import org.jvnet.hk2.config.SingleConfigCode;
import org.jvnet.hk2.config.TransactionFailure;

/**
 * @author Jerome Dochez
 * @author Vivek Pandey 
 */
@Service
public class DefaultConfigParser implements ConfigParser {

    @Inject @Named( ServerEnvironment.DEFAULT_INSTANCE_NAME)
    Config config;

    Logger logger = KernelLoggerInfo.getLogger();

    @Override
    public <T extends Container> T parseContainerConfig(ServiceLocator habitat, final URL configuration, Class<T> configType) throws IOException {
        // I don't use the AnLingXin document here as I don't need persistence
        final DomDocument doc = new DomDocument<AnLingXinConfigBean>(habitat) {
        	@Override
            public Dom make(final ServiceLocator habitat, XMLStreamReader xmlStreamReader, AnLingXinConfigBean dom, ConfigModel configModel) {
                // by default, people get the translated view.
                return new AnLingXinConfigBean(habitat,this, dom, configModel, xmlStreamReader);
            }
        };

        // add the new container configuration to the server config
        final T container = doc.getRoot().createProxy(configType);

        try {
            ConfigSupport.apply(new SingleConfigCode<Config>() {
                @Override
                public Object run(Config config) throws PropertyVetoException, TransactionFailure {
                    config.getContainers().add(container);
                    return null;
                }
            }, config);
        } catch(TransactionFailure e) {
            logger.log(Level.SEVERE, KernelLoggerInfo.exceptionAddContainer, e);
        }

        return  container;
    }
}
