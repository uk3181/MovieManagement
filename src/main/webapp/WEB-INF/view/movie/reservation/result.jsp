<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>MovieManagement: 예매 신청 결과</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
	</head>
	<body>
		<h1>예매 신청 결과</h1>
		<h2>예매 정보</h2>
		<table>
			<c:choose>
				<%-- 예매 신청 시 필수 항목 누락일 때 --%>
				<c:when test="${type == 'reserve' and empty reservation}">
					<tr>
						<td><b>입력되지 않은 항목이 존재합니다.</b></td>
					</tr>
				</c:when>
				<%-- 예매 신청 중 데이터 처리 관련 문제가 발생했을 때 --%>
				<c:when test="${type == 'reserve' and not reserved}">
					<tr>
						<td><b>예매 중 문제가 발생했습니다.</b></td>
					</tr>
				</c:when>
				<%-- 입력된 예매 번호에 대응되는 예매 정보가 존재하지 않을 때 --%>
				<c:when test="${type == 'cancel' and empty reservation}">
					<tr>
						<td><b>검색된 예매 정보가 없습니다.</b></td>
					</tr>
				</c:when>
				<%-- 예매 취소 신청 중 데이터 처리 관련 문제가 발생했을 때--%>
				<c:when test="${type == 'cancel' and not canceled}">
					<tr>
						<td><b>예매 취소 중 문제가 발생했습니다.</b></td>
					</tr>
				</c:when>
				<%-- 아무 문제가 발생하지 않았을 때 --%>
				<c:otherwise>
					<tr>
						<td colspan="2">
							<c:choose>
								<c:when test="${type == 'reserve'}">
									<b>예매가 완료되었습니다.</b>
								</c:when>
								<c:otherwise>
									<b>예매가 취소되었습니다.</b>
								</c:otherwise>
							</c:choose>
						</td>
					</tr>
					<tr>
						<td><b>예매 번호</b></td>
						<td>${reservation.reservationId}</td>
					</tr>
					<tr>
						<td><b>예매자 이름</b></td>
						<td>${reservation.customerName}</td>
					</tr>
					<tr>
						<td><b>연락처</b></td>
						<td>${reservation.phone}</td>
					</tr>
				</c:otherwise>
			</c:choose>
		</table>
	</body>
</html>
