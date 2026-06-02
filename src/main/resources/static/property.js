const URL="http://localhost:8080"
const proId=sessionStorage.getItem("id")
const proname=sessionStorage.getItem("proname")
const showro=document.getElementById("showro")
const h1=document.getElementById("title")
h1.innerHTML=proname+"物件详情页"
fetch(`${URL}/logs/property`,{
	method:"POST",headers:{"Content-Type":"application/json"},
	body: JSON.stringify(Number(proId))
})
.then(res=>res.json())
.then(data=>{
	data.forEach(item=>{
		const li=document.createElement("li")
		const span=document.createElement("span")
		li.textContent= item.roomNumber+item.status+"   "
		span.style.cursor="pointer"
		span.style.textDecoration="underline"
		showro.appendChild(li)
		if (item.status==="空室")
			{span.textContent="办理新契约"
			sessionStorage.setItem("isvacant","yes")
			
			}
		else if(item.status==="已租")
			{span.textContent="查看契约"
			sessionStorage.setItem("isvacant","no")
			
			}
		span.addEventListener("click",()=>{
			window.location.href="contract.html"
			
		})	
		li.appendChild(span)
		
	})
})