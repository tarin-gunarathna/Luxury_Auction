package lk.jiat.ee.ejb.remote;

import jakarta.ejb.Remote;
import lk.jiat.ee.core.model.Auction;

import javax.swing.*;
import java.util.List;

@Remote
public interface AuctionService {

    Auction getActionById(int id);
    List<Auction> getAllActions();

}
