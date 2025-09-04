<%--
  Created by IntelliJ IDEA.
  User: tarin
  Date: 5/27/2025
  Time: 4:12 PM
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="javax.naming.*" %>
<%@ page import="lk.jiat.ee.core.model.Auction" %>
<%@ page import="lk.jiat.ee.ejb.remote.AuctionService" %>
<%@ page import="lk.jiat.ee.ejb.remote.BidPlaceService" %>
<%@ page import="lk.jiat.ee.core.model.Bid" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Comparator" %>
<%@ page import="java.util.stream.Collectors" %>
<%@ page import="java.util.Optional" %>


<%
    int auctionId = Integer.parseInt(request.getParameter("id"));

    Context ctx = new InitialContext();
    AuctionService auctionBean = (AuctionService)
            ctx.lookup("java:global/ee-ear/ejb-module/AuctionSessionBean");

    BidPlaceService bidPlaceService = (BidPlaceService)
            ctx.lookup("java:global/ee-ear/ejb-module/BidPlaceSessionBean");

    Auction auctionLoad = auctionBean.getActionById(auctionId);
    List<Bid> productBidHistory = bidPlaceService.getAllBidPlaces().stream()
            .filter(bid -> bid.getProductId() == auctionLoad.getId())
            .sorted(Comparator.comparingInt(Bid::getId).reversed()) // Sort by bidId DESC
            .collect(Collectors.toList());

    Optional<Bid> highestBid = bidPlaceService.getAllBidPlaces().stream()
            .filter(bid -> bid.getProductId() == auctionLoad.getId())
            .max(Comparator.comparingDouble(Bid::getBid));

    String highestBidUser = "No Bidders";
    double highestAmount = 0.0;

    if (highestBid.isPresent()) {
        highestBidUser = highestBid.get().getUser().getFullname(); // or .getUsername()
        highestAmount = highestBid.get().getBid();
    }


    System.out.println("My Image: "+ auctionLoad.getImageURL());
%>
<%
  Integer productId = (Integer) request.getAttribute("productId");
%>


<html>
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
  <title>Luxury Auction</title>
  <style>
    * {
      box-sizing: border-box;
      font-family: 'Segoe UI', sans-serif;
    }

    body {
      margin: 0;
      padding: 0;
      background: linear-gradient(to right, #e0eafc, #cfdef3); /* softer gradient */
      display: flex;
      justify-content: center;
      align-items: center;
      min-height: 100vh;
    }

    .card {
      background: #fff;
      border-radius: 20px;
      box-shadow: 0 12px 50px rgba(0, 0, 0, 0.1); /* softer and deeper shadow */
      max-width: 1500px;
      width: 90%;
      overflow: hidden;
      display: flex;
      flex-direction: column;
      margin: 20px;
    }

    .card img {
      width: 20%;
      max-height: 300px;
      object-fit: cover;
      border-radius: 0 0 20px 0;
    }

    .info {
      padding: 50px;
      flex: 1;
    }

    .info h2 {
      margin-top: 0;
      font-size: 26px;
      color: #2d2d2d;
      letter-spacing: 0.5px;
    }

    .info p {
      color: #555;
      margin: 6px 0;
      line-height: 1.5;
    }

    .highlight {
      font-weight: bold;
      color: #bb2b2b;
    }

    .stat {
      margin: 10px 0;
      font-size: 16px;
      padding: 8px 12px;
      border-radius: 10px;
      background: #f7f7f7;
      color: #222;
      border: 1px solid #ddd;
    }

    .stat.highlighted {
      box-shadow: 0 0 10px 2px rgba(201, 75, 75, 0.4);
      background-color: #fff5f5;
    }

    .input-group {
      margin-top: 25px;
    }

    .input-group label {
      font-weight: 600;
      display: block;
      margin-bottom: 6px;
      color: #444;
    }

    .input-group input {
      padding: 12px;
      width: 100%;
      font-size: 15px;
      border: 1px solid #ccc;
      border-radius: 10px;
      transition: border-color 0.3s ease, box-shadow 0.3s ease;
    }

    .input-group input:focus {
      border-color: #c94b4b;
      box-shadow: 0 0 8px rgba(201, 75, 75, 0.3);
      outline: none;
    }

    .input-group button {
      margin-top: 12px;
      padding: 12px;
      background: #c94b4b;
      color: #fff;
      font-size: 16px;
      font-weight: 500;
      border: none;
      border-radius: 10px;
      cursor: pointer;
      width: 100%;
      transition: all 0.3s ease;
    }

    .input-group button:hover {
      background: #a03b3b;
      transform: scale(1.02);
    }

    .message {
      margin-top: 14px;
      font-size: 15px;
      font-weight: 500;
    }

    #bidHistory {
      border: 1px solid #e0e0e0;
      border-radius: 12px;
      padding: 14px;
      max-height: 647px;
      overflow-y: auto;
      margin-top: 55px;
      margin-right: 20px;
      background: #fdfdfd;
      font-size: 14px;
      width: 400px;
      box-shadow: inset 0 0 5px rgba(0, 0, 0, 0.03);
    }

    #bidHistory strong {
      font-size: 16px;
      color: #444;
    }

    @media (min-width: 768px) {
      .card {
        flex-direction: row;
      }

      .card img {
        width: 30%;
        height: auto;
        max-height: none;
      }

      .info {
        padding: 60px;
      }
    }

    @media (max-width: 480px) {
      .info h2 {
        font-size: 20px;
      }

      .stat {
        font-size: 14px;
      }

      .input-group input,
      .input-group button {
        font-size: 14px;
      }
    }

    .bid-item {
      display: flex;
      justify-content: space-between;
      padding: 12px 0;
      border-bottom: 1px solid #eee;
    }

    .bid-item:last-child {
      border-bottom: none;
    }

    .bid-user {
      display: flex;
      align-items: center;
      gap: 10px;
    }

    .bid-user-avatar {
      width: 32px;
      height: 32px;
      border-radius: 50%;
      background: #e9ecef;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 12px;
      font-weight: 600;
    }

    .bid-amount {
      font-weight: 600;
      color: var(--primary-color);
    }

    .bid-time {
      font-size: 12px;
      color: #6c757d;
    }
  </style>

