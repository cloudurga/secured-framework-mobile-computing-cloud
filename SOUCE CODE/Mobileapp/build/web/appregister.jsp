<%@ page import="java.text.ParseException.*"%>
<%@ page import="java.sql.*,java.lang.*,databaseconnection.*,java.text.SimpleDateFormat,java.util.*,java.io.*,javax.servlet.*, javax.servlet.http.*" %>
<%@ page import = "java.util.Date,java.text.SimpleDateFormat,java.text.ParseException"%>
 <%
 int n=0,s=0;
 Connection con=null;
	Statement st=null;
	ResultSet rs=null;
	String sql="select max(id) from pregister ";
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

<script type="text/javascript" src="js/jquery-1.3.2.min.js"></script>
<script type="text/javascript" src="js/jquery.cycle.all.min.js"></script>
<script language="JavaScript">
function validation()
{

               var us = document.f.user.value;
                var pa = document.f.pass.value;
                var ge=  document.f.gender.value;
                var da = document.f.date.value;
                var em = document.f.mail.value;
                var mo = document.f.contactno.value;
                var pl = document.f.location.value;
              
               var phoneNo = document.getElementById('contactno');
              
              if(us==0){
                   alert('plz enter user name');
                   document.f.user.focus();
                   return false;
               }if(pa==0){
                   alert('plz enter password');
                   document.f.pass.focus();
                   return false;
               } if(ge==0){
                   alert('plz enter your gender');
                   document.f.gender.focus();
                   return false;
               } if(da==0){
                   alert('plz enter your date of birth');
                   document.f.date.focus();
                   return false;
               } if(em==0){
                   alert('plz enter your mailid');
                   document.f.mail.focus();
                   return false;
               }  if(pl==0){
                   alert('plz enter your location');
                   document.f.location.focus();
                   return false;
               }
                 if(mo==0){
                   alert('plz enter user mobile no');
                   document.f.contactno.focus();
                   return false;
               }   
               
               var x = document.forms["f"]["mail"].value;
    var atpos = x.indexOf("@");
    var dotpos = x.lastIndexOf(".");
    if (atpos < 1 || dotpos < atpos + 2 || dotpos + 2 >= x.length) {
        alert("Not a valid e-mail address");
        return false;
    }
    
    if (phoneNo.value == "" || phoneNo.value == null) {
            alert("Please enter your Mobile No.");
            return false;
        }
        if (phoneNo.value.length < 10 || phoneNo.value.length > 10) {
            alert("Mobile No. is not valid, Please Enter 10 Digit Mobile No.");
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
                    <li><a href="appregister.jsp">New User Sign Up</a></li>
						<li><a href="applogin.jsp">App Login</a></li>
						<li><a href="appupload.jsp">App Upload</a></li>
                                                <li><a href="appview.jsp">App View</a></li>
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
          <center>  <p style="font-size:24px; color:#070707"><strong>Registration</strong></p>          </center>
          
                                     
                    <form action="appreginsert.jsp" name="f" method="post" onSubmit="return validation();">                                                </br>
								
        <table width="331" align="center" cellpadding="10" cellspacing="10" >
              <tr> 
                <td colspan="2" align="center"><font size="2"><b> 
                  </b></font></td>
              </tr>
              
             <tr> 
                 <td><font face="Courier New" size="+1"><strong>User Name</strong></font></td>
                <td> <input type="text" name="user" class="b"></td>
            </tr>
              <tr> 
                <td><font face="Courier New" size="+1"><strong>Password</strong></font></td>
                <td><input type="password" name="pass" class="b"></td>
              </tr>
              <tr> 
                <td><font face="Courier New" size="+1"><strong>Gender</strong></font></td>
                <td> <input type="radio" name="gender" value="Male" id="gender" >Male
             <input type="radio" name="gender" value="Female">Female</td>
              </tr>
              <tr> 
                <td><font face="Courier New" size="+1"><strong>DOB</strong></font></td>
                <td><input type="date" name="date" class="b"></td>
              </tr>
              <tr> 
                <td><font face="Courier New" size="+1"><strong>Email ID</strong></font></td>
                <td><input type="text" name="mail" class="b"></td>
              </tr>
              <tr> 
                <td><font face="Courier New" size="+1"><strong>Location</strong></font></td>
                <td><input type="text" name="location" class="b"></td>
              </tr>
              <tr> 
                <td><font face="Courier New" size="+1"><strong>MobileNo</strong></font></td>
                <td><input type="text" name="contactno" id="contactno" onkeypress="return isNumber(event)" class="b"></td>
              </tr>
              <tr>
                  <td></td>
                  <td><input type="submit" name="registration" value="SignUp" style="font-family: fantasy;width: 70px;height: 25px; background-color: #33ffff" />
          <input type="reset" name="cancel" style="font-family: fantasy;width: 70px;height: 25px; background-color: red"/></td>
       
              
              </tr>
              
             </table>
                 
                          <script type="text/javascript"> 
               function isNumber(evt) {
        evt = (evt) ? evt : window.event;
        var charCode = (evt.which) ? evt.which : evt.keyCode;
        if (charCode > 31 && (charCode < 48 || charCode > 57)) {
            alert("Please enter only Numbers.");
            return false;
        }

        return true;
    }
    </script>
                        
                        
          </form>
          
     	<%
}
catch(Exception e)
	{
		System.out.println(e);
	}
	  

  %>     
          
          
          
          
          
          </div>
        </div> 
        <p><!-- end of main --></p>
      <p>&nbsp;</p>
        <div class="cleaner"></div>
</div> <!-- end of forever wrapper -->
</div> <!-- end of forever body wrapper -->

</body>
</html>