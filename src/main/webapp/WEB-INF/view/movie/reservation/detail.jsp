<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>MovieManagement: 예매 내역 조회</title>
		<script src="${pageContext.request.contextPath}/js/movie/reservation/detail.js" defer>
		</script>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
	</head>
	<body>
		<h1>예매 내역 조회</h1>
		<h2>예매 정보 입력</h2>
		<form method="get" action="/MovieManagement/movie/reservation/detail">
			<table>
				<tr>
					<td>
						<select id="dataTypeSelect" name="dataType">
							<option value="예매 번호">예매 번호</option>
							<option value="예매자 이름">예매자 이름</option>
							<option value="연락처">연락처</option>
						</select>
					</td>
					<td>
						<input
							id="dataInput"
							type="text"
							name="data"
							pattern="\d+"
							title="올바른 않은 형식의 값입니다."
						/>
						</td>
					<td><input type="submit" value="조회"/></td>
				</tr>
			</table>
		</form>
        <h2>예매 정보</h2>
		<c:choose>
			<%-- 예매 번호/예매자 이름/연락처에 대응되는 예매 정보가 존재하지 않을 때 --%>
			<c:when test="${empty reservations}">
				<table>
					<tr>
						<td>존재하지 않는 예매 정보입니다.</td>
					</tr>
				</table>
			</c:when>
			<%-- 예매 번호/예매자 이름/연락처에 대응되는 예매 정보가 존재할 때 --%>
			<c:otherwise>
				<c:forEach var="i" begin="0" end="${dataCount - 1}" step="1">
					<table>
						<tr>
							<td><b>예매자 이름</b></td>
							<td>${reservations[i].customerName}</td>
						</tr>
						<tr>
							<td><b>연락처</b></td>
							<td>${reservations[i].phone}</td>
						</tr>
						<tr>
							<td><b>영화명</b></td>
							<td>${movies[i].movieName}</td>
						</tr>
						<tr>
							<td><b>상영 날짜</b></td>
							<td>${screenings[i].screenDate}</td>
						</tr>
						<tr>
							<td><b>상영관</b></td>
							<td>${screenings[i].screenName}</td>
						</tr>
						<tr>
							<td><b>좌석</b></td>
							<td>${seats[i].seatName}</td>
						</tr>
						<tr>
							<td><b>결제 수단</b></td>
							<td>${reservations[i].paymentMethod}</td>
						</tr>
						<tr>
							<td><b>예매 상태</b></td>
							<td>${reservations[i].reservationStatus ? 'Y' : 'N'}</td>
						</tr>
					</table>
				</c:forEach>
			</c:otherwise>
		</c:choose>
	</body>
</html>
