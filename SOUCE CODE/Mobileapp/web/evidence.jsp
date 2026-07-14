<%@ page  import="java.sql.*" import="databaseconnection.*"%>
<%@ page import="java.io.*, java.util.*, javax.servlet.*" %>
<%@ page import="javax.servlet.http.*" %>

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
          <center> <h3>All  Evidence  For  Frauds</h3></center>
                 <br>
<%

String id=null,user=null,mail=null,appsoft=null,IPAddress=null,HostName=null,date=null;
try
{
Connection con = databasecon.getconnection();
Statement st = con.createStatement();
String sss = "select * from fraud where count >= 5 ";
ResultSet rs=st.executeQuery(sss);
while(rs.next())
{
       id=rs.getString("id");
	user=rs.getString("user");
      
      
         appsoft=rs.getString("upload");
       
	 IPAddress=rs.getString("IPAddress");
        HostName=rs.getString("HostName");
         date=rs.getString("date");
       
       
       
%>

	


          <p><font color="drak green">USER ID</font> &nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;&nbsp;&nbsp;<%=id%></p>
	  <p><font color="drak green">USER NAME</font>&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;&nbsp;&nbsp;<%=user%></p>
          <p><font color="drak green">APP SOFTWARE</font> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;&nbsp;&nbsp;<%=appsoft%></p>
          <p><font color="drak green">IP ADDRESS</font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;&nbsp;&nbsp;   <%=IPAddress%></p>
         <p><font color="drak green">HOST NAME</font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;&nbsp;&nbsp;   <%=HostName%></p>
          <p><font color="drak green">DATE</font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;&nbsp;&nbsp;   <%=date%></p>
            <p>----------------------------------------------------------------------------------------------</p>
	  <%

}
}
catch(Exception e)
	{
	System.out.println(e);
	}

%>
<br>     
        </div> 
        <p><!-- end of main --></p>
      <p>&nbsp;</p>
        <div class="cleaner"></div>
</div> <!-- end of forever wrapper -->
</div> <!-- end of forever body wrapper -->

</body>
</html>