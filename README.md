# 영화관 예매 및 좌석 관리 서비스

## 1. 프로젝트 소개
- **프로젝트명:** 영화관 예매 및 좌석 관리 서비스
- **프로젝트 유형:** 웹 기반 예약 관리 서비스
- **개발 목적:** Spring MVC의 핵심 기능을 학습하기 위해 토이 프로젝트 형식으로 개발되었다. Spring DI(Dependency Injection) 및 IoC(Inversion of Control)의 사용법을 프로젝트에 적용하여 객체 간의 의존성을 관리하고, AOP 및 프록시 기능을 활용하여 공통 관심사를 분리함으로써 코드의 재사용성과 유지보수성을 향상시키고자 하였다.

## 2. 사용자 유형 및 주요 기능
### 2.1. 일반 사용자(예매자)
- 영화 목록 조회: 전체 영화 목록을 조회하거나, 검색 조건에 따른 영화 목록을 조회할 수 있다. 검색 조건을 적용할 경우 사용자는 영화 장르, 영화명 일부, 관람 등급을 기준으로 검색 결과를 필터링할 수 있다.
- 영화 상세 및 상영 일정 조회: 영화 목록에서 원하는 영화를 선택하면 해당 영화의 상세 정보와 상영 일정을 조회할 수 있다.
- 좌석 선택 및 예매 신청: 상영 일정을 선택하면 해당 상영 시간에 예매 가능한 좌석을 조회할 수 있다. 예매자는 좌석 선택 후 예매자 정보를 입력하여 예매를 신청할 수 있다.
- 예매 내역 조회: 예매 번호, 예매자 이름, 연락처 중 하나를 이용하여 자신의 예매 내역을 조회할 수 있다.
- 예매 취소: 예매 번호를 입력하여 예매를 취소할 수 있다.

## 개발 환경 및 기술 스택
- **Frontend:** HTML, CSS, JavaScript
- **Backend:** Java, Spring MVC, JSP
- **Database:** Oracle Database
- **WAS:** Apache Tomcat
- **Platform:** 웹 애플리케이션

## 시스템 분석 및 설계
### 데이터베이스 설계 (ERD)
#### 논리 ERD
![](./docs/images/diagrams/erd_1.jpg)
#### 물리 ERD
![](./docs/images/diagrams/erd_2.jpg)
### 시퀀스 다이어그램
#### 예매 시스템 시퀀스 다이어그램
- 영화 목록 조회
![](./docs/images/diagrams/sequence_diagram_1_1.jpg)
- 영화 상세 및 상영 일정 조회
![](./docs/images/diagrams/sequence_diagram_1_2.jpg)
- 좌석 선택
![](./docs/images/diagrams/sequence_diagram_1_3.jpg)
- 예매 신청
![](./docs/images/diagrams/sequence_diagram_1_4.jpg)
- 예매 취소
![](./docs/images/diagrams/sequence_diagram_1_5.jpg)
### 활동 다이어그램
#### 예매 시스템 활동 다이어그램
- 예매
- 예매 취소
### 클래스 다이어그램
#### 예매 시스템 클래스 다이어그램
![](./docs/images/diagrams/class_diagram_1.jpg)

## 프로젝트 구조
<details>
<summary>프로젝트 구조</summary>

