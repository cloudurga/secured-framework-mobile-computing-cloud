package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.text.ParseException.*;
import java.sql.*;
import java.lang.*;
import databaseconnection.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.ParseException;

public final class userregister_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.Vector _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public Object getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("  ");
 
	
	 
	Statement st = null;
	ResultSet rs1=null;
	int n=0;
	try{
		
		Class.forName("com.mysql.jdbc.Driver");	
	        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mobile","root","root");
		st=con.createStatement();
		String sql1="select max(id) from regpage1";
		
		rs1=st.executeQuery(sql1);
		if(rs1.next())
		{
		if(rs1.getInt(1)==0)
		n=1;
		else
		n=rs1.getInt(1)+1;
		
		}

      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("<!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.0 Transitional//EN\" \"http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd\">\r\n");
      out.write("<html xmlns=\"http://www.w3.org/1999/xhtml\">\r\n");
      out.write("<head>\r\n");
      out.write("<meta http-equiv=\"Content-Type\" content=\"text/html; charset=utf-8\" />\r\n");
      out.write("<!-- \r\n");
      out.write("\tTemplate 2046 Blue Flame \r\n");
      out.write("\tby www.tooplate.com \r\n");
      out.write("-->\r\n");
      out.write("<title>Blue Flame Template</title>\r\n");
      out.write("<meta name=\"keywords\" content=\"\" />\r\n");
      out.write("<meta name=\"description\" content=\"\" />\r\n");
      out.write("<link href=\"css/tooplate_style.css\" rel=\"stylesheet\" type=\"text/css\" />\r\n");
      out.write("\r\n");
      out.write("<link rel=\"stylesheet\" href=\"css/nivo-slider.css\" type=\"text/css\" media=\"screen\" />\r\n");
      out.write("<script src=\"js/jquery.min.js\" type=\"text/javascript\"></script>\r\n");
      out.write("<script src=\"js/jquery.nivo.slider.js\" type=\"text/javascript\"></script>\r\n");
      out.write("\r\n");
      out.write("<script type=\"text/javascript\">\r\n");
      out.write("$(window).load(function() {\r\n");
      out.write("\t$('#slider').nivoSlider({\r\n");
      out.write("\t\teffect:'random',\r\n");
      out.write("\t\tslices:15,\r\n");
      out.write("\t\tanimSpeed:500,\r\n");
      out.write("\t\tpauseTime:3000,\r\n");
      out.write("\t\tstartSlide:0, //Set starting Slide (0 index)\r\n");
      out.write("\t\tdirectionNav:false,\r\n");
      out.write("\t\tdirectionNavHide:false, //Only show on hover\r\n");
      out.write("\t\tcontrolNav:false, //1,2,3...\r\n");
      out.write("\t\tcontrolNavThumbs:false, //Use thumbnails for Control Nav\r\n");
      out.write("\t\tpauseOnHover:true, //Stop animation while hovering\r\n");
      out.write("\t\tmanualAdvance:false, //Force manual transitions\r\n");
      out.write("\t\tcaptionOpacity:0.8, //Universal caption opacity\r\n");
      out.write("\t\tbeforeChange: function(){},\r\n");
      out.write("\t\tafterChange: function(){},\r\n");
      out.write("\t\tslideshowEnd: function(){} //Triggers after all slides have been shown\r\n");
      out.write("\t});\r\n");
      out.write("});\r\n");
      out.write("</script>\r\n");
      out.write("\r\n");
      out.write("<script language=\"JavaScript\">\r\n");
      out.write("\r\n");
      out.write("     ");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("    function validation()\r\n");
      out.write("{\r\n");
      out.write("\r\n");
      out.write("               var us = document.f.user.value;\r\n");
      out.write("                var pa = document.f.pass.value;\r\n");
      out.write("                var ge=  document.f.gender.value;\r\n");
      out.write("                var da = document.f.date.value;\r\n");
      out.write("                var em = document.f.mail.value;\r\n");
      out.write("                var mo = document.f.contactno.value;\r\n");
      out.write("                var pl = document.f.location.value;\r\n");
      out.write("               \r\n");
      out.write("               \r\n");
      out.write("               var phoneNo = document.getElementById('contactno');\r\n");
      out.write("                \r\n");
      out.write("                \r\n");
      out.write("               if(us==0){\r\n");
      out.write("                   alert('plz enter user name');\r\n");
      out.write("\r\n");
      out.write("                   document.f.user.focus();\r\n");
      out.write("                   return false;\r\n");
      out.write("               }if(pa==0){\r\n");
      out.write("                   alert('plz enter password');\r\n");
      out.write("                   document.f.pass.focus();\r\n");
      out.write("                   return false;\r\n");
      out.write("               } if(ge==0){\r\n");
      out.write("                   alert('plz enter your gender');\r\n");
      out.write("                   document.f.gender.focus();\r\n");
      out.write("                   return false;\r\n");
      out.write("               } if(da==0){\r\n");
      out.write("                   alert('plz enter your date of birth');\r\n");
      out.write("                   document.f.date.focus();\r\n");
      out.write("                   return false;\r\n");
      out.write("               } if(em==0){\r\n");
      out.write("                   alert('plz enter your mailid');\r\n");
      out.write("                   document.f.mail.focus();\r\n");
      out.write("                   return false;\r\n");
      out.write("               }  if(pl==0){\r\n");
      out.write("                   alert('plz enter your location');\r\n");
      out.write("                   document.f.location.focus();\r\n");
      out.write("                   return false;\r\n");
      out.write("               }\r\n");
      out.write("                 if(mo==0){\r\n");
      out.write("                   alert('plz enter user mobile no');\r\n");
      out.write("                   document.f.contactno.focus();\r\n");
      out.write("                   return false;\r\n");
      out.write("               }   \r\n");
      out.write("\r\n");
      out.write("     var x = document.forms[\"f\"][\"mail\"].value;\r\n");
      out.write("    var atpos = x.indexOf(\"@\");\r\n");
      out.write("    var dotpos = x.lastIndexOf(\".\");\r\n");
      out.write("    if (atpos < 1 || dotpos < atpos + 2 || dotpos + 2 >= x.length) {\r\n");
      out.write("        alert(\"Not a valid e-mail address\");\r\n");
      out.write("        return false;\r\n");
      out.write("    }\r\n");
      out.write("    \r\n");
      out.write("    if (phoneNo.value == \"\" || phoneNo.value == null) {\r\n");
      out.write("            alert(\"Please enter your Mobile No.\");\r\n");
      out.write("            return false;\r\n");
      out.write("        }\r\n");
      out.write("        if (phoneNo.value.length < 10 || phoneNo.value.length > 10) {\r\n");
      out.write("            alert(\"Mobile No. is not valid, Please Enter 10 Digit Mobile No.\");\r\n");
      out.write("            return false;\r\n");
      out.write("        }\r\n");
      out.write("}\r\n");
      out.write("  \r\n");
      out.write("                    \r\n");
      out.write("                    \r\n");
      out.write("                    \r\n");
      out.write("        \r\n");
      out.write("   \r\n");
      out.write(" </script>\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("</head>\r\n");
      out.write("<body>\r\n");
      out.write("<div id=\"tooplate_body_wrapper\">\r\n");
      out.write("    <div id=\"tooplate_wrapper\">\r\n");
      out.write("            \r\n");
      out.write("        <div id=\"tooplate_header\"><strong><center><b><a style=\"font-size:28px; color:#8BDAE1; font-family:Bell MT\"> SEARCH RANK FRAUD AND MALWARE DETECTION IN GOOGLE\r\n");
      out.write("         PLAY </a></b></center></strong>\r\n");
      out.write("          <div id=\"tooplate_menu\">\r\n");
      out.write("              <ul>\r\n");
      out.write("                    <li><a href=\"index.html\" class=\"current\">Home</a></li>\r\n");
      out.write("                    <li><a href=\"about.html\">About Us</a></li>\r\n");
      out.write("                    <li><a href=\"blog.html\">Blog</a></li>\r\n");
      out.write("                    <li><a href=\"gallery.html\">Gallery</a></li>\r\n");
      out.write("                    <li><a href=\"contact.html\">Contact</a></li>\r\n");
      out.write("                </ul>    \t\r\n");
      out.write("            </div> \r\n");
      out.write("          <p><!-- end of tooplate_menu -->\r\n");
      out.write("          </p>\r\n");
      out.write("          <p>&nbsp;</p>\r\n");
      out.write("          <p>&nbsp;</p>\r\n");
      out.write("          <p>&nbsp;</p>\r\n");
      out.write("        </div> <!-- end of forever header -->\r\n");
      out.write("        \r\n");
      out.write("        <div id=\"tooplate_main_top\"></div>\r\n");
      out.write("        <div id=\"tooplate_middle\">\r\n");
      out.write("            <div id=\"slider\">\r\n");
      out.write("               \t<a href=\"#\"><img src=\"images/slideshow/01.jpg\" alt=\"Slide 01\"  /></a>            \r\n");
      out.write("                <a href=\"#\"><img src=\"images/slideshow/02.jpg\" alt=\"Slide 02\" /></a>\r\n");
      out.write("                <a href=\"#\"><img src=\"images/slideshow/03.jpg\" alt=\"Slide 03\" /></a>\r\n");
      out.write("                               \r\n");
      out.write("          </div>\t\r\n");
      out.write("            xx\r\n");
      out.write("        </div> <!-- end of middle --><!-- end of forever fp services -->\r\n");
      out.write("        \r\n");
      out.write("        <div id=\"tooplate_main\">\r\n");
      out.write("          <div class=\"cleaner\">\r\n");
      out.write("            <p>&nbsp;</p>\r\n");
      out.write("          <center>  <p style=\"font-size:24px; color:#070707\">&nbsp;</p>\r\n");
      out.write("          </center>\r\n");
      out.write("<div class=\"content\">&nbsp;\r\n");
      out.write("        <h3>Registration</h3>                                \r\n");
      out.write("                    <form action=\"regaction1.jsp\" name=\"f\" method=\"post\" onsubmit=\"return validation();\">                                                </br>\r\n");
      out.write("\t\t\t\t\t\t\t\t\r\n");
      out.write("        <table width=\"337\" align=\"center\" cellpadding=\"10\" cellspacing=\"10\" >\r\n");
      out.write("              \r\n");
      out.write("              <tr> \r\n");
      out.write("                 <td width=\"137\"><font face=\"Courier New\" size=\"+1\"><b><strong><a style=\"color:#091CF0; font-size:20px\">User Id</a></strong></b></font></td>\r\n");
      out.write("                <td width=\"248\"> <input type=\"text\"  name=\"id\"  class=\"b\" value=\"");
      out.print(n);
      out.write("\" ></td>\r\n");
      out.write("              </tr>\r\n");
      out.write("             <tr> \r\n");
      out.write("                 <td width=\"137\"><font face=\"Courier New\" size=\"+1\"><strong>User Name</strong></font></td>\r\n");
      out.write("                <td width=\"248\"> <input type=\"text\" name=\"user\" class=\"b\"></td>\r\n");
      out.write("            </tr>\r\n");
      out.write("              \r\n");
      out.write("              <tr> \r\n");
      out.write("                <td><font face=\"Courier New\" size=\"+1\"><strong>Password</strong></font></td>\r\n");
      out.write("                <td><input type=\"password\" name=\"pass\" class=\"b\"></td>\r\n");
      out.write("              </tr>\r\n");
      out.write("              <tr> \r\n");
      out.write("                <td><font face=\"Courier New\" size=\"+1\"><strong>Gender</strong></font></td>\r\n");
      out.write("                <td>  <input type=\"radio\" name=\"gender\" value= \"Male\" id=\"gender\" >Male\r\n");
      out.write("                      <input type=\"radio\" name=\"gender\" value=\"Female\" id=\"gender\">Female</td>\r\n");
      out.write("              </tr>\r\n");
      out.write("              <tr> \r\n");
      out.write("                <td><font face=\"Courier New\" size=\"+1\"><strong>DOB</strong></font></td>\r\n");
      out.write("                <td><input type=\"date\" name=\"date\" class=\"b\"></td>\r\n");
      out.write("              </tr>\r\n");
      out.write("              <tr> \r\n");
      out.write("                <td><font face=\"Courier New\" size=\"+1\"><strong>Email ID</strong></font></td>\r\n");
      out.write("                <td><input type=\"text\" name=\"mail\" class=\"b\"></td>\r\n");
      out.write("              </tr>\r\n");
      out.write("              <tr> \r\n");
      out.write("                <td><font face=\"Courier New\" size=\"+1\"><strong>Location</strong></font></td>\r\n");
      out.write("                <td><input type=\"text\" name=\"location\" class=\"b\"></td>\r\n");
      out.write("              </tr>\r\n");
      out.write("              <tr> \r\n");
      out.write("                <td><font face=\"Courier New\" size=\"+1\"><strong>MobileNo</strong></font></td>\r\n");
      out.write("                <td><input type=\"text\" name=\"contactno\" id=\"contactno\"class=\"b\" onkeypress=\"return isNumber(event)\"></td>\r\n");
      out.write("              </tr>\r\n");
      out.write("              <tr>\r\n");
      out.write("                  <td></td>\r\n");
      out.write("                  <td><input type=\"submit\" name=\"registration\" value=\"SignUp\" style=\"font-family: fantasy;width: 70px;height: 25px; background-color: #33ffff\" />\r\n");
      out.write("          <input type=\"reset\" name=\"cancel\" style=\"font-family: fantasy;width: 70px;height: 25px; background-color: red\"/></td>\r\n");
      out.write("       \r\n");
      out.write("              \r\n");
      out.write("              </tr>\r\n");
      out.write("              \r\n");
      out.write("             </table>\r\n");
      out.write("              \r\n");
      out.write("              <script type=\"text/javascript\"> \r\n");
      out.write("               function isNumber(evt) {\r\n");
      out.write("        evt = (evt) ? evt : window.event;\r\n");
      out.write("        var charCode = (evt.which) ? evt.which : evt.keyCode;\r\n");
      out.write("        if (charCode > 31 && (charCode < 48 || charCode > 57)) {\r\n");
      out.write("            alert(\"Please enter only Numbers.\");\r\n");
      out.write("            return false;\r\n");
      out.write("        }\r\n");
      out.write("\r\n");
      out.write("        return true;\r\n");
      out.write("    }\r\n");
      out.write("    </script>\r\n");
      out.write("          </form>\r\n");
      out.write("          \r\n");
      out.write("      ");

}
catch(Exception e)
	{
		System.out.println(e);
	}
	  

  
      out.write("    \r\n");
      out.write("          \r\n");
      out.write("          </div>\r\n");
      out.write("        </div> \r\n");
      out.write("        <p><!-- end of main --></p>\r\n");
      out.write("      <p>&nbsp;</p>\r\n");
      out.write("        <div class=\"cleaner\"></div>\r\n");
      out.write("</div> <!-- end of forever wrapper -->\r\n");
      out.write("</div> <!-- end of forever body wrapper -->\r\n");
      out.write("\r\n");
      out.write("</body>\r\n");
      out.write("</html>");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
