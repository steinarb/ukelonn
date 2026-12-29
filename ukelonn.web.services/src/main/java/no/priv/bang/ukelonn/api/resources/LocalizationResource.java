package no.priv.bang.ukelonn.api.resources;
/*
 * Copyright 2020-2026 Steinar Bang
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and limitations
 * under the License.
 */

import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import no.priv.bang.ukelonn.UkelonnService;
import no.priv.bang.ukelonn.beans.LocaleBean;

@Path("")
public class LocalizationResource extends ResourceBase {
    private Logger logger = LoggerFactory.getLogger(LocalizationResource.class);

    @Inject
    UkelonnService ukelonn;

    @GET
    @Path("defaultlocale")
    @Produces(MediaType.APPLICATION_JSON)
    public Locale defaultLocale() {
        return ukelonn.defaultLocale();
    }

    @GET
    @Path("availablelocales")
    @Produces(MediaType.APPLICATION_JSON)
    public List<LocaleBean> availableLocales() {
        return ukelonn.availableLocales();
    }

    @GET
    @Path("displaytexts")
    @Produces(MediaType.APPLICATION_JSON)
    public Response displayTexts(@QueryParam("locale")String locale) {
        try {
            return Response.ok(ukelonn.displayTexts(Locale.forLanguageTag(locale.replace('_', '-')))).build();
        } catch (MissingResourceException e) {
            var message = String.format("Unknown locale '%s' used when fetching GUI texts", locale);
            logger.error(message);
            return response(500, message);
        }
    }

}
