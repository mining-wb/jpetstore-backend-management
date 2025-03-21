// document.addEventListener('DOMContentLoaded', function() {
//     // 获取所有输入框元素
//     const cardTypeInput = document.getElementById('cardTypeInput');
//     const cardNumberInput = document.getElementById('cardNumberInput');
//     const expiryDateInput = document.getElementById('expiryDateInput');
//     const billFirstNameInput = document.getElementById('billFirstNameInput');
//     const billLastNameInput = document.getElementById('billLastNameInput');
//     const billAddr1Input = document.getElementById('billAddr1Input');
//     const billAddr2Input = document.getElementById('billAddr2Input');
//     const billCityInput = document.getElementById('billCityInput');
//     const billStateInput = document.getElementById('billStateInput');
//     const billZipInput = document.getElementById('billZipInput');
//     const billCountryInput = document.getElementById('billCountryInput');
//     const shipToDifferentAddressInput = document.getElementById('shipToDifferentAddressInput');
//
//     // 监听输入框的变化
//     function handleInput(inputElement) {
//         console.log(`${inputElement.id} 的值已更改:`, inputElement.value);
//         // 在这里可以添加其他逻辑，比如发送 AJAX 请求
//     }
//
//     // 为每个输入框添加 input 事件监听器
//     cardTypeInput.addEventListener('input', function() { handleInput(this); });
//     cardNumberInput.addEventListener('input', function() { handleInput(this); });
//     expiryDateInput.addEventListener('input', function() { handleInput(this); });
//     billFirstNameInput.addEventListener('input', function() { handleInput(this); });
//     billLastNameInput.addEventListener('input', function() { handleInput(this); });
//     billAddr1Input.addEventListener('input', function() { handleInput(this); });
//     billAddr2Input.addEventListener('input', function() { handleInput(this); });
//     billCityInput.addEventListener('input', function() { handleInput(this); });
//     billStateInput.addEventListener('input', function() { handleInput(this); });
//     billZipInput.addEventListener('input', function() { handleInput(this); });
//     billCountryInput.addEventListener('input', function() { handleInput(this); });
//     shipToDifferentAddressInput.addEventListener('change', function() { handleInput(this); });
// });