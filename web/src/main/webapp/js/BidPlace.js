

    const placeManualBidCallProcess = async(id) => {
        console.log($("#manualBidInput").val());
        console.log("product id is = "+id);

        const data = {
            bid:$("#manualBidInput").val() || null,
            productId:id
        }

        const response = await fetch("PlacingManualBidServlet", {
            method: "POST",
            body: JSON.stringify(data),
            headers: {
                "Content-Type": "application/json"
            }
        });

        if (response.ok) {
            const json = await response.json();
            console.log(json);

        } else {
            console.log("Error: ", response.statusText);
        }
    }

    const placeAutoBidCallProcess = async(id) => {
        console.log($("#autoBidInput").val());
        console.log("product id is = "+id);


        const data = {
            bid:$("#autoBidInput").val() || null,
            productId:id
        }

        const response = await fetch("PlacingAutoBidServlet", {
            method: "POST",
            body: JSON.stringify(data),
            headers: {
                "Content-Type": "application/json"
            }
        });

        if (response.ok) {
            const json = await response.json();
            console.log(json);

            // $("#yourMaxBid").text($("#autoBidInput").val())

        } else {
            console.log("Error: ", response.statusText);
        }
    }



        let socket;
        function connectWebSocket(product,user) {
        const productId = product;
        const wsUrl = `ws://localhost:8080/ee-app/bidUpdates/${productId}`;
        console.log("Attempting connection to:", wsUrl);
        try {
        socket = new WebSocket(wsUrl);

        socket.onopen = () => {
        console.log("Successfully connected to WebSocket");
        // Send initial message if needed
        socket.send(JSON.stringify({type: "register", productId}));
    };

        socket.onerror = (e) => {
        console.error("WebSocket connection error:", e);
        console.log("Socket readyState:", socket.readyState);
    };

        socket.onmessage = (e) => {
        const data = JSON.parse(e.data);
        console.log(data);
        if (data.bid.productId == productId) {
        updateCurrentBit(data.currentMaxBid);
        updateBidHistory(data.bid);

    }
        if(data.bid.user.userId == user){
        updateSessionUserCurrentBid(data.currentMaxBid);
    }
    };

        // ... rest of your handlers ...
    } catch (e) {
        console.error("WebSocket initialization failed:", e);
    }
    }

        function  updateSessionUserCurrentBid (amount) {
        $("#userCurrentBid").text("$"+ amount);
    }

        function  updateCurrentBit (amount) {
        $("#testBid").text("$"+ amount);
        $("#message").text("Your bid must be at least $"+ amount +"  to be the highest bidder.");
    }

        function updateBidHistory(data) {
        let parent = $("#historyMessages");

        const formattedTime = formatTimeAgo(new Date(data.bidPlacedTime));
        const initials = data.user.fullname.slice(0, 2).toUpperCase();
        const bgColor = getRandomColor();

        parent.prepend(`
        <div class="bid-item new-bid">
            <div class="bid-user">
                <div class="bid-user-avatar" style="background-color: ${bgColor}; color: white;">${initials}</div>
                <div>
                    <div>${data.user.fullname}</div>
                    <div class="bid-time">${formattedTime}</div>
                </div>
            </div>
            <div class="bid-amount">$${parseFloat(data.bid).toLocaleString()}</div>
        </div>
    `);
    }

        function formatTimeAgo(date) {
        const now = new Date();
        const diffMs = now - date;
        const diffSeconds = Math.floor(diffMs / 1000);
        const diffMinutes = Math.floor(diffSeconds / 60);
        const diffHours = Math.floor(diffMinutes / 60);
        const diffDays = Math.floor(diffHours / 24);

            if (diffSeconds < 60) {
                return 'Just now';
            } else if (diffMinutes < 60) {
                return `${diffMinutes} minute${diffMinutes > 1 ? 's' : ''} ago`;
            } else if (diffHours < 24) {
                const remainingMinutes = diffMinutes % 60;
                return `${diffHours} hour${diffHours > 1 ? 's' : ''}${remainingMinutes ? ` ${remainingMinutes} minute${remainingMinutes > 1 ? 's' : ''}` : ''} ago`;
            } else {
                return `${diffDays} day${diffDays > 1 ? 's' : ''} ago`;
            }

    }

        function getRandomColor() {
        const colors = ['#f72585', '#7209b7', '#3a0ca3', '#4361ee', '#4cc9f0', '#ff6b6b', '#1dd1a1', '#ff9f1a'];
        return colors[Math.floor(Math.random() * colors.length)];
    }

