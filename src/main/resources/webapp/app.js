var __awaiter = (this && this.__awaiter) || function (thisArg, _arguments, P, generator) {
    function adopt(value) { return value instanceof P ? value : new P(function (resolve) { resolve(value); }); }
    return new (P || (P = Promise))(function (resolve, reject) {
        function fulfilled(value) { try { step(generator.next(value)); } catch (e) { reject(e); } }
        function rejected(value) { try { step(generator["throw"](value)); } catch (e) { reject(e); } }
        function step(result) { result.done ? resolve(result.value) : adopt(result.value).then(fulfilled, rejected); }
        step((generator = generator.apply(thisArg, _arguments || [])).next());
    });
};
var _a;
function fetchStatus() {
    return __awaiter(this, void 0, void 0, function* () {
        const display = document.getElementById('ram-display');
        try {
            const response = yield fetch('http://localhost:8081/api/status');
            const data = yield response.json();
            if (display)
                display.innerText = `${data.usedRamMB} MB`;
        }
        catch (error) {
            if (display) {
                display.innerText = "Error";
                console.error("Error:", error);
            }
        }
    });
}
(_a = document.getElementById('refresh-btn')) === null || _a === void 0 ? void 0 : _a.addEventListener('click', fetchStatus);
fetchStatus();
