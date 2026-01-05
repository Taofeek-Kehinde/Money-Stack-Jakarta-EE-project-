package com.moneysack.controllers;

import com.moneysack.dto.AuthResponse;
import com.moneysack.dto.UserDTO;
import com.moneysack.sessionbeans.UserFacade;
import com.moneysack.utilities.JsonUtil;
import com.moneysack.utilities.PasswordUtil;
import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.logging.Logger;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthController {
    private static final Logger LOGGER = Logger.getLogger(AuthController.class.getName());
    
    @EJB
    private UserFacade userFacade;
    
    @POST
    @Path("/register")
    public Response register(@FormParam("username") String username,
                            @FormParam("email") String email,
                            @FormParam("password") String password,
                            @FormParam("fullName") String fullName) {
        try {
            String passwordHash = PasswordUtil.hashPassword(password);
            var user = userFacade.registerUser(username, email, passwordHash, fullName);
            
            UserDTO userDTO = new UserDTO(
                user.getUserId(),
                user.getUsername(),
                user.getEmail(),
                user.getFullName(),
                user.getCreatedAt()
            );
            
            AuthResponse response = new AuthResponse(true, "Registration successful", null, userDTO);
            return Response.ok(JsonUtil.toJson(response)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(JsonUtil.toJson(JsonUtil.createErrorResponse(e.getMessage())))
                    .build();
        }
    }
    
    @POST
    @Path("/login")
    public Response login(@FormParam("username") String username,
                         @FormParam("password") String password) {
        try {
            String passwordHash = PasswordUtil.hashPassword(password);
            var user = userFacade.login(username, passwordHash);
            
            if (user == null) {
                return Response.status(Response.Status.UNAUTHORIZED)
                        .entity(JsonUtil.toJson(JsonUtil.createErrorResponse("Invalid credentials")))
                        .build();
            }
            
            UserDTO userDTO = new UserDTO(
                user.getUserId(),
                user.getUsername(),
                user.getEmail(),
                user.getFullName(),
                user.getCreatedAt()
            );
            
            // In a real app, generate JWT token here
            String token = "dummy-token-" + System.currentTimeMillis();
            
            AuthResponse response = new AuthResponse(true, "Login successful", token, userDTO);
            return Response.ok(JsonUtil.toJson(response)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(JsonUtil.toJson(JsonUtil.createErrorResponse(e.getMessage())))
                    .build();
        }
    }
}