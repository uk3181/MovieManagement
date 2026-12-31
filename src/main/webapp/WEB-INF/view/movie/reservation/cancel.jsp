<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>MovieManagement: 예매 취소</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
	</head>
	<body>
		<h1>예매 취소</h1>
		<h2>예매 번호 입력</h2>
        <form method="get" action="/MovieManagement/movie/reservation/cancel">
			<table>
				<tr>
					<td>예매 번호</td>
					<td>
						<input
							type="text"
							name="id"
							pattern="\d+"
							title="올바르지 않은 형식의 값입니다."
						/>
					</td>
					<td><input type="submit" value="조회"/></td>
				</tr>
			</table>
		</form>
		<h2>예매 정보</h2>
		<table>
			<c:choose>
				<%-- 예매 번호에 대응되는 예매 정보가 존재하지 않을 때 --%>
				<c:when test="${empty reservation}">
					<tr>
						<td>존재하지 않는 예매 정보입니다.</td>
					</tr>
				</c:when>
				<%-- 예매 번호에 대응되는 예매 정보가 존재할 때 --%>
				<c:otherwise>
					<tr>
						<td><b>예매자 이름</b></td>
						<td>${reservation.customerName}</td>
					</tr>
					<tr>
						<td><b>영화명</b></td>
						<td>${movie.movieName}</td>
					</tr>
					<tr>
						<td><b>상영 날짜</b></td>
						<td>${screening.screenDate}</td>
					</tr>
					<tr>
						<td><b>상영관</b></td>
						<td>${screening.screenName}</td>
					</tr>
					<tr>
						<td><b>좌석</b></td>
						<td>${seat.seatName}</td>
					</tr>
					<tr>
						<td><b>예매 상태</b></td>
						<td>${reservation.reservationStatus ? 'Y' : 'N'}</td>
					</tr>
					<%-- 예매 상태가 Y이면 예매 취소 버튼을 누를 수 있게 함. --%>
					<c:if test="${reservation.reservationStatus}">
						<tr>
							<td colspan="2">
								<form method="post" action="/MovieManagement/movie/reservation/result">
									<input type="submit" name="type" value="예매 취소"/>
								</form>
							</td>
						</tr>
					</c:if>
				</c:otherwise>
			</c:choose>
		</table>
	</body>
</html>
