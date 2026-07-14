<%@ page  import="java.sql.*" import="databaseconnection.*"%>
<%@ page import="java.io.*,java.util.*, javax.servlet.*" %>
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
                    <ul><li><a href="index.jsp">HOME</a></li>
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
          <center><strong>  <p style="font-size:24px; color:#070707; font-family:Copperplate Gothic Bold">APP DETAILS</p></strong>
           
          </center>
          
            <h3>&nbsp;</h3>
            
                                                                <img src="images/img1.png" width="229" height="224" style="position: absolute; left: 801px; top: 667px; width: 221px; height: 168px;"/><br>
                                                                
  <img src="images/img4.jpg" width="271" height="197" style="position: absolute; left: 823px; top: 989px; width: 221px; height: 168px;"/><br>   
         
<%
    String mt= request.getParameter("mobiletype1");
    session.setAttribute("mobiletype1", mt);
    String appid=null,appname=null,appdesc=null,mobiletype=null,appsoft=null;
    try
 {
Connection con4 = databasecon.getconnection();
Statement st4 = con4.createStatement();
String sss4 = "select * from upload where mobiletype='"+mt+"' ";
ResultSet rs4=st4.executeQuery(sss4);
if(rs4.next())
{
     try
 {
Connection con = databasecon.getconnection();
Statement st = con.createStatement();
String sss = "select * from upload where mobiletype='"+mt+"' ";
ResultSet rs=st.executeQuery(sss);
while(rs.next())
{
        appid=rs.getString("appid");
	appname=rs.getString("appname");

             
%>

	
          <p style="font-family:Baskerville, 'Palatino Linotype', Palatino, 'Century Schoolbook L', 'Times New Roman', serif; font-size:16px; color:#000000">APP ID:&nbsp;&nbsp;&nbsp;&nbsp;<%=appid%></p>
	  
         <p style="font-family:Baskerville, 'Palatino Linotype', Palatino, 'Century Schoolbook L', 'Times New Roman', serif; font-size:16px; color:#000000">APP NAME:&nbsp;&nbsp;&nbsp;&nbsp;<a href="viewdetails1.jsp?app=<%=appname%>"><u><%=appname%></u></a></p>
         

         <p>---------------------------------------------------------------------------------------</p>
         
         
	     <p>
	       <%

          }     
      
       
}


catch(Exception e)
	{
	System.out.println(e);
	}
  
  

}     
else
      {
     out.println("<script>alert('NO  SUCH  APPS  EXIST..!')</script>");
         //response.sendRedirect("search.jsp");
       }
} 
 
catch(Exception e4)
	{
	System.out.println(e4);
	}

     
%>  
  </p>
	     <p>&nbsp;</p>
	     <p>&nbsp;</p>
	     <p>&nbsp;</p>
	     <p>&nbsp;</p>
	     <p>&nbsp;</p>
	     <p>&nbsp;</p>
	     <p><br>
	       </p>
          </div>
        </div> 
        <p><!-- end of main --></p>
      <p>&nbsp;</p>
        <div class="cleaner"></div>
</div> <!-- end of forever wrapper -->
</div> <!-- end of forever body wrapper -->

</body>
</html>