</head>
<body onload="connectWebSocket(<%= auctionLoad.getId() %>, <%= request.getSession().getAttribute("userId") %>)">

<div class="card">
  <img id="productImage" src="<%= auctionLoad.getImageURL() %>" alt="Product Image" />
  <div class="info">
    <h2 id="productTitle" style="margin-bottom: -3px;"><%= auctionLoad.getTitle() %></h2>
    <p style="font-size: 18px; font-weight: 600; color: #c94b4b; margin-bottom: 15px;">
      Starting Price: $<span id="startingPrice" style="font-size: 22px;"><%= auctionLoad.getStartingBid() %></span>
    </p>
    <p>Model: <span class="highlight" id="productCategory"><%= auctionLoad.getModel() %></span></p>
    <p style="margin-bottom: 20px; margin-top: 8px;" id="productDescription">
      <%= auctionLoad.getDescription() %>
    </p>
    <div class="stat" style="font-weight: 600; color: #c94b4b;">
      ⏳ Time Left: <span class="countdown" id="countdown" style="font-weight: bold; color: #ff0000;">
                         data-start="<%= auctionLoad.getStartingDate().getTime() %>"
                         data-end="<%= auctionLoad.getEndingDate().getTime() %>">
                    </span>

    </div>
    <div id="highestBidStat" class="stat" style="font-weight: 600; color: #c94b4b;">
<%--      💰 Current Highest Bid:&nbsp;<span id="highestBid" style="font-weight: bold;">$100.00</span>--%>
      💰 Current Highest Bid:&nbsp;<span id="testBid" style="font-weight: bold;">$ <%= highestAmount %></span>
    </div>
