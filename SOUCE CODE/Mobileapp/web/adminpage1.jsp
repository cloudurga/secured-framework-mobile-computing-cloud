<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<!-- 
	Template 2046 Blue Flame 
	by www.tooplate.com 
-->
<title>Blue Flame Template</title>
<meta name="keywords" content="" />
<meta name="description" content="" />
<link href="css/tooplate_style.css" rel="stylesheet" type="text/css" />

<link rel="stylesheet" href="css/nivo-slider.css" type="text/css" media="screen" />
<script src="js/jquery.min.js" type="text/javascript"></script>
<script src="js/jquery.nivo.slider.js" type="text/javascript"></script>

<script type="text/javascript">
$(window).load(function() {
	$('#slider').nivoSlider({
		effect:'random',
		slices:15,
		animSpeed:500,
		pauseTime:3000,
		startSlide:0, //Set starting Slide (0 index)
		directionNav:false,
		directionNavHide:false, //Only show on hover
		controlNav:false, //1,2,3...
		controlNavThumbs:false, //Use thumbnails for Control Nav
		pauseOnHover:true, //Stop animation while hovering
		manualAdvance:false, //Force manual transitions
		captionOpacity:0.8, //Universal caption opacity
		beforeChange: function(){},
		afterChange: function(){},
		slideshowEnd: function(){} //Triggers after all slides have been shown
	});
});
</script>

</head>
<body>
 <%
   String message=request.getParameter("message");
                                                       if(message!=null && message.equalsIgnoreCase("User Activated"))
                                                       {
                                                             out.println("<script>alert('User Activated..!')</script>");
                                                              // out.println("<font color='red'><blink>Your username and password is incorrect !</blink></font>");
                                                       }
   else
        if(message!=null && message.equalsIgnoreCase("Not Activated"))
       {
                out.println("<script>alert('Not Activated..!')</script>");
            }   
%>    




<div id="tooplate_body_wrapper">
    <div id="tooplate_wrapper">
            
        <div id="tooplate_header"><strong><center><b><a style="font-size:28px; color:#8BDAE1; font-family:Bell MT">An Efficient and Secured Framework for Mobile Cloud Computing</a></b></center></strong>
          <div id="tooplate_menu">
              <ul>
                    <li><a href="index.jsp">HOME</a></li>
					
				              <li><a href="adminpage1.jsp">admin view</a></li>
					     <li><a href="">App Provider</a></li>
						<li><a href="index.jsp">LOG OUT</a></li>
                </ul>    	
            </div> 
          <p><!-- end of tooplate_menu -->
          </p>
          <p>&nbsp;</p>
          <p>&nbsp;</p>
          <p>&nbsp;</p>
        </div> <!-- end of forever header -->
        
        <div id="tooplate_main_top"></div>
        <div id="tooplate_middle">
            <div id="slider">
               	<a href="#"><img src="images/slideshow/01.jpg" alt="Slide 01"  /></a>            
                <a href="#"><img src="images/slideshow/02.jpg" alt="Slide 02" /></a>
                <a href="#"><img src="images/slideshow/03.jpg" alt="Slide 03" /></a>
                               
          </div>	
        </div> <!-- end of middle --><!-- end of forever fp services -->
        
        <div id="tooplate_main">
          <div class="cleaner">
            <p>&nbsp;</p>
          <h1 align="center" style="font-family: Console, 'Hoefler Text', 'Liberation Serif', Times, 'Times New Roman', serif; font-size: 24px; color:green">&nbsp;</h1>
                                                            
			<div class="content">&nbsp;
			  <ul class="button" >
                                  <li><a href="userview.jsp"><strong>APP PROVIDER DETAILS</strong></a></li>
                                
                                 <li><a href="appdetails.jsp"><strong>APP DETAILS </strong></a></li>
                       
                                  <li><a href="frauddetails.jsp"><strong>RANKING FRAUD DETAILS </strong></a></li>
                                  
                                   <li><a href="userdetails1.jsp"><strong>USER DETAILS</strong></a></li>
                            
                                    <li><a href="evidence.jsp"><strong>EVIDENCE FOR FRAUDS</strong></a></li>
                                    
                                   <li><a href="graph.jsp"><strong>VIEW GRAPH FOR RANKING APPS BASED ON RATINGS</strong></a></li>
                                   
              </ul>
                                 
              <img src="images/images (2).jpg" width="147" height="143" style="position: absolute; left: 782px; top: 578px; width: 221px; height: 168px;"/>
                                
			  </div>
        </div> 
        <p><!-- end of main --></p>
      <p>&nbsp;</p>
        <div class="cleaner"></div>
</div> <!-- end of forever wrapper -->
</div> <!-- end of forever body wrapper -->

</body>
</html>