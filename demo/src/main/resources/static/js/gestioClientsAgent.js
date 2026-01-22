// =========   MOSTRAR / OCULTAR FORMULARI NOU CLIENT   =========
// Controla la visualització del formulari per afegir un nou client
document.getElementById('toggleAddClient').addEventListener('click', function() {
    const card = document.getElementById('newClientCard');

    if (card.style.display !== 'block') {
        card.style.display = 'block';
        this.textContent = 'Ocultar Formulari';
    } else {
        card.style.display = 'none';
        this.textContent = 'Afegir Client';
    }
});


// =========   MODAL: ELIMINAR CLIENT   =========
// Gestió del modal de confirmació per eliminar un client

// Selecció dels elements necessaris
const deleteButtons = document.querySelectorAll('.btn-delete');
const modal = document.getElementById('deleteAgentModal');
const modalClose = modal.querySelector('.close');
const modalCancel = modal.querySelector('.btn-cancel');
const modalAgentInfo = document.getElementById('modalAgentInfo');
const modalDniInput = document.getElementById('modalDniInput');

// Obrir el modal amb la informació de l'agent seleccionat
deleteButtons.forEach(button => {
    button.addEventListener('click', function() {
        const dni = this.getAttribute('data-dni');
        const nom = this.getAttribute('data-nom');
        const email = this.getAttribute('data-email');

        // Omplir el modal amb la informació de l'agent
        modalAgentInfo.textContent = `Estàs segur de voler eliminar el client ${nom} amb DNI ${dni} i email ${email}?`;

        // Assignar el DNI al camp hidden del formulari
        modalDniInput.value = dni;

        // Mostrar el modal
        modal.style.display = 'block';
    });
});


// =========   TANCAR MODAL   =========
// Tancar el modal amb la X
modalClose.addEventListener('click', () => {
    modal.style.display = 'none';
});

// Tancar el modal amb el botó Cancel·lar
modalCancel.addEventListener('click', () => {
    modal.style.display = 'none';
});

// Tancar el modal si es fa clic fora del contingut
window.addEventListener('click', (event) => {
    if (event.target === modal) {
        modal.style.display = 'none';
    }
});


// =========   MODAL: EDITAR CLIENT   =========
const editButtons = document.querySelectorAll('.btn-edit');
const editModal = document.getElementById('editAgentModal');
const editClose = editModal.querySelector('.close');

// Abrir modal y rellenar datos
document.querySelectorAll('.btn-edit').forEach(button => {
    button.addEventListener('click', function () {
        // Al usar guiones en el HTML, accedemos así en JS:
        document.getElementById('editDniInput').value = this.dataset.dni;
        document.getElementById('editNomInput').value = this.dataset.nom;
        document.getElementById('editEmailInput').value = this.dataset.email;
        document.getElementById('editTelefonInput').value = this.dataset.telefon;
        document.getElementById('editAdrecaInput').value = this.dataset.adreca;
        
        // Fíjate en el cambio a camelCase aquí:
        document.getElementById('editCaducitatLlicencia').value = this.dataset.caducitatLlicencia;
        document.getElementById('editCaducitatDNI').value = this.dataset.caducitatDni;
        document.getElementById('tipusLlicenciaSelect').value = this.dataset.tipusLlicencia;

        editModal.style.display = 'block';
    });
});

// Cerrar modal con la X
editClose.addEventListener('click', () => {
    editModal.style.display = 'none';
});

// Cerrar modal si clic fuera del contenido
window.addEventListener('click', (event) => {
    if (event.target === editModal) {
        editModal.style.display = 'none';
    }
});