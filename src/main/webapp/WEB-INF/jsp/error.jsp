<%@ page isErrorPage="true" contentType="text/html;charset=UTF-8" language="java" %>
    <!DOCTYPE html>
    <html>

    <head>
        <title>Application Error</title>
        <style>
            body {
                font-family: Arial, sans-serif;
                text-align: center;
                margin-top: 50px;
                background-color: #fff3f3;
            }

            .error-container {
                background: white;
                border: 1px solid #ffcccc;
                padding: 30px;
                display: inline-block;
                border-radius: 8px;
                box-shadow: 0px 4px 6px rgba(0, 0, 0, 0.1);
            }

            h1 {
                color: #cc0000;
            }

            .details {
                margin-top: 20px;
                font-size: 0.9em;
                color: #555;
                text-align: left;
                background: #f9f9f9;
                padding: 10px;
                border-radius: 4px;
                overflow-x: auto;
            }
        </style>
    </head>

    <body>
        <div class="error-container">
            <h1>Oops! Something went wrong.</h1>
            <p>We encountered an unexpected error processing your request.</p>

            <div class="details">
                <p><strong>Failed URL:</strong> ${url}</p>
                <p><strong>Error Message:</strong> ${exception.message}</p>
            </div>

            <br>
            <a href="/"
                style="text-decoration:none; color: white; background: #007bff; padding: 10px 20px; border-radius: 4px;">Return
                Home</a>
        </div>
    </body>

    </html>