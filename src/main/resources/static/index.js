const URL="http://localhost:8080"
const emroom=document.getElementById("emroom")
const expirethismon=document.getElementById("expirethismon")
fetch(`${URL}/logs/kihon`)
.then(res=>res.json())
.then(data=>{
	emroom.textContent=data.countEmRoom
	expirethismon.textContent=data.countDeadline
})
const showbukbut=document.getElementById("showbukbut")
const showbuk=document.getElementById("showbuk")

showbukbut.addEventListener("click",()=>{
	showbuk.textContent=""
	fetch(`${URL}/logs/buk`)
	.then(res=>res.json())
	.then(data=>{
		data.forEach(item=>{
			const li=document.createElement("li")
			const span=document.createElement("span")
			span.textContent= item.name
			if(item.hasVacantRoom){
				span.style.textDecoration="underline"
				span.style.cursor = "pointer";
				span.addEventListener("click",()=>{
				sessionStorage.setItem("id",item.id)
				sessionStorage.setItem("proname",item.name)
				window.location.href="property.html"
				})
			}
			li.appendChild(span)
			showbuk.appendChild(li)
		})
		
	})
})