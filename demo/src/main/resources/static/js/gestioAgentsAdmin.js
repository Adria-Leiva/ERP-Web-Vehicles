document.addEventListener('DOMContentLoaded', function() {

    // ========= MOSTRAR / OCULTAR FORMULARI NOU AGENT (Tal cual lo tenías) =========
    const toggleAddBtn = document.getElementById('toggleAddAgent');
    const newAgentCard = document.getElementById('newAgentCard');
    const openFlag = document.getElementById('formulariObertFlag');

    if (openFlag && openFlag.dataset.open === 'true') {
        newAgentCard.style.display = 'block';
        toggleAddBtn.textContent = 'Ocultar Formulari';
    }

    if(toggleAddBtn) {
        toggleAddBtn.addEventListener('click', function() {
            if (newAgentCard.style.display !== 'block') {
                newAgentCard.style.display = 'block';
                this.textContent = 'Ocultar Formulari';
            } else {
                newAgentCard.style.display = 'none';
                this.textContent = 'Afegir Agent';
            }
        });
    }

    // ========= ESCUCHADOR PARA BOTONES DE LA LISTA =========
    document.querySelector('.agent-list-container').addEventListener('click', function(e) {
        const btn = e.target.closest('button');
        if(!btn) return;

        // MODAL ELIMINAR
        if (btn.classList.contains('btn-delete')) {
            const dni = btn.getAttribute('data-dni');
            const nom = btn.getAttribute('data-nom');
            const email = btn.getAttribute('data-email');
            document.getElementById('modalAgentInfo').textContent = `Estàs segur de voler eliminar l'agent ${nom} amb DNI ${dni} i email ${email}?`;
            document.getElementById('modalDniInput').value = dni;
            document.getElementById('deleteAgentModal').style.display = 'block';
        }

        // MODAL EDITAR
        if (btn.classList.contains('btn-edit')) {
            const rol = btn.getAttribute('data-rol');
            
            document.getElementById('editDniInput').value = btn.getAttribute('data-dni');
            document.getElementById('editNomInput').value = btn.getAttribute('data-nom');
            document.getElementById('editEmailInput').value = btn.getAttribute('data-email');
            document.getElementById('editPasswordInput').value = ""; 

            // Relleno el select si existe (caso ADMIN)
            const selectRol = document.getElementById('editRolInputModal');
            if (selectRol) selectRol.value = rol;

            // Relleno el input readonly si existe (caso AGENT)
            const inputRol = document.getElementById('editRolInputReadOnly');
            if (inputRol) inputRol.value = rol;
            
            document.getElementById('editAgentModal').style.display = 'block';
        }

        // MODAL VEURE DETALLS
        if (btn.classList.contains('btn-view-details')) {
            const content = document.getElementById('agentDetailsContent');
            content.innerHTML = `
                <p><strong>DNI:</strong> ${btn.getAttribute('data-dni')}</p>
                <p><strong>Nom:</strong> ${btn.getAttribute('data-nom')}</p>
                <p><strong>Email:</strong> ${btn.getAttribute('data-email')}</p>
                <p><strong>Rol:</strong> ${btn.getAttribute('data-rol')}</p>
                <p><strong>Localització:</strong> ${btn.getAttribute('data-loc')}</p>
            `;
            document.getElementById('viewAgentModal').style.display = 'block';A
        }
    });

    // LÓGICA DE CIERRE PARA TODOS LOS MODALES
    document.querySelectorAll('.modal .close, .modal .btn-cancel').forEach(btn => {
        btn.addEventListener('click', () => {
            btn.closest('.modal').style.display = 'none';
        });
    });

    window.addEventListener('click', (e) => {
        if (e.target.classList.contains('modal')) e.target.style.display = 'none';
    });

    
});