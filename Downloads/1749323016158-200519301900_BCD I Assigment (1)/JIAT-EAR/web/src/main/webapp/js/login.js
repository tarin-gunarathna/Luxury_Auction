$(document).ready(() => {

    $("#loginAction").click(async () => {  // Mark the function as async
 console.log('125632');
        const email = $("#logInEmail").val() || null;
        const password = $("#logInPassword").val() || null;

        const data = {
            email,
            password
        }

        const response = await fetch("LoginServlet", {
            method: "POST",
            body: JSON.stringify(data),
            headers: {
                "Content-Type": "application/json"
            }
        });

        if (response.ok) {
            const json = await response.json();
            if (json.success) {
                window.location = "home.jsp";
            } else {
                console.log(json.content);
            }
        } else {
            console.log("Error: ", response.statusText);
        }

    });
});


