<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
  <head>
    <meta name="viewport" content="width=device-width, initial-scale=1" />
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
    <!-- Bootstrap CSS -->
    <link
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
      rel="stylesheet"
      integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
      crossorigin="anonymous"
    />
    >
    <!--Iconos de FontAwesome -->
    <script
      src="https://kit.fontawesome.com/bd12a30214.js"
      crossorigin="anonymous"
    ></script>

    <title>Login de Usuario</title>
  </head>
  <body>
    <div class="container">
      <div class="row">
        <div class="col-12">
          <div class="d-flex align-content-center justify-content-center">
            <h5 class="pt-5">Login de Usuario</h5>
          </div>
        </div>
      </div>
      <div class="row">
        <div class="col-12 col-md-2 col-lg-3 col-xl-4"></div>
        <div class="col-12 col-md-8 col-lg-6 col-xl-4">
          <div class="card h-100 bg-light mb-0 border-3 pb-5">
            <div class="card-header">
              <img
                src="./images/Sirpla1_500_def.gif"
                class="img-fluid"
                alt="Imagen Empresa"
                id="imagencarga"
                name="imagencarga"
              />
            </div>
            <form
              action=""
              method="POST"
              class="was-validated"
              id="form"
              name="form"
            >
              <div class="card-footer">
                <div class="row">
                  <input type="hidden" name="accion" value="validar" />

                  <div class="input-group mb-3">
                    <span class="input-group-text" id="basic-addon1"
                      >Empresa</span
                    >
                    <select class="form-select" aria-label="Empresa" id="empresas" name="empresas">
                      <option selected>Seleccione la Empresa</option>
                      <option value="1">Padrino</option>
                      <option value="2">Conectar</option>                      
                    </select>
                    <div class="row">
                      <p class="warnings font-monospace" id="noseleccionadodos"></p>
                    </div> 
                  </div>
                  
                  
                  <div class="input-group mb-3">
                    <span class="input-group-text" id="basic-addon1"
                      >Usuario</span
                    >
                    <input
                      type="text"
                      class="form-control"
                      placeholder="UserName"
                      aria-label="Contraseña"
                      aria-describedby="basic-addon1"
                      name="username"
                      id="username"
                    />                    
                  </div>
                  <div class="row">
                    <p class="warnings font-monospace" id="warnings"></p>
                  </div>
                  <div class="input-group mb-3">
                    <span class="input-group-text" id="basic-addon1"
                      >Acceso</span
                    >
                    <input
                      type="password"
                      class="form-control"
                      placeholder="Ingrese Contraseña"
                      aria-label="Contraseña"
                      aria-describedby="basic-addon1"
                      name="password"
                      id="password"
                    />                    
                  </div>
                  <div class="row">
                    <p class="warnings font-monospace" id="warningsContrasenia"></p>
                  </div> 
                  <button
                    id="button"
                    class="btn btn-outline-primary"
                  >
                    Ingresar
                  </button>

                  <div th:if=${param.error}>
                  
                    <div 
                      class="alert alert-danger alert-dismissible fade show"
                      role="alert"
                    >
                      <strong>¡Error de Login!</strong> 
                      <button
                        type="button"
                        class="btn-close"
                        data-bs-dismiss="alert"
                        aria-label="Close"
                      ></button>
                    </div>
                  </div>
                </div>
              </div>
            </form>
          </div>
        </div>

        <div class="col-12 col-md-2 col-lg-3 col-xl-4"></div>
      </div>
    </div>

    <script
      src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"
      integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM"
      crossorigin="anonymous"
    ></script>
    <script
      type="application/javascript"
      src="./js/funcioneslogin.js">
    </script>
  </body>
</html>
