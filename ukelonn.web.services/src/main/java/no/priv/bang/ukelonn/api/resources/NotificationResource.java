package no.priv.bang.ukelonn.api.resources;
/*
 * Copyright 2018-2026 Steinar Bang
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

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import org.apache.shiro.authz.annotation.RequiresUser;

import no.priv.bang.ukelonn.UkelonnService;
import no.priv.bang.ukelonn.beans.Notification;

@Path("")
@Produces(MediaType.APPLICATION_JSON)
@RequiresUser
public class NotificationResource {

    @Inject
    UkelonnService ukelonn;

    @GET
    @Path("/notificationsto/{username}")
    public List<Notification> notificationsTo(@PathParam("username") String username) {
        return ukelonn.notificationsTo(username);
    }

    @POST
    @Path("/notificationto/{username}")
    @Consumes(MediaType.APPLICATION_JSON)
    public void notificationTo(@PathParam("username") String username, Notification notification) {
        ukelonn.notificationTo(username, notification);
    }

}
