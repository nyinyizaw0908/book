<%@page contentType="text/html; charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Servlet/JSP Samples</title>
</head>
<body>

<%-- メッセージの出力 --%>
<p>Hello!</p>
<p>こんにちは！</p>

<%!
  // メソッド定義（クラスレベル）
  String Hello(String name) {
    return "こんにちは " + name;
  }
%>

<%
  // 変数定義（スクリプトレット）
  String user = "izumi";
  int x = 4;
  int y = 5;
  int sum = x + y;
%>

output<br>
<%= Hello(user) %><br>
<%= sum %>
<% out.print(x*y) ; %>
<%= x * y %>

</body>
</html>