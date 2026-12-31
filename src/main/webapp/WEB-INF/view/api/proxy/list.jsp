<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>API: 프록시 목록 조회</title>
	</head>
	<body>
		<h1>프록시 목록 조회</h1>
		<table>
			<c:choose>
				<%-- 프록시 목록이 비어있을 때 --%>
				<c:when test="${empty proxies}">
					<tr>
						<td>프록시 목록이 비어 있습니다.</td>
					</tr>
				</c:when>
				<%-- 프록시 목록이 비어있지 않을 때 --%>
				<c:otherwise>
					<tr>
						<td><b>프록시 번호</b></td>
						<td><b>프록시 이름</b></td>
						<td><b>실행 시점</b></td>
						<td><b>프록시 내용</b></td>
					</tr>
					<c:forEach var="proxy" items="${proxies}">
						<tr>
							<td>${proxy.proxyId}</td>
							<td>${proxy.proxyName}</td>
							<td>${proxy.executeDate}</td>
							<td>${proxy.proxyContent}</td>
						</tr>
					</c:forEach>
				</c:otherwise>
			</c:choose>
		</table>
	</body>
</html>