```
DongnaeEscape/
├── docs/ # README.md에 사용될 항목
│   └── images/ # 이미지
│       └── diagrams/ # 다이어그램
├── src/
│   └── main/
│   │   ├── java/ # Java 코드
│   │   │   └── com/
│   │   │       └── movie/
│   │   │           └── management/
│   │   │               ├── advice/
│   │   │               │   └── LogAroundAdvice.java # 로그 기록 around advice
│   │   │               ├── config/
│   │   │               │   ├── ProxyConfig.java # 프록시 관련 configuration
│   │   │               │   ├── RepositoryConfig.java # repository 관련 configuration
│   │   │               │   ├── ServiceConfig.java # # service 관련 configuration
│   │   │               │   └── ServletConfig.java # servlet 관련 configuration
│   │   │               ├── controller/ # controller
│   │   │               │   ├── api/
│   │   │               │   │   ├── proxy/
│   │   │               │   │   │   └── ApiProxyController.java # api 중 프록시 관련 controller
│   │   │               │   │   └── ApiHomeController.java # api 관련 controller
│   │   │               │   ├── movie/
│   │   │               │   │   ├── reservation/
│   │   │               │   │   │   └── ReservationController.java # 예매 관련 controller
│   │   │               │   │   └── MovieController.java # 영화 관련 controller
│   │   │               │   └── HomeController.java # 홈 controller
│   │   │               ├── entity/ # entity
│   │   │               │   ├── Movie.java # 영화 정보
│   │   │               │   ├── ProxyData.java # 프록시 정보
│   │   │               │   ├── Reservation.java # 예매 정보
│   │   │               │   ├── Screening.java # 상영 정보
│   │   │               │   └── Seat.java # 좌석 정보
│   │   │               ├── repository/ # repository
│   │   │               │   ├── jdbc/ # JDBC 기술을 활용한 repository
│   │   │               │   │   ├── JdbcMovieRepository.java
│   │   │               │   │   ├── JdbcProxyRepository.java
│   │   │               │   │   ├── JdbcReservationRepository.java
│   │   │               │   │   ├── JdbcScreeningRepository.java
│   │   │               │   │   └── JdbcSeatRepository.java
│   │   │               │   ├── MovieRepository.java # 영화 관련 repository
│   │   │               │   ├── ProxyRepository.java # 프록시 관련 repository
│   │   │               │   ├── ReservationRepository.java # 예매 관련 repository
│   │   │               │   ├── ScreeningRepository.java # 상영 관련 repository
│   │   │               │   └── SeatRepository.java # 좌석 관련 repository
│   │   │               └── service/ # service
│   │   │                   ├── MovieService.java # 영화 관련 service
│   │   │                   ├── ProxyService.java # 프록시 관련 service
│   │   │                   ├── ReservationService.java # 예매 관련 service
│   │   │                   ├── ScreeningService.java # 상영 관련 service
│   │   │                   └── SeatService.java # 좌석 관련 service
│   │   ├── resources/
│   │   │   └── sql/ # 데이터베이스 기본 설정
│   │   │       ├── data/ # 각 데이터를 저장함.
│   │   │       │   ├── movie.sql # 영화 정보를 저장함.
│   │   │       │   ├── screening.sql # 상영 정보를 저장함.
│   │   │       │   └── seat.sql # 좌석 정보를 저장함.
│   │   │       ├── table.sql # 각종 테이블을 생성함.
│   │   │       └── tablespace.sql # 테이블스페이스를 생성함.
│   │   └── webapp/
│   │       ├── WEB-INF/
│   │       │   ├── lib/
│   │       │   │   └── ojdbc17.jar
│   │       │   ├── view/
│   │       │   │   ├── api/
│   │       │   │   │   └── proxy/
│   │       │   │   │       ├── detail.jsp # 프록시 정보 조회 페이지
│   │       │   │   │       └── list.jsp # 프록시 목록 조회 페이지
│   │       │   │   ├── movie/
│   │       │   │   │   ├── reservation/
│   │       │   │   │   │   ├── cancel.jsp # 예매 취소 페이지
│   │       │   │   │   │   ├── detail.jsp # 예매 내역 조회 페이지
│   │       │   │   │   │   ├── reserve.jsp # 좌석 선택 및 예매 신청 페이지
│   │       │   │   │   │   └── result.jsp # 예매 신청 결과 페이지
│   │       │   │   │   ├── detail.jsp # 영화 상세 및 상영 일정 조회 페이지
│   │       │   │   │   └── list.jsp # 영화 목록 조회 페이지
│   │       │   │   └── home.jsp # 기본 페이지
│   │       │   ├── dispatcher-servlet.xml
│   │       │   └── web.xml
│   │       └── static/
│   │           ├── css/ # 스타일 시트
│   │           │   ├── movie/
│   │           │   │   └── reservation/
│   │           │   │       └── reserve.css # 좌석 선택 및 예매 신청 페이지 스타일 시트
│   │           │   ├── common.css # 공통 사항 스타일 시트
│   │           │   └── home.css # 기본 페이지 스타일 시트
│   │           └── js/ # JavaScript
│   │               ├── movie/
│   │               │   └── reservation/
│   │               │       └── detail.js # 영화 목록 조회 페이지 관련 코드
│   │               └── home.js # 기본 페이지 관련 코드
│   └── test/
│       ├── java/
│       └── resources/
└── README.md
```

</details>
