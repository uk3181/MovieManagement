var dataTypeSelect = document.getElementById("dataTypeSelect");
var dataInput = document.getElementById("dataInput");
dataTypeSelect.addEventListener("change", () => {
	if (dataTypeSelect.value == "예매 번호")
		dataInput.pattern = "\\d+";
	else if (dataTypeSelect.value == "예매자 이름")
		dataInput.pattern = "[가-힣A-Za-z]+";
	else // 연락처
		dataInput.pattern = "010-\\d{4}-\\d{4}";
});