<%--    <div class="stat">🧍 Your Current Bid:&nbsp;<span id="yourCurrentBidTest" style="font-weight: bold;">$0.00</span></div>--%>
    <div class="stat">🧍 Your Current Bid:&nbsp;<span id="userCurrentBid" style="font-weight: bold;">$0.00</span></div>
    <div class="stat">🎯 Your Auto Bid:&nbsp;<span id="yourMaxBid" style="font-weight: bold;">$0.00</span></div>


    <!-- Bidding UI -->
    <div class="input-group">
      <label>Set Your Auto Bid</label>
      <input type="number" id="autoBidInput" placeholder="Enter Auto bid..." />
      <button onclick="placeAutoBidCallProcess(<%= auctionLoad.getId() %>)">Set Auto Bid</button>
    </div>

    <div class="input-group">
      <label>Place Manual Bid</label>
      <input type="number" id="manualBidInput" placeholder="Enter manual bid..." />
      <button onclick="placeManualBid()">Place Bid</button>
    </div>

    <div id="message" class="message"></div>
  </div>

  <!-- Bid History Panel -->
  <div id="bidHistory" style="
      border: 1px solid #ccc;
      border-radius: 10px;
      padding: 10px;
      max-height: 711px;
      overflow-y: auto;
      margin-top: 55px;
      margin-right: 20px;
      background: #fafafa;
      font-size: 14px;
      width: 400px;">
    <strong>📜 Bid History:</strong>
    <div id="historyMessages" style="margin-top: 10px;">

        <%
            java.util.Random random = new java.util.Random();
            for (Bid bid : productBidHistory) {
                String fullname = bid.getUser().getFullname();
                String initials = fullname.substring(0, 1).toUpperCase(); // Example logic
                String bgColor = String.format("#%06x", random.nextInt(0xFFFFFF + 1));
                String formattedTime = new java.text.SimpleDateFormat("MMM dd, yyyy HH:mm:ss").format(bid.getBidPlacedTime());
                String bidAmount = String.format("%.2f", bid.getBid());
        %>
        <div class="bid-item new-bid">
            <div class="bid-user">
                <div class="bid-user-avatar" style="background-color: <%= bgColor %>; color: white;"><%= initials %></div>
                <div>
                    <div><%= fullname %></div>
                    <div class="bid-time"><%= formattedTime %></div>
                </div>
            </div>
            <div class="bid-amount">$<%= bidAmount %></div>
        </div>
        <%
            }
        %>

    </div>
  </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/luxon@3/build/global/luxon.min.js"></script>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="js/BidPlace.js"></script>
<%
  int pid = auctionLoad.getId();
%>



<script>
  // Get the auction end time from the server (milliseconds since epoch)
  const auctionEndTime = <%= auctionLoad.getEndingDate().getTime() %>;

  function updateCountdown() {
    const now = new Date().getTime();
    let distance = auctionEndTime - now;

    if (distance < 0) {
      document.getElementById("countdown").innerHTML = "Auction Ended";
      clearInterval(timerInterval);
      return;
    }

    const hours = Math.floor((distance % (1000 * 60 * 60 * 24)) / (1000 * 60 * 60));
    const minutes = Math.floor((distance % (1000 * 60 * 60)) / (1000 * 60));
    const seconds = Math.floor((distance % (1000 * 60)) / 1000);

    document.getElementById("countdown").innerHTML =
            hours + "h " +
            minutes + "m " +
            seconds + "s";
  }

  // Update countdown every second
  updateCountdown();
  const timerInterval = setInterval(updateCountdown, 1000);
</script>

