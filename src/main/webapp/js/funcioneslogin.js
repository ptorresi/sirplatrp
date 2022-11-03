/**
 * 
 */
 const username = document.getElementById('username')
const password = document.getElementById("password")
const form = document.getElementById("form")
const parrafoUno = document.getElementById("warnings")
const parrafoDos = document.getElementById("warningsContrasenia")
const noseleccionado = document.getElementById("empresas")
const noseleCt = document.querySelector("#noseleccionadodos")
const imgCarga = document.getElementById("imagencarga")
const padrino = document.getElementById("padrino")
const conectar = document.getElementById("conectar")

let imgConectar = "./images/logoConectar.png"
let imgPadrino = "./images/logoPadrino.png"
let imgCargaPrincipio = "./images/Sirpla1_500_def.gif"

noseleccionado.addEventListener("change",()=>{
    let valorOption = noseleccionado.value
    if(valorOption==1){
        imgCarga.src=imgPadrino
    }
    else if(valorOption==2){
        imgCarga.src=imgConectar
    }
    else{
        imgCarga.src=imgCargaPrincipio
    }
})

// form.addEventListener("submit", e=>{
    // e.preventDefault()
    // let warnings = ""
    // let warningsContrasenia = ""
    // let warningsNoselec=""

    // let entrar = false
    // parrafoUno.innerHTML = ""
    // parrafoDos.innerHTML = ""
    // if(username.value.length <6){
        // warnings += `El usuario no es valido <br>`
        // entrar = true
    // }
   
    // if(password.value.length < 6){
        // warningsContrasenia += `La contraseña no es valida <br>`
        // entrar = true
    // }
    // if(noseleccionado.value==0){
        // warningsNoselec  += `Selecciona una empresa<br>`
        // entrar = true

    // }
    
    

    // if(entrar){
        // parrafoUno.innerHTML = warnings
        // parrafoDos.innerHTML = warningsContrasenia
        // noseleCt.innerHTML = warningsNoselec


    // }
// })

let boton = document.getElementById('button');
button.addEventListener('click', e=>{
	let seEnvia = true;
	e.preventDefault();
	parrafoUno.innerHTML = ""
    parrafoDos.innerHTML = ""
	
	if(username.value == '' && (seEnvia)){
		parrafoUno.innerHTML = '<br>El campo usuario es obligatorio</br>';
		seEnvia=false;
	}
	
    if((username.value.length <6 && username.value.length >10) && (seEnvia)){
       parrafoUno.innerHTML = `<br>La cantidad de caracteres para el usuario no es valida (6 - 10) </br>`
		seEnvia=false;
	}
	
	if(password.value = '' && (seEnvia)){
        parrafoDos = `<br> La contraseña es obligatoria <br>`;
        seEnvia = false
    }
	
	if((password.value.length < 6 && password.value.length>10) && (seEnvia) ){
       parrafoUno.innerHTML = `<br>La cantidad de caracteres para la contraseña no es valida (6 - 10) </br>`
		seEnvia=false;
    // }
	
	if(seEnvia){
		document.getElementById("form").submit();
	}
});