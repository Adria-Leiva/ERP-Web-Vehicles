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