/**
 * 
 */
const username = document.getElementById('username')
const contrasenia = document.getElementById("password")
const forma = document.getElementById("form")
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



let boton = document.getElementById('button');
boton.addEventListener('click', e=>{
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
	
	if(contrasenia.value == '' && (seEnvia)){
        parrafoDos.innerHTML = `<br> La contraseña es obligatoria <br>`;
        seEnvia = false
    }
	
	if((contrasenia.value.length < 6 && contrasenia.value.length>10) && (seEnvia) ){
       parrafoDos.innerHTML = `<br>La cantidad de caracteres para la contraseña no es valida (6 - 10) </br>`
		seEnvia=false;
    }
	
	if(seEnvia){
		forma.submit();
	}
});