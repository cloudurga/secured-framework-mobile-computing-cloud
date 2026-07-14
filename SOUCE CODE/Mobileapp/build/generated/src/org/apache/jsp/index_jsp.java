package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class index_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("<div id=\"tooplate_body_wrapper\">\r\n");
      out.write("    <div id=\"tooplate_wrapper\">\r\n");
      out.write("            \r\n");
      out.write("        <div id=\"tooplate_header\"><strong><center><b><a style=\"font-size:28px; color:#8BDAE1; font-family:Bell MT\">An Efficient and Secured Framework for Mobile Cloud Computing</a></b></center></strong>\r\n");
      out.write("          <div id=\"tooplate_menu\">\r\n");
      out.write("              <ul>\r\n");
      out.write("                                                <li><a href=\"index.jsp\">HOME</a></li>\r\n");
      out.write("\t\t\t\t\t        <li><a href=\"userregister.jsp\">USER</a></li>\r\n");
      out.write("\t\t\t\t\t\t<li><a href=\"apphome.jsp\">APP PROVIDER</a></li>\r\n");
      out.write("\t\t\t\t\t\t<li><a href=\"controllerlogin.jsp\">CONTROLLER</a></li>\r\n");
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
      out.write("          <center>  <p style=\"font-size:24px; color:#070707\"><strong>ABSTRACT</strong></p>\r\n");
      out.write("            <p style=\"font-size:24px; color:#070707\">&nbsp;</p>\r\n");
      out.write("          </center>\r\n");
      out.write("          \r\n");
      out.write("            <p align=\"justify\" style=\"font-size:18px; color:#1F41E1; font-family:Copperplate Gothic Bold\">Fraudulent behaviors in Google Play, the most popular Android app market, fuel search rank abuse and malware proliferation. To identify malware, previous work has focused on app executable and permission analysis. In this paper, we introduce FairPlay, a novel system that discovers and leverages traces left behind by fraudsters, to detect both malware and apps subjected to search rank fraud. FairPlay correlates review activities and uniquely combines detected review relations with linguistic and behavioral signals gleaned from Google Play app data (87 K apps, 2.9 M reviews, and 2.4M reviewers, collected over half a year), in order to identify suspicious apps. FairPlay achieves over 95 percent accuracy in classifying gold standard datasets of malware, fraudulent and legitimate apps. We show that 75 percent of the identified malware apps engage in search rank fraud. FairPlay discovers hundreds of fraudulent apps that currently evade Google Bouncer's detection technology. FairPlay also helped the discovery of more than 1,000 reviews, reported for 193 apps, that reveal a new type of “coercive” review campaign: users are harassed into writing positive reviews, and install and review other apps.</p>\r\n");
      out.write("            <p>&nbsp;</p>\r\n");
      out.write("            <p>&nbsp;</p>\r\n");
      out.write("            <p>&nbsp;</p>\r\n");
      out.write("            <p>&nbsp;</p>\r\n");
      out.write("            <p>&nbsp;</p>\r\n");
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
