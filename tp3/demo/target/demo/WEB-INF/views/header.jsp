<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html ${cookie.theme.value == 'dark' ? 'class="dark"' : ''}>
<head>
    <meta charset="UTF-8">
    <style>
        body.dark, html.dark { background-color: #121212; color: #ffffff; }
        .dark table, .dark th, .dark td { border-color: #444; }
    </style>
</head>
<body>