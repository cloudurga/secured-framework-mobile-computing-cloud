<%@ page import="java.text.ParseException.*"%>
<%@ page import="java.sql.*,java.lang.*,databaseconnection.*,java.text.SimpleDateFormat,java.util.*,java.io.*,javax.servlet.*, javax.servlet.http.*" %>
<%@ page import = "java.util.Date,java.text.SimpleDateFormat,java.text.ParseException"%>
 <%
 int n=0,s=0;
 Connection con=null;
	Statement st=null;
	ResultSet rs=null;
	String sql="select max(appid) from upload ";
	try
	{

			Class.forName("com.mysql.jdbc.Driver");	
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mobile","root","root");
	                st=con.createStatement();
		rs=st.executeQuery(sql);
		if(rs.next())
		{
		if(rs.getInt(1)==0)
		n=1;
		else
		n=rs.getInt(1)+1;
		session.setAttribute( "appid", n );
		
		}
	//out.print(n);
	
	%>
        <%
}
catch(Exception e)
	{
		System.out.println(e);
	}
	  

  %>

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
                    <li><a href="index.jsp">Home</a></li>
						<li><a href="applogin.jsp">App Login</a></li>
					         <li><a href="appview.jsp">App View</a></li>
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
          <center>  <p style="font-size:24px; color:#066CF7"><strong>APPS Upload</strong></p>
            <p style="font-size:24px; color:#070707">&nbsp;</p>
          </center>
          
            <form action="file1.jsp" enctype="multipart/form-data" method="post" name="form" onsubmit="return validation();">
                      
                      <!--<p><span style="font-size: medium"><strong>APP ID</strong> &nbsp; &nbsp;&nbsp;&nbsp;    &nbsp;
                        <input type="text" name="appid" id="appid" style="font-family: fantasy;width: 180px;height: 25px "/>
                      </span></p>-->
                   <center>   <table width="668" height="457">
                          
                          
                           <tr>
                              
                         <td> <p> <span style="font-size:18px; color:#EF0B0F"><strong>APP NAME</strong>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </td>
                                      <td><input type="text" id="appname" name="appname"   style="font-family: fantasy;width: 180px;height: 25px"/>
                      </span></p></td>
                          </tr>
                          <tr>
                          <td><p><span style="font-size:18px; color:#EF0B0F"><strong>APP DESC</strong>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;   &nbsp;  </td>
                          <td> <input type="text" name="appdesc"  style="font-family: fantasy;width: 180px;height: 25px"/>
                             <!-- <td width="200" class="appdesc"  name="appdesc"><textarea rows="2" cols="22" name="desc"></textarea></td>-->
                      </span></p></td>
                      
                          </tr>
                          <tr>
                          <td> <p><span style="font-size:18px; color:#EF0B0F"><strong>MOBILE TYPE</strong> &nbsp;&nbsp;&nbsp;&nbsp;</td> 
                          <td><select name="mobiletype" style="font-family: fantasy;width: 180px;height: 25px "/>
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
                        
                          <td><p  class="uploadfile"><span style="font-size:18px; color:#EF0B0F"><strong>APP SOFTWARE   </strong></td>
                                          <td> <input type="file" id="uploadfile"  name="uploadfile"   style="font-family: fantasy;width: 180px;height: 25px"/>
                        </strong></span></p></td>
                          </tr>
                         <tr>
                          <td> <p><span style="font-size:18px; color:#EF0B0F"><strong>APP FILETYPE </strong> &nbsp;&nbsp;&nbsp;&nbsp;</td> 
                          <td><select name="type" style="font-family: fantasy;width: 180px;height: 25px "/>
                          <option>--Select File Type--</option>
                          <option>exe</option>
                          <option>html</option>
                          <option>txt</option>
                        
                          </select>
                        </span></p></td>
                          </tr>
                      <!-- <tr>
                        
                          <td><p><span style="font-size: medium">APP FILETYPE  <strong></td>
                                          <td> <input type="text"  name="type"   style="font-family: fantasy;width: 180px;height: 25px"/>
                        </strong></span></p></td>
                     </tr>-->
                          <tr>
                              <td></td>
                              <td><input type="submit" name="upload" value="upload" style="font-family: fantasy;width: 80px;height: 25px; background-color: #33ffff" />
                        <input type="reset" name="cancel" style="font-family: fantasy;width: 80px;height: 25px; background-color: red"/></td>
                      </tr>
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