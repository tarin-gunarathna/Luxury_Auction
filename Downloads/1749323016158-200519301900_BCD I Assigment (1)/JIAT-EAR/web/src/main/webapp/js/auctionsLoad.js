$(document).ready(async () => {
    const { DateTime } = luxon;

    const response = await fetch("AuctionsLoadingServlet");
    if (response.ok) {
        const json = await response.json();
        if (json.auctions) {
            const auctions = json.auctions;

            if (auctions.length === 0) {
                $("#auctionGrid").html(`
                    <div class="no-auctions">
                        <i class="fas fa-box-open" style="font-size: 48px; margin-bottom: 15px;"></i>
                        <h3>No Active Auctions</h3>
                        <p>There are currently no auctions available. Please check back later.</p>
                    </div>
                `);
                return;
            }

            const auctionParent = $("#auctionGrid");
            auctionParent.empty();

            auctions.forEach(auction => {

                auctionParent.append(`
                    <a href="myProduct.jsp?id=${auction.id}" class="product-card">
                        <div class="image-container">
                            <img src="${auction.imageURL}" alt="${auction.title}" />
                        </div>
                        <div class="details">
                            <h3>${auction.title}</h3>
                            <p class="model">${auction.model}</p>
                            <p class="starting-price">Starting Price: <span>$${auction.startingBid}</span></p>
                        </div>
                    </a>
                `);

            });


        } else {
            console.log(json.content);
        }
    } else {
        console.log("Error: ", response.statusText);
    }
});