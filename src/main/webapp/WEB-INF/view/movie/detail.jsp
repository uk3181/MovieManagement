<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>MovieManagement: 영화 상세 및 상영 일정 조회</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
	</head>
	<body>
		<h1>영화 상세 및 상영 일정 조회</h1>
		<h2>영화 상세 정보</h2>
		<table>
			<tr>
				<td><b>영화명</b></td>
				<td>${movie.movieName}</td>
			</tr>
			<tr>
				<td><b>장르</b></td>
				<td>${movie.category}</td>
			</tr>
			<tr>
				<td><b>상영 시간</b></td>
				<td>${movie.runningTime}</td>
			</tr>
			<tr>
				<td><b>관람 등급</b></td>
				<td>${movie.rating}</td>
			</tr>
			<tr>
				<td><b>영화 소개</b></td>
				<td>${movie.description}</td>
			</tr>
		</table>
		<h2>상영 일정</h2>
		<table>
			<tr>
				<td><b>상영 날짜 및 시간</b></td>
				<td><b>상영관 이름</b></td>
				<td><b>전체 좌석 수</b></td>
				<td><b>잔여 좌석 수</b></td>
			</tr>
			<c:forEach var="screening" items="${screenings}">
				<tr>
					<td>
						<%-- 해당 상영 시간에 남은 자리가 존재하면 예매 신청 페이지로 넘어갈 수 있도록 함. --%>
						<c:if test="${screening.availableSeats > 0}">
							<a href="/MovieManagement/movie/reservation/reserve?id=${screening.screeningId}">
								${screening.screenDate}
							</a>
						</c:if>
					</td>
					<td>${screening.screenName}</td>
					<td>${screening.totalSeats}</td>
					<td>${screening.availableSeats}</td>
				</tr>
			</c:forEach>
		</table>
	</body>
</html>