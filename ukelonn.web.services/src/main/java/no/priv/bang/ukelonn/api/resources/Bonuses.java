/*
 * Copyright 2020-2024 Steinar Bang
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
package no.priv.bang.ukelonn.api.resources;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import org.apache.shiro.authz.annotation.RequiresRoles;
import org.apache.shiro.authz.annotation.RequiresUser;

import no.priv.bang.ukelonn.UkelonnService;
import no.priv.bang.ukelonn.beans.Bonus;

@Path("")
@Produces(MediaType.APPLICATION_JSON)
@RequiresUser
public class Bonuses {

    @Inject
    UkelonnService ukelonn;

    @GET
    @Path("activebonuses")
    public List<Bonus> getActiveBonuses() {
        return ukelonn.getActiveBonuses();
    }

    @GET
    @Path("allbonuses")
    public List<Bonus> getAllBonuses() {
        return ukelonn.getAllBonuses();
    }

    @POST
    @Path("/admin/createbonus")
    @Consumes(MediaType.APPLICATION_JSON)
    @RequiresRoles("ukelonnadmin")
    public List<Bonus> createBonus(Bonus bonus) {
        return ukelonn.createBonus(bonus);
    }


    @POST
    @Path("/admin/modifybonus")
    @Consumes(MediaType.APPLICATION_JSON)
    @RequiresRoles("ukelonnadmin")
    public List<Bonus> modifyBonus(Bonus bonus) {
        return ukelonn.modifyBonus(bonus);
    }

    @POST
    @Path("/admin/deletebonus")
    @Consumes(MediaType.APPLICATION_JSON)
    @RequiresRoles("ukelonnadmin")
    public List<Bonus> deleteBonus(Bonus bonus) {
        return ukelonn.deleteBonus(bonus);
    }

}
