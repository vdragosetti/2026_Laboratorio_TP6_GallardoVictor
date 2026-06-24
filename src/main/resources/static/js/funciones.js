    /**
    * Pide confirmacion al usuario antes de proceder con una eliminacion
    */
    function confirmarEliminacion() {
        return confirm("¿Está seguro de que deseas eliminar esta vivienda? Esta acción no se puede deshacer.");
    }

    /**
    * Recorre las celdas de la tabla para contar cuantas viviendas corresponden
    * al barrio ingresado en el buscador.
    */
    function contarViviendasPorBarrio() {
        let barrioBuscado = document.getElementById("buscarBarrio").value.trim().toLowerCase();
        
        if (barrioBuscado === "") {
            document.getElementById("resultadoContador").innerText = "Por favor, escriba el nombre de un barrio.";
            return;
        }

        let celdasBarrio = document.getElementsByClassName("columna-barrio");
        let contador = 0;

        for (let i = 0; i < celdasBarrio.length; i++) {
            let nombreBarrioTabla = celdasBarrio[i].innerText.trim().toLowerCase();
            if (nombreBarrioTabla === barrioBuscado) {
                contador++;
            }
        }

        if (contador > 0) {
            document.getElementById("resultadoContador").innerText = 
                "Se encontraron " + contador + " vivienda(s) en el barrio '" + document.getElementById("buscarBarrio").value + "'.";
        } else {
            document.getElementById("resultadoContador").innerText = 
                "No se encontraron viviendas registradas para el barrio '" + document.getElementById("buscarBarrio").value + "'.";
        }
    }
    /**
    * Verifica al cargar la pagina si se realizo un alta o modificación reciente
    * y muestra un mensaje de exito al usuario.
    */
    window.onload = function() {
        // Leemos si hay alguna marca guardada en el navegador
        let accion = localStorage.getItem('mensaje_vivienda');

        if (accion === 'alta') {
            alert("¡Vivienda registrada con éxito!");
            localStorage.removeItem('mensaje_vivienda'); // Borra la marca para que no vuelva a salir
        } else if (accion === 'edicion') {
            alert("¡Vivienda modificada con éxito!");
            localStorage.removeItem('mensaje_vivienda'); // Borra la marca
        }
    }