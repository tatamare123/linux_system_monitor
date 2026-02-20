interface SystemStatus{
	usedRamMB: string;
	status: string;
}

async function fetchStatus(): Promise<void>{
	const display = document.getElementById('ram-display');
	
	try{
		const response = await fetch('http://localhost:8081/api/status');
		const data: SystemStatus = await response.json();
		
		if(display) display.innerText =`${data.usedRamMB} MB`;
		
	}catch(error){
		if(display){
			display.innerText = "Error";
			console.error("Error:", error);
		}
		
	}
	
	
	
}

document.getElementById('refresh-btn')?.addEventListener('click', fetchStatus);
fetchStatus();
