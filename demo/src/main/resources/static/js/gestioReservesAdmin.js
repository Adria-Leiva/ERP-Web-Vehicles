document.addEventListener('DOMContentLoaded', () => {

    /* =================== MODAL GENERIC HANDLER =================== */
    function setupModal(modalId, openButtonsSelector, fillCallback = null) {
        const modal = document.getElementById(modalId);
        const closeBtn = modal.querySelector('.close');
        const cancelBtn = modal.querySelector('.btn-cancel');

        // Abrir modal al clickar los botones
        document.querySelectorAll(openButtonsSelector).forEach(btn => {
            btn.addEventListener('click', () => {
                if (fillCallback) fillCallback(btn); // rellenar campos si se necesita
                modal.style.display = 'block';
            });
        });

        // Cerrar modal con "X"
        closeBtn.addEventListener('click', () => modal.style.display = 'none');

        // Cerrar modal con botón Cancel·lar
        cancelBtn.addEventListener('click', () => modal.style.display = 'none');

        // Cerrar modal al clickar fuera del contenido
        window.addEventListener('click', (e) => {
            if (e.target === modal) modal.style.display = 'none';
        });
    }

    /* =================== MODAL EDITAR =================== */
    setupModal('editReservaModal', '.btn-edit', (btn) => {
        document.getElementById('editReservaId').value = btn.getAttribute('data-id');
        document.getElementById('editDataInici').value = btn.getAttribute('data-dataInici');
        document.getElementById('editDataFi').value = btn.getAttribute('data-dataFi');
        document.getElementById('editImportPagat').value = btn.getAttribute('data-import');
        document.getElementById('editFianca').value = btn.getAttribute('data-fianca');
        document.getElementById('editAnulada').checked = btn.getAttribute('data-anulada') === 'true';
    });

    /* =================== MODAL ANULAR =================== */
    setupModal('anularReservaModal', '.btn-cancel-reserva', (btn) => {
        const inputIdReserva = document.getElementById('anularIdReserva');
        inputIdReserva.value = btn.getAttribute('data-id');
        console.log("Botón Anular clicado, idReserva =", inputIdReserva.value);

        // Resetear campos del formulario
        document.getElementById('motiuAnulacio').value = '';
        document.getElementById('percentRetorn').value = 100;
    });

    /* =================== MODAL VER DETALLES =================== */
    setupModal('viewReservaModal', '.btn-view-details', (btn) => {
        const content = document.getElementById('reservaDetailsContent');
        const reservaId = btn.getAttribute('data-id');
        content.innerHTML = `Cargando detalles de la reserva ${reservaId}...`;
        // Aquí podrías hacer fetch/ajax para rellenar detalles reales si quieres
    });

});