<script>
  <%--const startingPrice = 100.00;--%>
  <%--let currentBid = startingPrice;--%>
  <%--let yourCurrentBid = 0;--%>
  <%--let yourMaxBid = 0;--%>
  <%--let biddingActive = true;--%>

  <%--const highestBidEl = document.getElementById('highestBid');--%>
  <%--const highestBidStatEl = document.getElementById('highestBidStat');--%>
  <%--const yourCurrentBidEl = document.getElementById('yourCurrentBid');--%>
  <%--const yourMaxBidEl = document.getElementById('yourMaxBid');--%>
  <%--const messageEl = document.getElementById('message');--%>

  <%--document.getElementById('startingPrice').textContent = startingPrice.toFixed(2);--%>
  <%--highestBidEl.textContent = currentBid.toFixed(2);--%>
  <%--yourCurrentBidEl.textContent = yourCurrentBid.toFixed(2);--%>
  <%--yourMaxBidEl.textContent = yourMaxBid.toFixed(2);--%>

  <%--function setMaxBid() {--%>
  <%--  if (!biddingActive) {--%>
  <%--    showMessage("⛔ Bidding is closed.", "red");--%>
  <%--    return;--%>
  <%--  }--%>

  <%--  const maxBidInput = document.getElementById('maxBidInput');--%>
  <%--  const newMaxBid = parseFloat(maxBidInput.value);--%>

  <%--  if (isNaN(newMaxBid) || newMaxBid <= currentBid) {--%>
  <%--    showMessage(`⚠️ Max bid must be higher than current highest bid ($${currentBid.toFixed(2)}).`, "red");--%>
  <%--    return;--%>
  <%--  }--%>

  <%--  yourMaxBid = newMaxBid;--%>
  <%--  yourMaxBidEl.textContent = yourMaxBid.toFixed(2);--%>
  <%--  autoBid();--%>
  <%--  showMessage("✅ Max bid set! Auto-bidding will activate.", "green");--%>
  <%--  appendToHistory(`Max bid set to $${yourMaxBid.toFixed(2)}.`, "green");--%>
  <%--  maxBidInput.value = "";--%>
  <%--}--%>

  <%--function autoBid() {--%>
  <%--  if (!biddingActive) return;--%>

  <%--  if (yourMaxBid > currentBid) {--%>
  <%--    currentBid += 1;--%>
  <%--    yourCurrentBid = currentBid;--%>
  <%--    updateBids();--%>
  <%--  }--%>
  <%--}--%>

  function placeManualBid() {
    <%--if (!biddingActive) {--%>
    <%--  showMessage("⛔ Bidding is closed.", "red");--%>
    <%--  return;--%>
    <%--}--%>

    <%--const manualBidInput = document.getElementById('manualBidInput');--%>
    <%--const bidValue = parseFloat(manualBidInput.value);--%>

    <%--if (isNaN(bidValue) || bidValue <= currentBid) {--%>
    <%--  showMessage(`⚠️ Manual bid must be higher than current highest bid ($${currentBid.toFixed(2)}).`, "red");--%>
    <%--  return;--%>
    <%--}--%>

    <%--currentBid = bidValue;--%>
    <%--yourCurrentBid = bidValue;--%>
    <%--updateBids();--%>
    <%--showMessage("✅ Manual bid placed!", "green");--%>
    <%--appendToHistory(`You placed a manual bid of $${bidValue.toFixed(2)}.`, "#c94b4b");--%>
    <%--// manualBidInput.value = "";--%>

    placeManualBidCallProcess(<%= auctionLoad.getId() %>);

  }

  <%--function updateBids() {--%>
  <%--  highestBidEl.textContent = currentBid.toFixed(2);--%>
  <%--  yourCurrentBidEl.textContent = yourCurrentBid.toFixed(2);--%>

  <%--  highestBidStatEl.classList.add('highlighted');--%>
  <%--  setTimeout(() => {--%>
  <%--    highestBidStatEl.classList.remove('highlighted');--%>
  <%--  }, 800);--%>

  <%--  if (biddingActive && yourMaxBid > currentBid + 1) {--%>
  <%--    setTimeout(() => {--%>
  <%--      currentBid += 1;--%>
  <%--      yourCurrentBid = currentBid;--%>
  <%--      updateBids();--%>
  <%--      showMessage("🤖 Auto-bid placed for you!", "blue");--%>
  <%--      appendToHistory(`Auto-bid placed: $${currentBid.toFixed(2)}.`, "blue");--%>
  <%--    }, 1500);--%>
  <%--  }--%>
  <%--}--%>

  <%--function showMessage(msg, color) {--%>
  <%--  messageEl.textContent = msg;--%>
  <%--  messageEl.style.color = color;--%>
  <%--}--%>

  <%--function appendToHistory(message, color = "#333") {--%>
  <%--  const historyEl = document.getElementById("historyMessages");--%>
  <%--  const timestamp = new Date().toLocaleTimeString();--%>

  <%--  const entry = document.createElement("div");--%>
  <%--  entry.style.marginBottom = "6px";--%>
  <%--  entry.innerHTML = `<span style="color: gray;">[${timestamp}]</span> <span style="color: ${color};">${message}</span>`;--%>

  <%--  historyEl.appendChild(entry);--%>
  <%--  historyEl.scrollTop = historyEl.scrollHeight;--%>
  <%--}--%>

  <%--// Countdown timer using setInterval--%>
  <%--let timeLeft = 5 * 60;--%>
  <%--const timeEl = document.getElementById('time');--%>

  <%--const timerInterval = setInterval(() => {--%>
  <%--  const minutes = Math.floor(timeLeft / 60).toString().padStart(2, '0');--%>
  <%--  const seconds = (timeLeft % 60).toString().padStart(2, '0');--%>
  <%--  timeEl.textContent = `${minutes}:${seconds}`;--%>

  <%--  if (timeLeft <= 0) {--%>
  <%--    clearInterval(timerInterval);--%>
  <%--    biddingActive = false;--%>
  <%--    showMessage("⏰ Auction ended! Bidding is closed.", "red");--%>
  <%--  }--%>

  <%--  timeLeft--;--%>
  <%--}, 1000);--%>

  function updateCurrentBid (amount) {

  }

</script>
</body>
</html>
