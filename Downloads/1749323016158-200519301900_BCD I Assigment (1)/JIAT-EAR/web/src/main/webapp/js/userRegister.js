$(document).ready(() => {

    $("#register").click(async () => {  // Mark the function as async

        const fullname = $("#fullname").val() || null;
        const email = $("#email").val() || null;
        const password = $("#password").val() || null;

            const userDTO = {
                fullname,
                email,
                password
            }

            const response = await fetch("UserRegisterServlet", {
                method: "POST",
                body: JSON.stringify(userDTO),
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


