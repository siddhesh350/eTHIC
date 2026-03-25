

<html>
<head>
    <title>Account Details</title>

    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: 'Segoe UI', sans-serif;
            background: linear-gradient(135deg, #0f2027, #203a43, #2c5364);
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .card {
            background: #1c1c1c;
            border-radius: 15px;
            padding: 30px;
            width: 380px;
            color: #f5f5f5;
            box-shadow: 0 10px 25px rgba(0, 0, 0, 0.5);
            border: 1px solid rgba(255, 165, 0, 0.3);
        }

        .title {
            text-align: center;
            margin-bottom: 25px;
            font-size: 24px;
            color: #ffa500;
        }

        .row {
            margin: 15px 0;
            font-size: 18px;
            display: flex;
            justify-content: space-between;
            border-bottom: 1px solid rgba(255,255,255,0.1);
            padding-bottom: 8px;
        }

        .label {
            color: #bbbbbb;
        }

        .value {
            font-weight: bold;
            color: #ffffff;
        }

        .balance {
            color: #00ff9d;
            font-size: 20px;
            text-shadow: 0 0 5px rgba(0,255,157,0.7);
        }

        .card:hover {
            transform: translateY(-5px);
            transition: 0.3s ease;
            box-shadow: 0 15px 35px rgba(255, 165, 0, 0.3);
        }
    </style>
</head>

<body>

<div class="card">
    <div class="title"> Account Details</div>

    <div class="row">
        <span class="label">Name</span>
        <span class="value">${userObj.name}</span>
    </div>

    <div class="row">
        <span class="label">Account No</span>
        <span class="value">${userObj.acc_no}</span>
    </div>

    <div class="row">
        <span class="label">Balance</span>
        <span class="value balance"> ${userObj.balance}</span>
    </div>

</div>

</body>
</html>