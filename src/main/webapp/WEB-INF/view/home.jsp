<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>MovieManagement</title>
		<script src="${pageContext.request.contextPath}/js/home.js" defer>
		</script>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/home.css">
	</head>
	<body>
		<h1>MovieManagement</h1>
        <h2>영화관 예매 및 좌석 관리 서비스</h2>
        <iframe class="MovieFrame" id="movieFrame"
        	src="/MovieManagement/movie/list"
            width="100%"
            height="85%"
        >
        </iframe>
		<%-- 3개의 메뉴 버튼 --%>
		<button type="button" class="MenuButton" id="reserveMenuButton">예매</button>
		<button type="button" class="MenuButton" id="reservationMenuButton">예매 내역 조회</button>
		<button type="button" class="MenuButton" id="cancelMenuButton">예매 취소</button>
	</body>
</html>