<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <meta name="description" content="">
    <meta name="author" content="">
    <link rel="shortcut icon" href="assets/ico/favicon.ico">
    
    <%
        // Set the dynamic page title
        String title = (String) request.getAttribute("title");
        if (title == null) {
            title = "Homepage";
        }
    %>
    <title><%= title %></title>
    
    <link href="assets/css/bootstrap.css" rel="stylesheet">
    <link href="assets/css/style.css" rel="stylesheet">
    <link href="assets/css/font-awesome.min.css" rel="stylesheet">
    <script src="assets/js/jquery.min.js"></script> <!-- Required before Bootstrap JS -->
    <script src="assets/js/bootstrap.min.js"></script> <!-- Bootstrap JS for navbar toggle -->
    <script src="assets/js/modernizr.js"></script>
</head>

<body>
    <div class="navbar navbar-default navbar-fixed-top" role="navigation">
        <div class="container">
            <div class="navbar-header">
                <button type="button" class="navbar-toggle" data-toggle="collapse" data-target=".navbar-collapse">
                    <span class="sr-only">Toggle navigation</span>
                    <span class="icon-bar"></span>
                    <span class="icon-bar"></span>
                    <span class="icon-bar"></span>
                </button>
                <a class="navbar-brand" href="index.html">SOLID.</a>
            </div>
            <div class="navbar-collapse collapse navbar-right">
                <ul class="nav navbar-nav">
                    <li><a href="<%= request.getContextPath() %>/home?page=home">HOME</a></li>
                    <li class="active"><a href="<%= request.getContextPath() %>/home?page=listusers">LIST USERS</a></li>
                    <li><a href="<%= request.getContextPath() %>/Site?page=adduser">ADD USER</a></li>
                </ul>
            </div>
        </div>
    </div>
    
    <!-- Add your page content here -->
    <!-- *****************************************************************************************************************
	 BLUE WRAP
	 ***************************************************************************************************************** -->
	<div id="blue">
	    <div class="container">
			<div class="row">
				<h3>Portfolio.</h3>
			</div><!-- /row -->
	    </div> <!-- /container -->
	</div><!-- /blue -->

	<!-- *****************************************************************************************************************
	 TITLE & CONTENT
	 ***************************************************************************************************************** -->

	
    
</body>

