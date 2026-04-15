<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Modifier l'article</title>
</head>
<body>
    <h1>Modifier l'article #${article.id}</h1>
    
    <form method="POST" action="articles">
        <input type="hidden" name="id" value="${article.id}" />
        
        <p>
            Description : <br>
            <input type="text" name="description" value="${article.description}" required size="50" />
        </p>
        <p>
            Marque : <br>
            <input type="text" name="marque" value="${article.marque}" />
        </p>
        <p>
            Prix : <br>
            <input type="number" name="prix" step="0.01" value="${article.prix}" required />
        </p>
        <p>
            Stock : <br>
            <input type="number" name="stock" value="${article.stock}" required />
        </p>
        
        <button type="submit">Enregistrer les modifications</button>
        <a href="articles">Annuler</a>
    </form>
</body>
</html>