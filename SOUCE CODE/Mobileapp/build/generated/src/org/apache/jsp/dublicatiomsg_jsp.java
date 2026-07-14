package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class dublicatiomsg_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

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
      out.write("</head>\r\n");
      out.write("<body>\r\n");

   String message=request.getParameter("message");
                                                       if(message!=null && message.equalsIgnoreCase("Success"))
                                                       {
                                                          out.println("<script type=\"text/javascript\">");
                    out.println("alert('This APP Already Exist......!');");
                    out.println("location='appupload.jsp';");
                    out.println("</script>"); 
                                                             
                                                       }
     
   
   
      

      out.write(" \r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("<div id=\"tooplate_body_wrapper\">\r\n");
      out.write("    <div id=\"tooplate_wrapper\">\r\n");
      out.write("            \r\n");
      out.write("        <div id=\"tooplate_header\"><strong><center><b><a style=\"font-size:28px; color:#8BDAE1; font-family:Bell MT\"> SEARCH RANK FRAUD AND MALWARE DETECTION IN GOOGLE\r\n");
      out.write("         PLAY </a></b></center></strong>\r\n");
      out.write("          <div id=\"tooplate_menu\">\r\n");
      out.write("              <ul>\r\n");
      out.write("                                               <li><a href=\"index.jsp\">Home</a></li>\r\n");
      out.write("\t\t\t\t\t\t<li><a href=\"applogin.jsp\">App Login</a></li>\r\n");
      out.write("\t\t\t\t\t         <li><a href=\"appview.jsp\">App View</a></li>\r\n");
      out.write("\t\t\t\t\t\t\t<li><a href=\"index.jsp\">Log Out</a></li>\r\n");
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
      out.write("        </div> <!-- end of middle --><!-- end of forever fp services -->\r\n");
      out.write("        \r\n");
      out.write("        <div id=\"tooplate_main\">\r\n");
      out.write("          <div class=\"cleaner\">\r\n");
      out.write("            <p>&nbsp;</p>\r\n");
      out.write("         <img src=\"images/img44.jpg\"/>\r\n");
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
