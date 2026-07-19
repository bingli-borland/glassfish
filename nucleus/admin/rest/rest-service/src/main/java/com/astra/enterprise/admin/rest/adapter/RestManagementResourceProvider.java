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


package com.astra.enterprise.admin.rest.adapter;

import com.sun.enterprise.config.serverbeans.Domain;
import com.astra.enterprise.admin.rest.RestResource;
import com.astra.enterprise.admin.rest.generator.ASMResourcesGenerator;
import com.astra.enterprise.admin.rest.generator.ResourcesGenerator;
import com.astra.enterprise.admin.rest.resources.StatusGenerator;
import com.astra.enterprise.admin.rest.resources.custom.ManagementProxyResource;
import com.astra.enterprise.api.container.EndpointRegistrationException;
import org.glassfish.hk2.api.ActiveDescriptor;
import org.glassfish.hk2.api.ServiceHandle;
import org.glassfish.hk2.api.ServiceLocator;
import org.glassfish.hk2.utilities.Binder;
import com.astra.enterprise.internal.api.ServerContext;
import org.glassfish.jersey.jackson.JacksonFeature;
import org.glassfish.jersey.media.sse.SseFeature;
import org.glassfish.jersey.server.ResourceConfig;
import org.jvnet.hk2.config.Dom;

import javax.ws.rs.core.Feature;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import com.astra.enterprise.admin.rest.JavadocWadlGeneratorConfig;
import com.astra.enterprise.admin.rest.RestLogging;
import com.astra.enterprise.admin.rest.resources.GeneratorResource;
import com.astra.enterprise.admin.restconnector.Constants;
import org.glassfish.jersey.server.ServerProperties;

/**
 * Responsible for providing ReST resources for management operations.
 */
public class RestManagementResourceProvider extends AbstractRestResourceProvider {

    public RestManagementResourceProvider() {
        super();
    }

    @Override
    public Feature getJsonFeature() {
        return new JacksonFeature();
    }

    @Override
    public String getContextRoot() {
        return Constants.REST_MANAGEMENT_CONTEXT_ROOT;
    }

    @Override
    public ResourceConfig getResourceConfig(Set<Class<?>> classes,
                                            final ServerContext sc,
                                            final ServiceLocator serviceLocator,
                                            final Set<? extends Binder> additionalBinders)
            throws EndpointRegistrationException {
        ResourceConfig rc = super.getResourceConfig(classes, sc, serviceLocator, additionalBinders);
        registerExtendedWadlConfig(classes, rc, serviceLocator);
        rc.register(ExceptionFilter.class);
        rc.property(ServerProperties.RESOURCE_VALIDATION_DISABLE, Boolean.TRUE);
        return rc;
    }

