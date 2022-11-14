const modal = document.querySelector('.modal-containerr')
const tbody = document.querySelector('tbody')
const sNome = document.querySelector('#m-nombre')
const sFuncao = document.querySelector('#m-funcao')
const sSalario = document.querySelector('#m-salario')
const user = document.querySelector('#m-user')
const calle = document.querySelector("#m-calle")
const pd = document.querySelector("#m-pd")
const cp = document.querySelector("#m-cp")
const loc = document.querySelector("#m-loc")
const prov = document.querySelector("#m-prov")
const ti = document.querySelector("#m-ti")
const dni= document.querySelector("#m-dni")
const usuario = document.querySelector("#m-usuario")
const dto = document.querySelector("#m-dto")
const apellido = document.querySelector("#m-apellido")
const tdp = document.querySelector("#tdp")
const btnSalvar = document.querySelector('#btnSalvar')
const botonBorrar = document.querySelectorAll(".borrar")

// let itens = [] 
// let id 

// function openModal(edit = false, index =0 ) {
  // modal.classList.add('activee')

  // modal.onclick = e => {
    // if (e.target.className.indexOf('modal-containerr') !== -1) {
      // modal.classList.remove('activee')
    // }
  // }

  // if (edit) {
    // sNome.value = itens[index].nome
    // sFuncao.value = itens[index].funcao
    // user.value = itens[index].user
    // sSalario.value = itens[index].salario
    // calle.value=itens[index].calle
    // pd.value=itens[index].pd
    // cp.value=itens[index].cp
    // loc.value=itens[index].loc
    // prov.value=itens[index].prov
    // ti.value=itens[index].ti
    // dni.value=itens[index].dni
    usuario.value=itens[index].usuario
    // dto.value=itens[index].dto
    // apellido.value=itens[index].apellido
    // tdp.value=itens[index].tdp



    // id = index
  // } else {
    // sNome.value = ''
    // sFuncao.value = ''
    // user.value = ''
    // sSalario.value = ''
    // calle.value = ''
    // pd.value=""
    // cp.value=""
    // loc.value=""
    // prov.value=""
    // ti.value=""
    // dni.value=""
    usuario.value=""
    // dto.value=""
    // apellido.value=""
    // tdp.value=""
  // }
  
// }

// function editItem(index) {

  // openModal(true, index)
// }


// function deleteItem(index) {
  // itens.splice(index, 1)

  // loadItens()
// }

// function insertItem(item, index) {
  // let tr = document.createElement('tr')
  // tr.classList.add("odd")
  // tr.innerHTML = `
  
    // <td class="dtr-control sorting_1" tabindex="0">${item.nome}</td>
    // <td>${item.funcao}</td>
    // <td>${item.user}</td>
    // <td> ${item.calle}</td>






    // <td class="acao">
      // <button onclick="editItem(${index})"><i class='bx bx-edit' ></i></button>
    // </td>
    // <td class="acao">
      // <button id="borrar" class="borrar" onclick="deleteItem(${index})"><i class='bx bx-trash'></i></button>
    // </td>
   
 
  // `
  // tbody.appendChild(tr)
// }

// btnSalvar.onclick = e => {
  
  // if (sNome.value == '' || sFuncao.value == '' || user.value== '' || sSalario.value == '' || calle.value == '' || pd.value == '' || cp.value == '' || loc.value == '' ||prov.value == ''||ti.value == '' ||dni.value == '' ||dto.value == '' ||apellido.value == '' ||tdp.value == '' ) {
    // return
  // }

  // e.preventDefault();

  // if (id !== undefined) {
    // itens[id].nome = sNome.value
    // itens[id].funcao = sFuncao.value
    // itens[id].user= user.value
    // itens[id].salario = sSalario.value
    // itens[id].calle = calle.value
    // itens[id].pd = pd.value
    // itens[id].cp = cp.value
    // itens[id].loc = loc.value
    // itens[id].prov = prov.value
    // itens[id].ti = ti.value
    // itens[id].dni = dni.value
    itens[id].usuario = usuario.value
    // itens[id].dto = dto.value
    // itens[id].apellido = apellido.value
    // itens[id].tdp = tdp.value





  // } else {
    // itens.push({'nome': sNome.value, 'funcao': sFuncao.value, "user":user.value, 'salario': sSalario.value, "calle" :calle.value, "pd":pd.value, "cp":cp.value, "loc":loc.value, "prov":prov.value, "ti":ti.value,"dni":dni.value,"dto":dto.value,"apellido":apellido.value,"tdp":tdp.value})
  // }


  // modal.classList.remove('activee')
  // loadItens()
  // id = undefined

  // }

// function loadItens() {
  
    // tbody.innerHTML = ''
  // itens.forEach((item, index) => {
    // insertItem(item, index)
  // })

// }
// loadItens()




// function losDemas (){
  // tr.innerHTML 
  //<td> ${item.calle}</td>
   // <td> ${item.salario}</td>

    // <td> ${item.pd}</td>
    // <td> ${item.cp}</td>
    // <td> ${item.loc}</td>
    // <td> ${item.prov}</td>
    // <td> ${item.ti}</td>
    // <td> ${item.dni}</td>
    // <td> ${item.usuario}</td>
    // <td>${item.dto}</td>
    // <td>${item.apellido}</td>
    // <td> ${item.tdp}</td>


    // `}

// function hacerleUnJson (){
//   let JsonAItems = itens.toString()
//   console.log(JsonAItems)
// }
// hacerleUnJson()
