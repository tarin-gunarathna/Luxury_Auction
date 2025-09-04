package lk.jiat.ee.web.servlet;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.jiat.ee.core.dto.ResponseDTO;
import lk.jiat.ee.core.model.User;
import lk.jiat.ee.ejb.remote.UserService;

import java.io.BufferedReader;
import java.io.IOException;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    @EJB
    private UserService userService;
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println("UserLoginServlet doPost");
        BufferedReader reader = request.getReader();
        Gson gson = new Gson();
        ResponseDTO responseDTO = new ResponseDTO();
        JsonObject json = gson.fromJson(reader, JsonObject.class);

        String email = json.get("email").getAsString();
        String password = json.get("password").getAsString();

        System.out.println("email: " + email);

        for(User user : userService.getAllUsers()){
            if(user.getEmail().equals(email)){
                if(user.getPassword().equals(password)){
                    request.getSession().setAttribute("userId", user.getUserId());
                    responseDTO.setSuccess(true);
                    responseDTO.setContent("User registered successfully");
                }
            }
        }

        if(!responseDTO.isSuccess()){
            responseDTO.setSuccess(false);
            responseDTO.setContent("User login failed");
        }
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseDTO));

    }
}
