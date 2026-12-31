<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>MovieManagement: 좌석 선택 및 예매 신청</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/movie/reservation/reserve.css">
	</head>
	<body>
		<h1>좌석 선택 및 예매 신청</h1>
        <form method="post" action="/MovieManagement/movie/reservation/result">
            <h2>예매 정보 입력</h2>
            <table>
                <tr>
                    <td><b>영화명</b></td>
                       <td>${movie.movieName}</td>
                </tr>
                <tr>
                	<td><b>상영 날짜 및 시간</b></td>
                    <td>${screening.screenDate}</td>
                </tr>
                <tr>
                	<td><b>상영관 이름</b></td>
                    <td>${screening.screenName}</td>
                </tr>
                <tr>
                    <td><b>예매자 이름</b></td>
                    <td>
                    	<input
                    		type="text"
                    		name="customerName"
                            pattern="[가-힣A-Za-z]+"
                            title="올바르지 않은 형식의 값입니다."
                    	/>
                    </td>
                </tr>
                <tr>
                    <td><b>연락처</b></td>
                    <td>
                    	<input
                    		type="text"
                    		name="phone"
                            pattern="010-\d{4}-\d{4}"
                            title="올바르지 않은 형식의 값입니다."
                    	/>
                    </td>
                </tr>
                <tr>
                    <td><b>연령대</b></td>
                    <td>
                    	<select name="ageGroup">
                            <option value="10대">10대</option>
                            <option value="20대">20대</option>
                            <option value="30대">30대</option>
                            <option value="40대 이상">40대 이상</option>
                        </select>
                    </td>
                </tr>
                <tr>
                    <td><b>관람 목적</b></td>
                    <td>
                        <input type="checkbox" name="purposes" value="영화 감상"/>
                        <label>영화 감상</label>
                        <input type="checkbox" name="purposes" value="영화 리뷰"/>
                        <label>영화 리뷰</label>
                       	<input type="checkbox" name="purposes" value="뉴스 보도"/>
                        <label>뉴스 보도</label>
                    </td>
                </tr>
                <tr>
                    <td><b>결제 수단</b></td>
                    <td>
                        <input type="radio" name="paymentMethod" value="카드"/>
                        <label>카드</label>
                        <input type="radio" name="paymentMethod" value="계좌이체"/>
                        <label>계좌이체</label>
                       	<input type="radio" name="paymentMethod" value="간편결제"/>
                        <label>간편결제</label>
                    </td>
                </tr>
            </table>
            <h2>좌석 선택</h2>
            <%-- 좌석 상태 테이블 --%>
            <table class="SeatsTable" id="seatsTable">
               	<tr>
                    <c:forEach var="rowSeats" items="${seats}">
                        <td>
                            <c:forEach var="seat" items="${rowSeats}">
                                <label>${seat.seatName}</label><br/>
                                <%-- 좌석 상태에 따라 해당 좌석의 칸을 다르게 표시함. --%>
                                <c:choose>
                                    <c:when test="${seat.seatStatus}">
                                    	<div class="SeatFrame" id="possibleSeatFrame">
                                        	<input type="radio" name="seatId" value="${seat.seatId}"/>
                                        	<label>예매</label>
                                        </div>
                                    </c:when>
                                    <c:otherwise>
                                    	<div class="SeatFrame" id="impossibleSeatFrame">
                                            <label>매진</label>
                                        </div>
                                    </c:otherwise>
                                    </c:choose>
                            </c:forEach>
                        </td>
                    </c:forEach>
                </tr>
            </table>
            <input type="submit" name="type" value="예매"/>
        	</form>
	</body>
</html>
