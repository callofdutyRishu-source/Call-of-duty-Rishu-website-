let apiKey="AIzaSyA7Z6SYzKI0d4NER83iS9jvPzgWu_WAnaw";
let channelId="UCOy7uLCSGS4-xwifv6g4zqA";

fetch("https://www.googleapis.com/youtube/v3/search?part=snippet&channelId="+channelId+"&maxResults=5&type=video&order=date&key="+apiKey)

.then(res=>res.json())

.then(data=>{

let latest=data.items[0].id.videoId;

document.getElementById("latestVideo").innerHTML =
`<iframe src="https://www.youtube.com/embed/${latest}" allowfullscreen></iframe>`;

let grid="";

for(let i=1;i<data.items.length;i++){

grid += `<iframe src="https://www.youtube.com/embed/${data.items[i].id.videoId}"></iframe>`;

}

document.getElementById("videoGrid").innerHTML = grid;

});