    @Override
    public Set<Class<?>> getResourceClasses(ServiceLocator habitat) {
//         return getLazyJersey().getResourcesConfigForManagement(locatorBridge);
        Class domainResourceClass = null;//com.astra.enterprise.admin.rest.resources.generated.DomainResource.class;

        generateASM(habitat);
        try {
            domainResourceClass = Class.forName("com.astra.enterprise.admin.rest.resources.generatedASM.DomainResource");
        } catch (ClassNotFoundException ex) {
            RestLogging.restLogger.log(Level.SEVERE, null, ex);
        }

        final Set<Class<?>> r = new HashSet<Class<?>>();
        addCompositeResources(r, habitat);

        // uncomment if you need to run the generator:
        if ("true".equals(System.getenv("REST_DEBUG"))) {
            r.add(GeneratorResource.class);
        }
        r.add(StatusGenerator.class);
//        r.add(ClientGenerator.class);
//        r.add(ModelResource.class);
        //r.add(ActionReportResource.class);

        r.add(domainResourceClass);
//        r.add(DomainResource.class);
        r.add(ManagementProxyResource.class);
        r.add(com.astra.enterprise.admin.rest.resources.SessionsResource.class);

        //TODO this needs to be added to all rest adapters that want to be secured. Decide on it after the discussion to unify RestAdapter is concluded
        r.add(com.astra.enterprise.admin.rest.resources.StaticResource.class);

        //body readers, not in META-INF/services anymore
        r.add(com.astra.enterprise.admin.rest.readers.RestModelReader.class);
        r.add(com.astra.enterprise.admin.rest.readers.RestModelListReader.class);
        r.add(com.astra.enterprise.admin.rest.readers.FormReader.class);
        r.add(com.astra.enterprise.admin.rest.readers.ParameterMapFormReader.class);
        r.add(com.astra.enterprise.admin.rest.readers.JsonHashMapProvider.class);
        r.add(com.astra.enterprise.admin.rest.readers.JsonPropertyListReader.class);
        r.add(com.astra.enterprise.admin.rest.readers.JsonParameterMapProvider.class);

        r.add(com.astra.enterprise.admin.rest.readers.XmlHashMapProvider.class);
        r.add(com.astra.enterprise.admin.rest.readers.XmlPropertyListReader.class);

        //body writers
        r.add(com.astra.enterprise.admin.rest.provider.ActionReportResultHtmlProvider.class);
        r.add(com.astra.enterprise.admin.rest.provider.ActionReportResultJsonProvider.class);
        r.add(com.astra.enterprise.admin.rest.provider.ActionReportResultXmlProvider.class);

        r.add(com.astra.enterprise.admin.rest.provider.CollectionWriter.class);
        r.add(com.astra.enterprise.admin.rest.provider.MapWriter.class);
        r.add(com.astra.enterprise.admin.rest.provider.ResponseBodyWriter.class);
        r.add(com.astra.enterprise.admin.rest.provider.RestCollectionProvider.class);
        r.add(com.astra.enterprise.admin.rest.provider.RestModelWriter.class);
//        r.add(ProxyMessageBodyWriter.class);


        r.add(com.astra.enterprise.admin.rest.provider.FormWriter.class);

        r.add(com.astra.enterprise.admin.rest.provider.GetResultListHtmlProvider.class);
        r.add(com.astra.enterprise.admin.rest.provider.GetResultListJsonProvider.class);
        r.add(com.astra.enterprise.admin.rest.provider.GetResultListXmlProvider.class);

        // override JSON-B when returning application/json as String
        r.add(com.astra.enterprise.admin.rest.provider.JsonStringReaderWriter.class);

        r.add(com.astra.enterprise.admin.rest.provider.OptionsResultJsonProvider.class);
        r.add(com.astra.enterprise.admin.rest.provider.OptionsResultXmlProvider.class);

        r.add(SseFeature.class);
        r.add(com.astra.enterprise.admin.rest.provider.AdminCommandStateJsonProvider.class);
        r.add(com.astra.enterprise.admin.rest.provider.ProgressStatusJsonProvider.class);
        r.add(com.astra.enterprise.admin.rest.provider.ProgressStatusEventJsonProvider.class);

        return r;
    }

    private void registerExtendedWadlConfig(Set<Class<?>> classes,
            ResourceConfig rc,
            ServiceLocator serviceLocator) {
        List<ServiceHandle<JavadocWadlGeneratorConfig>> handles = serviceLocator.getAllServiceHandles(JavadocWadlGeneratorConfig.class);
        for (ServiceHandle<JavadocWadlGeneratorConfig> handle : handles) {
            ActiveDescriptor<JavadocWadlGeneratorConfig> ad = handle.getActiveDescriptor();
            if (!ad.isReified()) {
                ad = (ActiveDescriptor<JavadocWadlGeneratorConfig>) serviceLocator.reifyDescriptor(ad);
            }
            final Class<?> implementationClass = ad.getImplementationClass();
            rc.property(ServerProperties.WADL_GENERATOR_CONFIG, implementationClass.getName());
            classes.add(implementationClass);
        }

    }

    private void generateASM(ServiceLocator habitat) {
        try {
            Domain entity = habitat.getService(Domain.class);
            Dom dom = Dom.unwrap(entity);

            ResourcesGenerator resourcesGenerator = new ASMResourcesGenerator(habitat);
            resourcesGenerator.generateSingle(dom.document.getRoot().model, dom.document);
            resourcesGenerator.endGeneration();
        } catch (Exception ex) {
            RestLogging.restLogger.log(Level.SEVERE, null, ex);
        }
    }

    @SuppressWarnings("unchecked")
    private void addCompositeResources(Set<Class<?>> r, ServiceLocator locator) {
        List<ServiceHandle<RestResource>> handles = locator.getAllServiceHandles(RestResource.class);
        for (ServiceHandle<RestResource> handle : handles) {
            ActiveDescriptor<RestResource> ad = handle.getActiveDescriptor();
            if (!ad.isReified()) {
                ad = (ActiveDescriptor<RestResource>) locator.reifyDescriptor(ad);
            }
            r.add(ad.getImplementationClass());
        }
    }
}
