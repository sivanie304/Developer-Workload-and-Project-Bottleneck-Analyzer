```jsp
<!DOCTYPE html>
<html>
<head>
    <title>Login - Developer Workload Analyzer</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

    <style>
        body {
            margin: 0;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            background: #101c36;
            font-family: Arial, sans-serif;
        }

        .login-container {
            width: 350px;
            padding: 35px;
            background: white;
            border-radius: 12px;
            box-shadow: 0 8px 25px rgba(0, 0, 0, 0.3);
        }

        .login-container h2 {
            text-align: center;
            color: #172b4d;
            margin-bottom: 8px;
        }

        .login-container .subtitle {
            text-align: center;
            color: #777;
            margin-bottom: 30px;
        }

        .login-container label {
            display: block;
            margin-bottom: 8px;
            color: #333;
            font-weight: bold;
        }

        .login-container input {
            width: 100%;
            padding: 11px;
            margin-bottom: 20px;
            border: 1px solid #ccc;
            border-radius: 6px;
            box-sizing: border-box;
        }

        .login-container input:focus {
            outline: none;
            border-color: #2563eb;
        }

        .login-container button {
            width: 100%;
            padding: 12px;
            background: #2563eb;
            color: white;
            border: none;
            border-radius: 6px;
            font-size: 16px;
            cursor: pointer;
        }

        .login-container button:hover {
            background: #1d4ed8;
        }

        .error-message {
            color: red;
            text-align: center;
        }

        .password-option {
            display: flex;
            align-items: center;
            gap: 8px;
            margin-top: -10px;
            margin-bottom: 20px;
            font-size: 13px;
            color: #555;
        }

        .password-option input {
            width: auto;
            margin: 0;
        }
    </style>
</head>

<body>

    <div class="login-container">

        <h2>Developer Workload Analyzer</h2>

        <p class="subtitle">Sign in to continue</p>

        <form action="${pageContext.request.contextPath}/login"
              method="post">

            <label>Email Address</label>

            <input type="email"
                   name="email"
                   placeholder="Enter your email"
                   required>

            <label>Password</label>

            <input type="password"
                   name="password"
                   id="password"
                   placeholder="Enter your password"
                   required>

            <div class="password-option">
                <input type="checkbox"
                       id="showPassword"
                       onclick="togglePassword()">

                <label for="showPassword">Show Password</label>
            </div>

            <button type="submit">Login</button>

        </form>

        <p class="error-message">${error}</p>

    </div>

    <script>
        function togglePassword() {

            var passwordField = document.getElementById("password");

            if (passwordField.type === "password") {
                passwordField.type = "text";
            } else {
                passwordField.type = "password";
            }
        }
    </script>

</body>
</html>
