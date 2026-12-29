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

import java.util.Arrays;
import java.util.Base64;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.InternalServerErrorException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.ExcessiveAttemptsException;
import org.apache.shiro.authc.IncorrectCredentialsException;
import org.apache.shiro.authc.LockedAccountException;
import org.apache.shiro.authc.UnknownAccountException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.subject.Subject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import no.priv.bang.ukelonn.api.beans.LoginCredentials;
import no.priv.bang.ukelonn.api.beans.LoginResult;

@Path("/login")
@Produces(MediaType.APPLICATION_JSON)
public class Login {
    private Logger logger = LoggerFactory.getLogger(Login.class);

    @GET
    public LoginResult loginStatus() {
        var subject = SecurityUtils.getSubject();
        return createLoginResultFromSubject(subject);
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public LoginResult doLogin(LoginCredentials credentials) {
        var subject = SecurityUtils.getSubject();
        var decodedPassword = new String(Base64.getDecoder().decode(credentials.password()));

        var token = new UsernamePasswordToken(credentials.username(), decodedPassword, true);
        try {
            subject.login(token);

            return createLoginResultFromSubject(subject);
        } catch(UnknownAccountException e) {
            logger.warn("Login error: unknown account", e);
            return LoginResult.with()
                .errorMessage("Unknown account")
                .build();
        } catch (IncorrectCredentialsException  e) {
            logger.warn("Login error: wrong password", e);
            return LoginResult.with()
                .errorMessage("Wrong password")
                .build();
        } catch (ExcessiveAttemptsException  e) {
            logger.warn("Login error: Failed login attempts limit reached, account locked", e);
            return LoginResult.with()
                .errorMessage("Login error: Failed login attempts limit reached. Account will be locked. Please contact system administrator")
                .build();
        } catch (LockedAccountException  e) {
            logger.warn("Login error: locked account", e);
            return LoginResult.with()
                .errorMessage("Locked account")
                .build();
        } catch (AuthenticationException e) {
            logger.warn("Login error: general authentication error", e);
            return LoginResult.with()
                .errorMessage("Unknown error")
                .build();
        } catch (Exception e) {
            logger.error("Login error: internal server error", e);
            throw new InternalServerErrorException();
        } finally {
            token.clear();
        }
    }

    private LoginResult createLoginResultFromSubject(Subject subject) {
        if (subject.isAuthenticated()) {
            String[] roles = { "user" };
            if (subject.hasRole("ukelonnadmin")) {
                roles =  new String[]{ "ukelonnadmin" };
            }

            var username = (String) subject.getPrincipal();
            return LoginResult.with()
                .username(username)
                .roles(Arrays.asList(roles))
                .build();
        }

        return LoginResult.with().build();
    }

}
