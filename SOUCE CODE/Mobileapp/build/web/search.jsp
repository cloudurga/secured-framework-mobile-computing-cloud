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
 <%
   String message=request.getParameter("message");
                                                       if(message!=null && message.equalsIgnoreCase("Success"))
                                                       {
                                                             out.println("<script>alert('Login  Successfully..!')</script>");
                                                              // out.println("<font color='red'><blink>Your username and password is incorrect !</blink></font>");
                                                       }
   
%>    

<body>
<%String uid = request.getParameter("uid");
session.setAttribute("uid",uid);%>
<div id="tooplate_body_wrapper">
    <div id="tooplate_wrapper">
            
        <div id="tooplate_header"><strong><center><b><a style="font-size:28px; color:#8BDAE1; font-family:Bell MT"> SEARCH RANK FRAUD AND MALWARE DETECTION IN GOOGLE
         PLAY </a></b></center></strong>
          <div id="tooplate_menu">
              <ul>
                    <li><a href="index.jsp">HOME</a></li>
                                               <li><a href="search.jsp">SEARCH</a></li>
					      <li><a href="">RATINGS</a></li>
						<li><a href="index.jsp">Log Out</a></li>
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
          <center>  <p style="font-size:24px; color:#070707">&nbsp;</p>
            <p style="font-size:24px; color:#070707">&nbsp;</p>
          </center>
          
            <form action="search1.jsp" name="f" method="get" onsubmit="return check()">
                                                                           <div align="center" class="heading"><div class="zoom_img"><h4><center><img src="images/select.png" alt=""/></center></h4></div></div>
                                                                            <br>
                                         
                                                             <table align="center">
                                                                 <tr>
                                                                 <td><p><strong> Search</strong> &nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
                                                                 <td><select name="mobiletype1" style="font-family: fantasy;width: 180px;height: 25px "/>
                                                                <option>--Select Mobile Type--</option>
                          <option>Apple</option>
                          <option>Java</option>
                          <option>Windows</option>
                          <option>Android</option>
                          <option>Blackberry</option>
                          </select>
                        </span></p></td>
                                                                 
                                                                 
                                                                 </tr>
                                                                 <tr>
                                                                     <td></td>
                                                                 <td><input type="submit" name="registration" value="Submit" style="font-family: fantasy;width: 80px;height: 25px; background-color: #33ffff" />
                                                                 
                                                                       <input type="reset" name="cancel" value="Clear" style="font-family: fantasy;width: 80px;height: 25px; background-color: red"/></td>
                                                                 </tr>
                                                             </table>    
                                                             </form>
          </div>
        </div> 
        <p><!-- end of main --></p>
      <p>&nbsp;</p>
        <div class="cleaner"></div>
</div> <!-- end of forever wrapper -->
</div> <!-- end of forever body wrapper -->

</body>
</html>