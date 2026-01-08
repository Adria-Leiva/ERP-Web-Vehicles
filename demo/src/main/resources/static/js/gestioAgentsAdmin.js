// =========   MOSTRAR / OCULTAR FORMULARI NOU AGENT   =========
// Controla la visualització del formulari per afegir un nou agent
document.getElementById('toggleAddAgent').addEventListener('click', function() {
    const card = document.getElementById('newAgentCard');
    const isHidden = card.style.display === 'none';
    
    if (isHidden) {
        card.style.display = 'block';
        this.textContent = 'Ocultar Formulari';
    } else {
        card.style.display = 'none';
        this.textContent = 'Afegir Agent';
    }
}); 


// =========   MODAL: ELIMINAR AGENT   =========
// Gestió del modal de confirmació per eliminar un agent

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
        modalAgentInfo.textContent = `Estàs segur de voler eliminar l'agent ${nom} amb DNI ${dni} i email ${email}?`;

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


// =========   MODAL: EDITAR AGENT   =========
const editButtons = document.querySelectorAll('.btn-edit');
const editModal = document.getElementById('editAgentModal');
const editClose = editModal.querySelector('.close');

// Abrir modal y rellenar datos
editButtons.forEach(button => {
    button.addEventListener('click', function() {
        const card = this.closest('.agent-card');

        const dni = card.querySelector('li:nth-child(1)').textContent.split(': ')[1];
        const nom = card.querySelector('h2.agent-name').textContent;
        const email = card.querySelector('li:nth-child(2)').textContent.split(': ')[1];
        const rol = card.querySelector('li:nth-child(3)').textContent.split(': ')[1];

        document.getElementById('editDniInput').value = dni;
        document.getElementById('editNomInput').value = nom;
        document.getElementById('editEmailInput').value = email;
        document.getElementById('editRolInput').value = rol;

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


// =========   MODAL: VEURE DETALLS AGENT   =========
const viewButtons = document.querySelectorAll('.btn-view-details');
const viewModal = document.getElementById('viewAgentModal');
const viewClose = viewModal.querySelector('.close');
const viewCancel = viewModal.querySelector('.btn-cancel');
const agentDetailsContent = document.getElementById('agentDetailsContent');

viewButtons.forEach(button => {
    button.addEventListener('click', function() {
        const card = this.closest('.agent-card');

        const dni = card.querySelector('li:nth-child(1)').textContent.split(': ')[1];
        const nom = card.querySelector('h2.agent-name').textContent;
        const email = card.querySelector('li:nth-child(2)').textContent.split(': ')[1];
        const rol = card.querySelector('li:nth-child(3)').textContent.split(': ')[1];
        const localitzacio = card.querySelector('li:nth-child(4)').textContent.split(': ')[1];

        agentDetailsContent.innerHTML = `
            <p><strong>DNI:</strong> ${dni}</p>
            <p><strong>Nom:</strong> ${nom}</p>
            <p><strong>Email:</strong> ${email}</p>
            <p><strong>Rol:</strong> ${rol}</p>
            <p><strong>Localització:</strong> ${localitzacio}</p>
        `;

        viewModal.style.display = 'block';
    });
});

// Cerrar modal con la X
viewClose.addEventListener('click', () => {
    viewModal.style.display = 'none';
});

// Cerrar modal con el botón Tancar
viewCancel.addEventListener('click', () => {
    viewModal.style.display = 'none';
});

// Cerrar modal si clic fuera del contenido
window.addEventListener('click', (event) => {
    if (event.target === viewModal) {
        viewModal.style.display = 'none';
    }
});