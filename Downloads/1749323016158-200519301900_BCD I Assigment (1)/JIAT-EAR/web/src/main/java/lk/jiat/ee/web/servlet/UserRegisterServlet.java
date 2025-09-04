package lk.jiat.ee.web.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.jiat.ee.core.dto.ResponseDTO;
import lk.jiat.ee.core.model.User;
import lk.jiat.ee.ejb.remote.UserService;
import com.google.gson.Gson;

import java.io.IOException;
import java.util.Comparator;
import java.util.Optional;

@WebServlet ("/UserRegisterServlet")
public class UserRegisterServlet extends HttpServlet {
    @EJB
    private UserService userService;
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("UserRegisterServlet doPost");
        ResponseDTO responseDTO = new ResponseDTO();
        Gson gson = new Gson();

        // Get form parameters
        String fullname = request.getParameter("fullname");
        String email = request.getParameter("email");
        String password = request.getParameter("password");


        for(User user : userService.getAllUsers()){
            if(user.getEmail().equals(email)){
                responseDTO.setSuccess(false);
                responseDTO.setContent("Email address already in use");
            }
        }

        if (responseDTO.isSuccess()){
            User user = new User();
            Optional<User> maxUser = userService.getAllUsers().stream()
                    .max(Comparator.comparing(User::getUserId));
            Integer userId = maxUser.get().getUserId() + 1;
            user.setUserId(userId);
            user.setFullname(fullname);
            user.setEmail(email);
            user.setPassword(password);

            userService.addUser(user);

            // Redirect to success page or login page

            request.getSession().setAttribute("userId", userId);
            responseDTO.setSuccess(true);
            responseDTO.setContent("User registered successfully");
        }

        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseDTO));

    }
}
