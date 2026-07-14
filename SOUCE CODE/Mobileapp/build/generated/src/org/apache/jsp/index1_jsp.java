package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class index1_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write("<!DOCTYPE html>\r\n");
      out.write("<!--[if lt IE 7 ]><html class=\"ie ie6\" lang=\"en\"> <![endif]-->\r\n");
      out.write("<!--[if IE 7 ]><html class=\"ie ie7\" lang=\"en\"> <![endif]-->\r\n");
      out.write("<!--[if IE 8 ]><html class=\"ie ie8\" lang=\"en\"> <![endif]-->\r\n");
      out.write("<!--[if (gte IE 9)|!(IE)]><!--><html lang=\"en\"> <!--<![endif]-->\r\n");
      out.write("<head>\r\n");
      out.write("\r\n");
      out.write("    <!-- Basic Page Needs\r\n");
      out.write("  ================================================== -->\r\n");
      out.write("\t<meta charset=\"utf-8\">\r\n");
      out.write("        <title><h3> Apps </h3></title>\r\n");
      out.write("\t\r\n");
      out.write("\t<meta name=\"author\" content=\"www.micansinfotech.com\">\r\n");
      out.write("\t\r\n");
      out.write("    <!-- Mobile Specific Metas\r\n");
      out.write("  ================================================== -->\r\n");
      out.write("\t<meta name=\"viewport\" content=\"width=device-width, initial-scale=1, maximum-scale=1\">\r\n");
      out.write("    \r\n");
      out.write("    <!-- CSS\r\n");
      out.write("  ================================================== -->\r\n");
      out.write("  \t<link rel=\"stylesheet\" href=\"css/zerogrid.css\">\r\n");
      out.write("\t<link rel=\"stylesheet\" href=\"css/style.css\">\r\n");
      out.write("    <link rel=\"stylesheet\" href=\"css/responsive.css\">\r\n");
      out.write("\t\r\n");
      out.write("\t<!--[if lt IE 8]>\r\n");
      out.write("       <div style=' clear: both; text-align:center; position: relative;'>\r\n");
      out.write("         <a href=\"http://windows.microsoft.com/en-US/internet-explorer/products/ie/home?ocid=ie6_countdown_bannercode\">\r\n");
      out.write("           <img src=\"http://storage.ie6countdown.com/assets/100/images/banners/warning_bar_0000_us.jpg\" border=\"0\" height=\"42\" width=\"820\" alt=\"You are using an outdated browser. For a faster, safer browsing experience, upgrade for free today.\" />\r\n");
      out.write("        </a>\r\n");
      out.write("      </div>\r\n");
      out.write("    <![endif]-->\r\n");
      out.write("    <!--[if lt IE 9]>\r\n");
      out.write("\t\t<script src=\"js/html5.js\"></script>\r\n");
      out.write("\t\t<script src=\"js/css3-mediaqueries.js\"></script>\r\n");
      out.write("\t<![endif]-->\r\n");
      out.write("\t\r\n");
      out.write("\t<style>\r\n");
      out.write(".zoom_img img{\r\n");
      out.write("margin:20px;\r\n");
      out.write("height:50px;\r\n");
      out.write("width:600px;\r\n");
      out.write("-moz-transition:-moz-transform 0.5s ease-in; \r\n");
      out.write("-webkit-transition:-webkit-transform 0.5s ease-in; \r\n");
      out.write("-o-transition:-o-transform 0.5s ease-in;\r\n");
      out.write("}\r\n");
      out.write("\r\n");
      out.write(".zoom_img img:hover{\r\n");
      out.write("-moz-transform:scale(2); \r\n");
      out.write("-webkit-transform:scale(2);\r\n");
      out.write("-o-transform:scale(2);\r\n");
      out.write("}\r\n");
      out.write("</style>\r\n");
      out.write("    \r\n");
      out.write("</head>\r\n");
      out.write("<body>\r\n");
      out.write("<div class=\"wrap-body\">\r\n");
      out.write("<!--------------Header--------------->\r\n");
      out.write("<header>\r\n");
      out.write("\t<div class=\"wrap-header zerogrid\">\r\n");
      out.write("\t  <nav>\r\n");
      out.write("\t\t  <div class=\"wrap-nav\">\r\n");
      out.write("\t\t\t\t<div class=\"menu\">\r\n");
      out.write("\t\t\t\t\t<ul>\r\n");
      out.write("\t\t\t\t\t\t<li><a href=\"index.jsp\">HOME</a></li>\r\n");
      out.write("\t\t\t\t\t        <li><a href=\"userregister.jsp\">USER</a></li>\r\n");
      out.write("\t\t\t\t\t\t<li><a href=\"apphome.jsp\">APP PROVIDER</a></li>\r\n");
      out.write("\t\t\t\t\t\t<li><a href=\"controllerlogin.jsp\">CONTROLLER</a></li>\r\n");
      out.write("                                               \r\n");
      out.write("\t\t\t\t\t</ul>\r\n");
      out.write("\t\t\t\t</div>\r\n");
      out.write("\t\t</div>\r\n");
      out.write("\t  </nav>\r\n");
      out.write("\t</div>\r\n");
      out.write("</header>\r\n");
      out.write("\r\n");
      out.write("<!--------------Content--------------->\r\n");
      out.write("<section id=\"content\">\r\n");
      out.write("\t<div class=\"wrap-content zerogrid\">\r\n");
      out.write("\t\t<div class=\"row block\">\r\n");
      out.write("\t\t\t<div id=\"main-content\" class=\"col-2-3\">\r\n");
      out.write("\t\t\t\t<div class=\"row\">\r\n");
      out.write("\t\t\t\t\t<div class=\"col-full\">\r\n");
      out.write("\t\t\t\t\t\t<div class=\"wrap-col\">\r\n");
      out.write("\t\t\t\t\t\t\t<article>\r\n");
      out.write("                                                            <h1 align=\"center\" style=\"font-family: Console, 'Hoefler Text', 'Liberation Serif', Times, 'Times New Roman', serif; font-size: 24px; color:green\">&nbsp;&nbsp;Impact &nbsp;Of &nbsp;API &nbsp;Change- &nbsp;and&nbsp; Fault-&nbsp;Proneness\r\n");
      out.write("&nbsp;on&nbsp; the&nbsp; User&nbsp; Ratings &nbsp;of &nbsp;Android &nbsp;Apps </h1>\r\n");
      out.write("\r\n");
      out.write("\t\t\t\t\t\t\t\t<img src=\"images/img44.jpg\"/>\r\n");
      out.write("\t\t\t\t\t\t\t\t<div class=\"content\">&nbsp;\r\n");
      out.write("\t\t\t\t\t\t\t\t\t<h3>ABSTRACT</h3>\r\n");
      out.write("\t\t\t\t\t\t\t\t\t<p>&nbsp;</p>\r\n");
      out.write("\t\t\t\t\t\t\t\t\t<p align=\"justify\" style=\"font-family: Cambria, 'Hoefler Text', 'Liberation Serif', Times, 'Times New Roman', serif; font-size: 18px; \"> Ranking fraud in the mobile App market refers to fraudulent or deceptive activities which have a purpose of bumping up the Apps in the popularity list.Indeed, it becomes more and more frequent for App developers to use shady means, such as inflating their Apps’ sales or posting phony App ratings, to commit ranking fraud.Specifically, we first propose to accurately locate the ranking fraud by mining the active periods, namely leading sessions, of mobil Apps.Furthermore, we investigate three types of evidences, i.e., ranking based evidences, rating based evidences and review based evidences, by modeling Apps’ ranking, rating and review behaviorsthrough statistical hypotheses tests.</p>\r\n");
      out.write("\t\t\t\t\t\t\t\t</div>\r\n");
      out.write("\t\t\t\t\t\t\t\t\r\n");
      out.write("\t\t\t\t\t\t\t</article>\r\n");
      out.write("\t\t\t\t\t\t</div>\r\n");
      out.write("\t\t\t\t\t</div>\r\n");
      out.write("\t\t\t\t</div>\r\n");
      out.write("\t\t\t\t<div class=\"row\">\r\n");
      out.write("\t\t\t\t\t\r\n");
      out.write("\t\t\t\t\t<div class=\"col-1-2\">\r\n");
      out.write("\t\t\t\t\t\r\n");
      out.write("\t\t\t\t\t</div>\r\n");
      out.write("\t\t\t\t</div>\r\n");
      out.write("\t\t\t\t<div class=\"row\">\r\n");
      out.write("\t\t\t\t\t<div class=\"col-1-2\">\r\n");
      out.write("\t\t\t\t\t\t<div class=\"wrap-col\">\r\n");
      out.write("\t\t\t\t\t\t\t<article>\r\n");
      out.write("\t\t\t\t\t\t\t\t\r\n");
      out.write("\t\t\t\t\t\t\t\t<img src=\"images/img4.jpg\"/>\r\n");
      out.write("\t\t\t\t\t\t\t\t\r\n");
      out.write("\t\t\t\t\t\t\t</article>\r\n");
      out.write("\t\t\t\t\t\t</div>\r\n");
      out.write("\t\t\t\t\t</div>\r\n");
      out.write("\t\t\t\t\t<div class=\"col-1-2\">\r\n");
      out.write("\t\t\t\t\t\t<div class=\"wrap-col\">\r\n");
      out.write("\t\t\t\t\t\t\t<article>\r\n");
      out.write("\t\t\t\t\t\t\t\t\r\n");
      out.write("\t\t\t\t\t\t\t\t<img src=\"images/img5.jpg\"/>\r\n");
      out.write("\t\t\t\t\t\t\t\t\r\n");
      out.write("\t\t\t\t\t\t\t</article>\r\n");
      out.write("\t\t\t\t\t\t</div>\r\n");
      out.write("\t\t\t\t\t</div>\r\n");
      out.write("                    \r\n");
      out.write("\t\t\t\t</div>\r\n");
      out.write("\t\t\t</div>\r\n");
      out.write("\t\t\t<div id=\"sidebar\" class=\"col-1-3\">\r\n");
      out.write("\t\t\t\t<div class=\"wrap-col\">\r\n");
      out.write("\t\t\t\t\t<div class=\"box\">\r\n");
      out.write("\t\t\t\t\t\t<div class=\"heading\">\r\n");
      out.write("\t\t\t\t\t\t  <h4 class=\"title\">Connect Us</h4></div>\r\n");
      out.write("\t\t\t\t\t\t<div class=\"content\">\r\n");
      out.write("\t\t\t\t\t\t\t<div class=\"connect\">\r\n");
      out.write("\t\t\t\t\t\t\t\t<a href=\"#\"><img src=\"images/socials/facebook-icon.png\" title=\"facebook\"/></a><a href=\"#\"><img src=\"images/socials/google-plus-icon.png\" title=\"google plus\"/></a><a href=\"#\"><img src=\"images/socials/twitter-icon.png\" title=\"twitter\" /></a><a href=\"#\"><img src=\"images/socials/pinterest-icon.png\" title=\"pin\"/></a><a href=\"#\"><img src=\"images/socials/rss-icon.png\" title=\"rss\"/></a>\r\n");
      out.write("\t\t\t\t\t\t\t</div>\r\n");
      out.write("\t\t\t\t\t\t</div>\r\n");
      out.write("\t\t\t\t\t</div>\r\n");
      out.write("\t\t\t\t\t<div class=\"box\">\r\n");
      out.write("\t\t\t\t\t\t\r\n");
      out.write("\t\t\t\t\t\t<div class=\"content\">\r\n");
      out.write("\t\t\t\t\t\t\t<div class=\"post\">\r\n");
      out.write("\t\t\t\t\t\t\t\t<img src=\"images/img6.jpg\"/>\r\n");
      out.write("\t\t\t\t\t\t\t\t\r\n");
      out.write("\t\t\t\t\t\t\t</div>\r\n");
      out.write("\t\t\t\t\t\t\t<div class=\"post last\">\r\n");
      out.write("\t\t\t\t\t\t\t\t<img src=\"images/img1.png\"/>\r\n");
      out.write("\t\t\t\t\t\t\t\t\r\n");
      out.write("\t\t\t\t\t\t\t</div>\r\n");
      out.write("\t\t\t\t\t\t</div>\r\n");
      out.write("\t\t\t\t\t</div>\r\n");
      out.write("\t\t\t\t\t<div class=\"box\">\r\n");
      out.write("\t\t\t\t\t\t<div class=\"image\"><img src=\"images/img2.jpg\"/></div>\r\n");
      out.write("\t\t\t\t\t\t\r\n");
      out.write("\t\t\t\t\t</div>\r\n");
      out.write("\t\t\t\t\t\r\n");
      out.write("\t\t\t\t</div>\r\n");
      out.write("\t\t\t</div>\r\n");
      out.write("\t\t</div>\r\n");
      out.write("\t</div>\r\n");
      out.write("</section>\r\n");
      out.write("<!--------------Footer--------------->\r\n");
      out.write("<footer>\r\n");
      out.write("\t\r\n");
      out.write("\t<div class=\"copyright\">\r\n");
      out.write("\t\t<p>Copyright @ 2015  </p>\r\n");
      out.write("\t</div>\r\n");
      out.write("</footer>\r\n");
      out.write("\r\n");
      out.write("</div>\r\n");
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
