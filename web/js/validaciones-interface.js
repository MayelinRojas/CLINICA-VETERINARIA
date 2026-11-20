(function () {
    "use strict";

    const letras = /^[\p{L}]+(?:[ ]+[\p{L}]+)*$/u;
    const reglas = {
        nombre: { max: 25, re: letras },
        nombreDueno: { max: 25, re: letras },
        nombreMascota: { max: 20, re: letras },
        mascota: { max: 20, re: letras },
        raza: { max: 25, re: letras },
        editarNombre: { max: 20, re: letras },
        editarNombreDueno: { max: 25, re: letras },
        especialidad: { max: 25, re: letras }
    };

    const temporizadoresAviso = new WeakMap();

    function ocultarDespues(elemento, milisegundos = 3000) {
        const anterior = temporizadoresAviso.get(elemento);
        if (anterior) clearTimeout(anterior);
        const temporizador = setTimeout(() => {
            elemento.hidden = true;
            temporizadoresAviso.delete(elemento);
        }, milisegundos);
        temporizadoresAviso.set(elemento, temporizador);
    }

    function aviso(form) {
        let elemento = form.querySelector('.ces-dato-incorrecto');
        if (!elemento) {
            elemento = document.createElement('p');
            elemento.className = 'ces-dato-incorrecto';
            elemento.textContent = 'Dato incorrecto';
            elemento.setAttribute('role', 'alert');
            elemento.setAttribute('aria-live', 'assertive');
            form.insertBefore(elemento, form.firstChild);
        }
        elemento.hidden = false;
        ocultarDespues(elemento, 3000);
    }

    function ocultar(form) {
        const elemento = form.querySelector('.ces-dato-incorrecto');
        if (elemento) {
            const temporizador = temporizadoresAviso.get(elemento);
            if (temporizador) clearTimeout(temporizador);
            temporizadoresAviso.delete(elemento);
            elemento.hidden = true;
        }
    }

    function caracterPermitido(c) {
        return /^\p{L}$/u.test(c) || c === ' ';
    }

    function campoValido(input) {
        const valor = input.value;
        const limpio = valor.trim();
        const regla = reglas[input.name];

        if (input.required && limpio === '') return false;
        if (input.maxLength > 0 && valor.length > input.maxLength) return false;
        if (input.minLength > 0 && limpio.length > 0 && limpio.length < input.minLength) return false;
        if (regla && limpio !== '' && (!regla.re.test(limpio) || limpio.length > regla.max)) return false;
        if (input.pattern && limpio !== '') {
            try {
                if (!(new RegExp('^(?:' + input.pattern + ')$')).test(valor)) return false;
            } catch (e) {
                return false;
            }
        }
        if (input.type === 'email' && limpio !== '' && !/^[A-Za-z0-9]+(?:\.[A-Za-z0-9]+)*@gmail\.com$/.test(limpio)) return false;
        if (input.type === 'number' && limpio !== '') {
            const numero = Number(valor);
            if (!Number.isFinite(numero)) return false;
            if (input.min !== '' && numero < Number(input.min)) return false;
            if (input.max !== '' && numero > Number(input.max)) return false;
        }
        if (input.type === 'date' && limpio !== '') {
            const fecha = new Date(valor + 'T00:00:00');
            if (Number.isNaN(fecha.getTime())) return false;
        }
        return true;
    }

    document.querySelectorAll('.mensaje, .ces-dato-incorrecto').forEach(elemento => {
        if (!elemento.hidden) ocultarDespues(elemento, 3000);
    });

    document.querySelectorAll('form').forEach(form => {
        form.noValidate = true;
        const campos = Array.from(form.querySelectorAll('input[name], select[name], textarea[name]'));

        campos.forEach(input => {
            const regla = reglas[input.name];
            if (regla) input.maxLength = regla.max;

            if (regla) {
                input.addEventListener('keydown', evento => {
                    if (evento.ctrlKey || evento.metaKey || evento.altKey || evento.key.length !== 1) return;
                    if (!caracterPermitido(evento.key)) {
                        evento.preventDefault();
                        aviso(form);
                    }
                });

                input.addEventListener('input', () => {
                    const original = input.value;
                    const permitido = Array.from(original).filter(caracterPermitido).join('').slice(0, regla.max);
                    if (original !== permitido) {
                        input.value = permitido;
                        aviso(form);
                    }
                });

                input.addEventListener('paste', evento => {
                    const texto = (evento.clipboardData || window.clipboardData).getData('text');
                    if (!Array.from(texto).every(caracterPermitido)) {
                        evento.preventDefault();
                        aviso(form);
                    }
                });
            }

            input.addEventListener('input', () => {
                if (!campoValido(input)) aviso(form);
                else if (campos.every(campoValido)) ocultar(form);
            });
            input.addEventListener('change', () => {
                if (!campoValido(input)) aviso(form);
                else if (campos.every(campoValido)) ocultar(form);
            });
        });

        form.addEventListener('submit', evento => {
            if (!campos.every(campoValido)) {
                evento.preventDefault();
                aviso(form);
                const primero = campos.find(campo => !campoValido(campo));
                primero?.focus();
            }
        });
    });
})();
