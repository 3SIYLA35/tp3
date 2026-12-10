<%@ page contentType="text/html; charset=UTF-8" %>
<%
    String ctx = request.getContextPath();
    String themeVal = "";
    if (request.getCookies() != null) {
        for (jakarta.servlet.http.Cookie c : request.getCookies()) {
            if ("theme".equals(c.getName())) {
                themeVal = c.getValue();
            }
        }
    }
%>
<style>
    body { font-family: Arial, sans-serif; margin: 24px; background: #ffffff; color: #111111; }
    body.dark { background: #181818; color: #f0f0f0; }
    a { color: #0b57d0; }
    body.dark a { color: #8ab4f8; }
    table { border-collapse: collapse; width: 100%; margin-top: 12px; }
    th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
    .rupture { color: #c62828; font-weight: bold; }
    .flash { padding: 10px; background: #e8f4fd; border-left: 4px solid #0b57d0; margin: 12px 0; color: #111; }
    .erreur { color: #c62828; font-size: 0.9em; }
    .inline-form { display: inline; }
</style>
<script>
    if (window.location.search.indexOf("theme=dark") !== -1) {
        document.cookie = "theme=dark; path=/";
    }
</script>
