let apiKey="AIzaSyCwulNzpnytjG-Kt_QjX-IVMqmYxeAP9lQ";
let channelId="UCOy7uLCSGS4-xwifv6g4zqA";

function animateCounter(target){

let count=0;

let step=Math.ceil(target/200);

let interval=setInterval(()=>{

count+=step;

if(count>=target){

count=target;
clearInterval(interval);

}

document.getElementById("subs").innerText=count.toLocaleString();

},20);

}

fetch("https://www.googleapis.com/youtube/v3/channels?part=statistics&id="+channelId+"&key="+apiKey)

.then(res=>res.json())

.then(data=>{

let subs=parseInt(data.items[0].statistics.subscriberCount);

animateCounter(subs);

});