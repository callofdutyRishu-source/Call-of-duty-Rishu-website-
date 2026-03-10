function checkBrowser(){

let supported = true;

if(!window.fetch){
supported = false;
}

if(!window.Promise){
supported = false;
}

if(!supported){

let warn = document.createElement("div");

warn.style.position="fixed";
warn.style.top="0";
warn.style.left="0";
warn.style.width="100%";
warn.style.background="red";
warn.style.color="white";
warn.style.padding="15px";
warn.style.textAlign="center";
warn.style.zIndex="9999";

warn.innerText="⚠ Your browser is outdated. Please update your browser to view this website.";

document.body.appendChild(warn);

}

}

window.addEventListener("load",checkBrowser);