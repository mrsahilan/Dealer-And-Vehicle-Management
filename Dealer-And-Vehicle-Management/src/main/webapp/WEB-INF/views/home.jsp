<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Dealer & Vehicle Management</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <!-- Font Awesome CDN -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

    <style>
        /* Reset styles */
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        body {
            background-color: #f5f7fa;
            display: flex;
            flex-direction: column;
            min-height: 100vh;
        }

        /* Header Section */
        header {
            background-color: #0078D7;
            color: #fff;
            padding: 35px 0;
            text-align: center;
            box-shadow: 0px 4px 8px rgba(0, 0, 0, 0.1);
            position: relative;
        }

        header h1 {
            font-size: 36px;
            font-weight: bold;
            margin-bottom: 8px;
        }

        header p {
            font-size: 17px;
            opacity: 0.95;
        }

        /* Wave Background */
        .wave-bg {
            position: absolute;
            bottom: -1px;
            left: 0;
            width: 100%;
        }

        /* Welcome Message Section */
        .welcome-message {
            text-align: center;
            padding: 25px 20px;
            font-size: 18px;
            color: #333;
            max-width: 850px;
            margin: 25px auto;
            background-color: #ffffff;
            border-radius: 12px;
            box-shadow: 0px 5px 15px rgba(0, 0, 0, 0.1);
            line-height: 1.6;
        }

        .highlight {
            color: #0078D7;
            font-weight: bold;
        }

        /* Main Section */
        .container {
            flex: 1;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 30px;
        }

        .card-container {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 25px;
            width: 100%;
            max-width: 1000px;
        }

        /* Card Styling */
        .card {
            background: #fff;
            padding: 25px;
            border-radius: 15px;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
            text-align: center;
            transition: all 0.3s ease-in-out;
            cursor: pointer;
        }

        .card:hover {
            transform: translateY(-8px);
            box-shadow: 0 10px 20px rgba(0, 0, 0, 0.2);
        }

        .card i {
            font-size: 55px;
            color: #0078D7;
            margin-bottom: 15px;
        }

        .card h3 {
            font-size: 22px;
            margin-bottom: 10px;
            color: #333;
        }

        .card p {
            font-size: 15px;
            color: #666;
        }

        /* Footer */
        footer {
            background-color: #0078D7;
            color: white;
            text-align: center;
            padding: 20px;
            font-size: 15px;
            margin-top: auto;
        }

        footer a {
            color: #fff;
            font-weight: bold;
            text-decoration: none;
        }

        footer a:hover {
            text-decoration: underline;
        }

        /* Responsive */
        @media (max-width: 600px) {
            header h1 {
                font-size: 26px;
            }

            .card i {
                font-size: 45px;
            }
        }
    </style>
</head>
<body>

<!-- Header -->
<header>
    <h1><i class="fas fa-car"></i> Dealer & Vehicle Management</h1>
    <p>Manage Dealers, Vehicles, and Payments Efficiently</p>

    <!-- Constant Wave Background -->
    <svg class="wave-bg" viewBox="0 0 1440 320">
        <path fill="#ffffff44" fill-opacity="0.6"
              d="M0,64L48,101.3C96,139,192,213,288,213.3C384,213,480,139,576,138.7C672,139,768,213,864,224C960,235,1056,181,1152,149.3C1248,117,1344,107,1392,101.3L1440,96L1440,0L1392,0C1344,0,1248,0,1152,0C1056,0,960,0,864,0C768,0,672,0,576,0C480,0,384,0,288,0C192,0,96,0,48,0L0,0Z">
        </path>
    </svg>
</header>

<!-- Welcome Message -->
<div class="welcome-message">
    Welcome to the <span class="highlight">Dealer & Vehicle Management System</span> 🚗  
    This platform enables you to <strong>manage dealers, vehicles, and payments</strong> seamlessly.  
    Whether you're registering a new dealer, updating vehicle information, or processing payments —  
    our system provides an <span class="highlight">efficient, secure, and user-friendly</span> experience.
</div>

<!-- Main Content -->
<div class="container">
    <div class="card-container">

        <!-- Dealer Management -->
        <div class="card" onclick="location.href='/dealers'">
            <i class="fas fa-user-tie"></i>
            <h3>Dealer Management</h3>
            <p>Add, update, delete, and view all registered dealers.</p>
        </div>

        <!-- Vehicle Management -->
        <div class="card" onclick="location.href='/vehicles'">
            <i class="fas fa-truck-monster"></i>
            <h3>Vehicle Management</h3>
            <p>Manage all vehicle information with ease.</p>
        </div>

        <!-- Payment Management -->
        <div class="card" onclick="location.href='/payments'">
            <i class="fas fa-credit-card"></i>
            <h3>Payment Management</h3>
            <p>Track, update, and view all payment details.</p>
        </div>

    </div>
</div>

<!-- Footer -->
<footer>
    &copy; 2025 Dealer & Vehicle Management | Built with ❤️ by <a href="#">Sahil</a>
</footer>

</body>
</html>
