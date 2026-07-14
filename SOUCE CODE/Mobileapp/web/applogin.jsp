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
 <%
 if (request.getParameter("msg") != null) {
                out.println("<script>alert('Registered Sucessfully..!')</script>");
            }
        
            if (request.getParameter("msgr") != null) {
                out.println("<script>alert('Register error')</script>");
                                             } 
 if (request.getParameter("msgg") != null) {
                out.println("<script>alert('Login Sucess..!')</script>");
            }
        
            if (request.getParameter("msgrr") != null) {
                out.println("<script>alert('User Not yet activated')</script>");
                                             } 
  if (request.getParameter("msglr") != null) {
                out.println("<script>alert('Login Error')</script>");
                                             } 
 %> 
 <script type="text/javascript">

function validation()
{
var a=document.s.username.value;
if(a=="")
{
alert("Enter UserName");
document.s.username.focus();
return false;
}
var b=document.s.password.value;
if(b=="")
{
alert("Enter Password");
document.s.password.focus();
return false;
}



}
</script>
</head>
<body>
<div id="tooplate_body_wrapper">
    <div id="tooplate_wrapper">
            
        <div id="tooplate_header"><strong><center><b><a style="font-size:28px; color:#8BDAE1; font-family:Bell MT">An Efficient and Secured Framework for Mobile Cloud Computing</a></b></center></strong>
          <div id="tooplate_menu">
              <ul>
                    <li><a href="index.jsp">HOME</a></li>
					        <li><a href="userregister.jsp">USER</a></li>
						<li><a href="apphome.jsp">APP PROVIDER</a></li>
						<li><a href="controllerlogin.jsp">CONTROLLER</a></li>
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
          
           	<img src="images/img44.jpg"/>
								<div class="content">&nbsp;
									
                                   
                                  <center>  <h3 style=" font-size:24px; font-family:Gotham, 'Helvetica Neue', Helvetica, Arial, sans-serif; color:#000000">Provider Login</h3><br/></center>
                            
                                    <form name="s" action="apploginsert.jsp" method="post" onSubmit="return validation();">                            
                                      <center>   <table width="60%">
                                            
                        
                                            <tr style="height: 40px;"><td width="25%"><a style="font-size:24px; font-family:'Gill Sans', 'Gill Sans MT', 'Myriad Pro', 'DejaVu Sans Condensed', Helvetica, Arial, sans-serif; color:#090EEF  ">USER NAME</a></td>
                                              <td width="75%">
                                                <span style="font-size: 15px">
                                                <input type="text" size="20" style="height: 20px;" id="username" name="username"/>
                                              </span></td>
                                            </tr>
                                            <tr style="height: 40px;"><td><a style="font-size:24px; font-family:'Gill Sans', 'Gill Sans MT', 'Myriad Pro', 'DejaVu Sans Condensed', Helvetica, Arial, sans-serif; color:#090EEF  ">PASSWORD</a></td>
                                              <td>
                                                <span style="font-size: 15px">
                                                <input type="password" size="20" style="height: 20px;" id="password" name="password"/>
                                              </span></td>
                                            </tr>                                

                                            <tr style="height: 70px;">
                                                <td></td><td>
                                                  <span style="font-size: 18px">
                                                  <input type="submit" value="Login" style="height: 25px;width: 70px; background-color: aqua;"/>
                                                   <input type="reset" name="cancel" style="font-family: fantasy;width: 70px;height: 25px; background-color: red"/>
                                                  </span></td>
                                            </tr>
                                             <tr style="height: 40px;"><td>&nbsp;</td><td><span style="font-size: 18px">&nbsp;</span>                                               <p>NEW USER? <a href="appregister.jsp">CLICK HERE</a></p></td></tr>   

                                        </table></center>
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