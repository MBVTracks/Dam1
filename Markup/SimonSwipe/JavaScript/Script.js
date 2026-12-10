document.addEventListener("DOMContentLoaded", assigEvents);
function assigEvents() {
    document.getElementById("create").addEventListener("click", startGame);
}
function startGame(){
    let scoreP = 0;
    let seconds = 0;
    let width = document.getElementById("row").value;
    let height =  document.getElementById("column").value;
    let level = document.getElementById("lvl").value;
    document.getElementById("row").disabled = true;
    document.getElementById("column").disabled = true;
    document.getElementById("lvl").disabled = true;
    document.getElementById("create").disabled = true;
    document.getElementById("crono").innerHTML = "Seconds: " + seconds;
    document.getElementById("score").innerHTML = "Score: " + scoreP;
    document.getElementById("playing").innerHTML = "PLAYING...";
    playSeconds();
    drawField(width, height);
    generateSequence(width, height, level);
}
function secondsTime(){
    seconds++; 
    document.getElementById("crono").innerHTML = "Seconds: " + seconds;     
}
function playSeconds(){
    seconds = 0;
    secondsIntervals = setInterval(secondsTime, 1000);    
}
function drawField(width, height){
    let index = 0;
    let vGrid = document.getElementById("field");
    let buttons = [];
    colors = [
        "peru", 
        "orange", 
        "yellow", 
        "green", 
        "blue", 
        "purple", 
        "pink", 
        "brown", 
        "gray", 
        "black", 
        "aqua",
        "indigo", 
        "white",
        "teal", 
        "magenta", 
        "maroon", 
        "olive", 
        "lime", 
        "blueViolet", 
        "silver", 
        "gold", 
        "yellowGreen", 
        "wheat", 
        "paleVioletRed", 
        "navy"
    ]; 
    for(let x = 0; x < width; x++){ //Rows
       for(let y = 0; y < height; y++){ //Columns
            let newButton = document.createElement("button");
            vGrid.appendChild(newButton);
            colors[index];
            index++;
            newButton.style.backgroundColor = colors[index-1];
            newButton.style.width = "50px"; 
            newButton.style.height = "50px";
            newButton.id = x + "," + y;
            newButton.className = "buttonGrid";
            buttons.push(newButton); //Array of buttons.
       }
       vGrid.innerHTML +="<br>";
    }
    playGame(); 
}
function playGame(width, height){
    let buttons = document.getElementsByClassName("buttonGrid");
    for(let i = 0; i < buttons.length; i++){
        buttons[i].addEventListener("click", check);
    }
}
let guessedElementsNumber = 0;
let scoreP = 0;
function check(e){
    let point = e.target.id.split(',');
    let coordenates = elementSequence[guessedElementsNumber][0] + "," + elementSequence[guessedElementsNumber][1]; 
    console.log("The button " + point + " has been clicked");
    if(point == coordenates){ //sequenceElements[guessedElementsNumber][0] = coordinate x, sequenceElements[guessedElementsNumber][1] = coordinate y, point = booth (x,y).
        console.log("Good!");
        guessedElementsNumber++;
        scoreP++;
        document.getElementById("score").innerHTML = "Score: " + scoreP;
        if(guessedElementsNumber == elementSequence.length){
            document.getElementById("playing").innerHTML = "YOU WIN!!!";
            document.getElementById("playing").style.color = "green";
            disableEventsField();
        }else if(guessedElementsNumber === roundNr){
            roundNr++; 
        }
    }else{
        document.getElementById("playing").innerHTML = "OHHH YOU LOST!"
        document.getElementById("playing").style.color = "red";
        disableEventsField();
    }    
}
function generateSequence(width, height, level){
    elementSequence = [];
    let sequence = level * 5;
    for(let i = 0; i < sequence; i++){
        x = Math.floor(Math.random() * width);
        y = Math.floor(Math.random() * height);
        elementSequence.push([x, y]);
    }
    console.log(elementSequence);
    playSequence();
}
indexGame = 0;
function playSequence(){
    roundNr = 1;
    intervals = setInterval(showElement, 1000);
    disableEventsField();
    function showElement() {
        if(indexGame < elementSequence.length){
            let coordinates = elementSequence[indexGame];
            buttonsG = document.getElementById(coordinates[0] + "," + coordinates[1]);
            buttonRed = buttonsG;
            buttonColor = buttonRed.style.backgroundColor;
            buttonRed.style.backgroundColor = "red";
            setTimeout(colorBack, 900);
            if(indexGame + 1 === elementSequence.length){
                console.log(indexGame);
                clearInterval(intervals);
                enableEventsField();
            }else{
                indexGame++;
            }    
        }
        
    }
}
function colorBack(){
    
    buttonRed.style.backgroundColor = buttonColor;
}
function disableEventsField(){
    let buttons = document.getElementsByClassName("buttonGrid");
    for(let i = 0; i < buttons.length; i++){
        buttons[i].disabled = true;
    }
}
function enableEventsField(){
    let buttons = document.getElementsByClassName("buttonGrid");
    for(let i = 0; i < buttons.length; i++){
        buttons[i].disabled = false;
    }
}