var movieFrame = document.getElementsByClassName("MovieFrame")[0];

var reserveButton = document.getElementsByClassName("MenuButton")[0];
var reservationButton = document.getElementsByClassName("MenuButton")[1];
var cancelButton = document.getElementsByClassName("MenuButton")[2];

var reserveSrc = "/MovieManagement/movie/list"
var reservationSrc = "/MovieManagement/movie/reservation/detail"
var cancelSrc = "/MovieManagement/movie/reservation/cancel"

reserveButton.addEventListener("click", () => {
	movieFrame.src = reserveSrc;
});
reservationButton.addEventListener("click", () => {
	movieFrame.src = reservationSrc;
});
cancelButton.addEventListener("click", () => {
	movieFrame.src = cancelSrc;
});