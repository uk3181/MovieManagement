<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>MovieManagement: 영화 목록 조회</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
	</head>
	<body>
		<h1>영화 목록 조회</h1>
        <%-- 검색 조건 적용 --%>
        <form method="get" action="/MovieManagement/movie/list">
	        <table>
	            <tr>
                    <td>영화 장르</td>
                    <td><input type="text" name="category"/></td>
                    <td rowspan="3"><input type="submit" value="적용"/></td>
	            </tr>
                <tr>
                	<td>영화명</td>
                	<td><input type="text" name="name"/></td>
                </tr>
                <tr>
                	<td>관람 등급</td>
                    <td><input type="text" name="rating"/></td>
                </tr>
	        </table>
        </form>

        <h2>영화 목록</h2>
        <table>
            <tr>
                <td><b>영화명</b></td>
                <td><b>장르</b></td>
                <td><b>관람 등급</b></td>
            </tr>
            <c:forEach var="movie" items="${movies}">
                <tr>
                    <td>
                        <%-- 영화명을 클릭하면 해당 영화의 세부 정보를 보여주는 페이지로 넘어감. --%>
                    	<a href="/MovieManagement/movie/detail?id=${movie.movieId}">
                        	${movie.movieName}
                        </a>
                    </td>
                    <td>${movie.category}</td>
                    <td>${movie.rating}</td>
                </tr>
            </c:forEach>
        </table>
	</body>
</html>