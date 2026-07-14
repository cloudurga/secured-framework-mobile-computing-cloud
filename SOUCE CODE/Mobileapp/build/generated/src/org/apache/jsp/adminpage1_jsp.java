package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class adminpage1_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write("<!DOCTYPE html>\n");
      out.write("<!--[if lt IE 7 ]><html class=\"ie ie6\" lang=\"en\"> <![endif]-->\n");
      out.write("<!--[if IE 7 ]><html class=\"ie ie7\" lang=\"en\"> <![endif]-->\n");
      out.write("<!--[if IE 8 ]><html class=\"ie ie8\" lang=\"en\"> <![endif]-->\n");
      out.write("<!--[if (gte IE 9)|!(IE)]><!--><html lang=\"en\"> <!--<![endif]-->\n");
      out.write("<head>\n");
      out.write("\n");
      out.write("    <!-- Basic Page Needs\n");
      out.write("  ================================================== -->\n");
      out.write("\t<meta charset=\"utf-8\">\n");
      out.write("        <title><h3> Apps </h3></title>\n");
      out.write("\t\n");
      out.write("\t<meta name=\"author\" content=\"www.micansinfotech.com\">\n");
      out.write("\t\n");
      out.write("    <!-- Mobile Specific Metas\n");
      out.write("  ================================================== -->\n");
      out.write("\t<meta name=\"viewport\" content=\"width=device-width, initial-scale=1, maximum-scale=1\">\n");
      out.write("    \n");
      out.write("    <!-- CSS\n");
      out.write("  ================================================== -->\n");
      out.write("  \t<link rel=\"stylesheet\" href=\"css/zerogrid.css\">\n");
      out.write("\t<link rel=\"stylesheet\" href=\"css/style.css\">\n");
      out.write("    <link rel=\"stylesheet\" href=\"css/responsive.css\">\n");
      out.write("\t\n");
      out.write("\t<!--[if lt IE 8]>\n");
      out.write("       <div style=' clear: both; text-align:center; position: relative;'>\n");
      out.write("         <a href=\"http://windows.microsoft.com/en-US/internet-explorer/products/ie/home?ocid=ie6_countdown_bannercode\">\n");
      out.write("           <img src=\"http://storage.ie6countdown.com/assets/100/images/banners/warning_bar_0000_us.jpg\" border=\"0\" height=\"42\" width=\"820\" alt=\"You are using an outdated browser. For a faster, safer browsing experience, upgrade for free today.\" />\n");
      out.write("        </a>\n");
      out.write("      </div>\n");
      out.write("    <![endif]-->\n");
      out.write("    <!--[if lt IE 9]>\n");
      out.write("\t\t<script src=\"js/html5.js\"></script>\n");
      out.write("\t\t<script src=\"js/css3-mediaqueries.js\"></script>\n");
      out.write("\t<![endif]-->\n");
      out.write("\t<style>\n");
      out.write(".zoom_img img{\n");
      out.write("margin:20px;\n");
      out.write("height:50px;\n");
      out.write("width:600px;\n");
      out.write("-moz-transition:-moz-transform 0.5s ease-in; \n");
      out.write("-webkit-transition:-webkit-transform 0.5s ease-in; \n");
      out.write("-o-transition:-o-transform 0.5s ease-in;\n");
      out.write("}\n");
      out.write("\n");
      out.write(".zoom_img img:hover{\n");
      out.write("-moz-transform:scale(2); \n");
      out.write("-webkit-transform:scale(2);\n");
      out.write("-o-transform:scale(2);\n");
      out.write("}\n");
      out.write("</style>\n");
      out.write("\t\n");
      out.write("    \n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("     ");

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

      out.write("       \n");
      out.write("<div class=\"wrap-body\">\n");
      out.write("<!--------------Header--------------->\n");
      out.write("<header>\n");
      out.write("\t<div class=\"wrap-header zerogrid\">\n");
      out.write("\t  <nav>\n");
      out.write("\t\t  <div class=\"wrap-nav\">\n");
      out.write("\t\t\t\t<div class=\"menu\">\n");
      out.write("\t\t\t\t\t<ul>\n");
      out.write("\t\t\t\t\t\t<li><a href=\"index.jsp\">HOME</a></li>\n");
      out.write("\t\t\t\t\t\n");
      out.write("\t\t\t\t              <li><a href=\"adminpage1.jsp\">admin view</a></li>\n");
      out.write("\t\t\t\t\t     <li><a href=\"\">App Provider</a></li>\n");
      out.write("\t\t\t\t\t\t<li><a href=\"index.jsp\">LOG OUT</a></li>\n");
      out.write("                                               \n");
      out.write("\t\t\t\t\t</ul>\n");
      out.write("\t\t\t\t</div>\n");
      out.write("\t\t</div>\n");
      out.write("\t  </nav>\n");
      out.write("\t</div>\n");
      out.write("</header>\n");
      out.write("\n");
      out.write("<!--------------Content--------------->\n");
      out.write("<section id=\"content\">\n");
      out.write("\t<div class=\"wrap-content zerogrid\">\n");
      out.write("\t\t<div class=\"row block\">\n");
      out.write("\t\t\t<div id=\"main-content\" class=\"col-2-3\">\n");
      out.write("\t\t\t\t<div class=\"row\">\n");
      out.write("\t\t\t\t\t<div class=\"col-full\">\n");
      out.write("\t\t\t\t\t\t<div class=\"wrap-col\">\n");
      out.write("\t\t\t\t\t\t\t<article>\n");
      out.write("                                                            <h1 align=\"center\" style=\"font-family: Console, 'Hoefler Text', 'Liberation Serif', Times, 'Times New Roman', serif; font-size: 24px; color:green\">&nbsp;&nbsp;Impact &nbsp;Of &nbsp;API &nbsp;Change- &nbsp;and&nbsp; Fault-&nbsp;Proneness\n");
      out.write("&nbsp;on&nbsp; the&nbsp; User&nbsp; Ratings &nbsp;of &nbsp;Android &nbsp;Apps </h1>\n");
      out.write("                                                            <img src=\"images/img44.jpg\"/>\n");
      out.write("\t\t\t\t\t\t\t\t<div class=\"content\">&nbsp;\n");
      out.write("\t\t\t\t\t\t\t\t\t<ul class=\"button\" >\n");
      out.write("                                  <li><a href=\"userview.jsp\"><strong>APP PROVIDER DETAILS</strong></a></li>\n");
      out.write("                                \n");
      out.write("                                 <li><a href=\"appdetails.jsp\"><strong>APP DETAILS </strong></a></li>\n");
      out.write("                       \n");
      out.write("                                  <li><a href=\"frauddetails.jsp\"><strong>RANKING FRAUD DETAILS </strong></a></li>\n");
      out.write("                                  \n");
      out.write("                                   <li><a href=\"userdetails1.jsp\"><strong>USER DETAILS</strong></a></li>\n");
      out.write("                            \n");
      out.write("                                    <li><a href=\"evidence.jsp\"><strong>EVIDENCE FOR FRAUDS</strong></a></li>\n");
      out.write("                                    \n");
      out.write("                                   <li><a href=\"graph.jsp\"><strong>VIEW GRAPH FOR RANKING APPS BASED ON RATINGS</strong></a></li>\n");
      out.write("                                   \n");
      out.write("                                 </ul>\n");
      out.write("                                \n");
      out.write("\t\t\t\t\t\t\t\t</div>\n");
      out.write("\t\t\t\t\t\t\t\t\n");
      out.write("\t\t\t\t\t\t\t</article>\n");
      out.write("\t\t\t\t\t\t</div>\n");
      out.write("\t\t\t\t\t</div>\n");
      out.write("\t\t\t\t</div>\n");
      out.write("\t\t\t\t<div class=\"row\">\n");
      out.write("\t\t\t\t\t\n");
      out.write("\t\t\t\t\t<div class=\"col-1-2\">\n");
      out.write("\t\t\t\t\t\n");
      out.write("\t\t\t\t\t</div>\n");
      out.write("\t\t\t\t</div>\n");
      out.write("\t\t\t\t<div class=\"row\">\n");
      out.write("\t\t\t\t\t<div class=\"col-1-2\">\n");
      out.write("\t\t\t\t\t\t<div class=\"wrap-col\">\n");
      out.write("\t\t\t\t\t\t\t<article>\n");
      out.write("\t\t\t\t\t\t\t\t\n");
      out.write("\t\t\t\t\t\t\t\t<img src=\"images/img4.jpg\"/>\n");
      out.write("\t\t\t\t\t\t\t\t\n");
      out.write("\t\t\t\t\t\t\t</article>\n");
      out.write("\t\t\t\t\t\t</div>\n");
      out.write("\t\t\t\t\t</div>\n");
      out.write("\t\t\t\t\t<div class=\"col-1-2\">\n");
      out.write("\t\t\t\t\t\t<div class=\"wrap-col\">\n");
      out.write("\t\t\t\t\t\t\t<article>\n");
      out.write("\t\t\t\t\t\t\t\t\n");
      out.write("\t\t\t\t\t\t\t\t<img src=\"images/img5.jpg\"/>\n");
      out.write("\t\t\t\t\t\t\t\t\n");
      out.write("\t\t\t\t\t\t\t</article>\n");
      out.write("\t\t\t\t\t\t</div>\n");
      out.write("\t\t\t\t\t</div>\n");
      out.write("                    \n");
      out.write("\t\t\t\t</div>\n");
      out.write("\t\t\t</div>\n");
      out.write("\t\t\t<div id=\"sidebar\" class=\"col-1-3\">\n");
      out.write("\t\t\t\t<div class=\"wrap-col\">\n");
      out.write("\t\t\t\t\t<div class=\"box\">\n");
      out.write("\t\t\t\t\t\t<div class=\"heading\">\n");
      out.write("\t\t\t\t\t\t  <h4 class=\"title\">Connect Us</h4></div>\n");
      out.write("\t\t\t\t\t\t<div class=\"content\">\n");
      out.write("\t\t\t\t\t\t\t<div class=\"connect\">\n");
      out.write("\t\t\t\t\t\t\t\t<a href=\"#\"><img src=\"images/socials/facebook-icon.png\" title=\"facebook\"/></a><a href=\"#\"><img src=\"images/socials/google-plus-icon.png\" title=\"google plus\"/></a><a href=\"#\"><img src=\"images/socials/twitter-icon.png\" title=\"twitter\" /></a><a href=\"#\"><img src=\"images/socials/pinterest-icon.png\" title=\"pin\"/></a><a href=\"#\"><img src=\"images/socials/rss-icon.png\" title=\"rss\"/></a>\n");
      out.write("\t\t\t\t\t\t\t</div>\n");
      out.write("\t\t\t\t\t\t</div>\n");
      out.write("\t\t\t\t\t</div>\n");
      out.write("\t\t\t\t\t<div class=\"box\">\n");
      out.write("\t\t\t\t\t\t\n");
      out.write("\t\t\t\t\t\t<div class=\"content\">\n");
      out.write("\t\t\t\t\t\t\t<div class=\"post\">\n");
      out.write("\t\t\t\t\t\t\t\t<img src=\"images/img6.jpg\"/>\n");
      out.write("\t\t\t\t\t\t\t\t\n");
      out.write("\t\t\t\t\t\t\t</div>\n");
      out.write("\t\t\t\t\t\t\t<div class=\"post last\">\n");
      out.write("\t\t\t\t\t\t\t\t<img src=\"images/img1.png\"/>\n");
      out.write("\t\t\t\t\t\t\t\t\n");
      out.write("\t\t\t\t\t\t\t</div>\n");
      out.write("\t\t\t\t\t\t</div>\n");
      out.write("\t\t\t\t\t</div>\n");
      out.write("\t\t\t\t\t<div class=\"box\">\n");
      out.write("\t\t\t\t\t\t<div class=\"image\"><img src=\"images/img2.jpg\"/></div>\n");
      out.write("\t\t\t\t\t\t\n");
      out.write("\t\t\t\t\t</div>\n");
      out.write("\t\t\t\t\t\n");
      out.write("\t\t\t\t</div>\n");
      out.write("\t\t\t</div>\n");
      out.write("\t\t</div>\n");
      out.write("\t</div>\n");
      out.write("</section>\n");
      out.write("<!--------------Footer--------------->\n");
      out.write("<footer>\n");
      out.write("\t\n");
      out.write("\t<div class=\"copyright\">\n");
      out.write("\t\t<p>Copyright @ 2015  </p>\n");
      out.write("\t</div>\n");
      out.write("</footer>\n");
      out.write("\n");
      out.write("</div>\n");
      out.write("</body></html>");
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
