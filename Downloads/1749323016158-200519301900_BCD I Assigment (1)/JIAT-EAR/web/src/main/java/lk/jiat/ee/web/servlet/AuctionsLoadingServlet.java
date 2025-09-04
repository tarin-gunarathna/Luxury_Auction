package lk.jiat.ee.web.servlet;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.jiat.ee.ejb.remote.AuctionService;

import java.io.IOException;

@WebServlet ("/AuctionsLoadingServlet")
public class AuctionsLoadingServlet extends HttpServlet {

    @EJB
    private AuctionService auctionService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Gson gson = new Gson();

        response.setContentType("application/json");
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("auctions",gson.toJsonTree(auctionService.getAllActions()));
        response.getWriter().write(gson.toJson(jsonObject));
    }

}
