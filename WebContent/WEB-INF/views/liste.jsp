<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Gestion Articles</title>
    <style>
        body { font-family: sans-serif; margin: 20px; }
        table { width: 100%; border-collapse: collapse; margin-top: 10px; }
        th, td { border: 1px solid #ccc; padding: 10px; text-align: left; }
        th { background: #eee; }
        .pagination { margin-top: 15px; text-align: center; }
        .btn { padding: 5px 10px; text-decoration: none; border: 1px solid #000; color: #000; }
    </style>
</head>
<body>
    <h2>Liste des Articles</h2>
    
    <form action="articles" method="get">
        <input type="text" name="query" placeholder="Recherche..." value="${param.query}">
        <button type="submit">OK</button>
        <a href="articles">Reset</a>
    </form>

    <table>
        <tr><th>ID</th><th>Description</th><th>Marque</th><th>Prix</th><th>Actions</th></tr>
        <c:forEach var="a" items="${articles}">
            <tr>
                <td>${a.id}</td><td>${a.description}</td><td>${a.marque}</td><td>${a.prix}</td>
                <td>
                    <a href="articles?action=edit&id=${a.id}">Modifier</a> | 
                    <a href="articles?action=delete&id=${a.id}" onclick="return confirm('Sûr ?')">Supprimer</a>
                </td>
            </tr>
        </c:forEach>
    </table>

    <div class="pagination">
        <c:if test="${currentPage > 1}">
            <a href="articles?page=${currentPage - 1}" class="btn">Précédent</a>
        </c:if>
        <span> Page ${currentPage} / ${noOfPages} </span>
        <c:if test="${currentPage < noOfPages}">
            <a href="articles?page=${currentPage + 1}" class="btn">Suivant</a>
        </c:if>
    </div>
</body>
</html>