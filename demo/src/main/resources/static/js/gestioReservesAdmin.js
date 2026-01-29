document.addEventListener('DOMContentLoaded', () => {
    const editModal = document.getElementById('editReservaModal');
    const editForm = document.getElementById('editReservaForm');
    const editId = document.getElementById('editReservaId');
    const editDataInici = document.getElementById('editDataInici');
    const editDataFi = document.getElementById('editDataFi');
    const editImportPagat = document.getElementById('editImportPagat');
    const editFianca = document.getElementById('editFianca');
    const editAnulada = document.getElementById('editAnulada');

    const closeBtn = editModal.querySelector('.close');
    const cancelBtn = editModal.querySelector('.btn-cancel');

    // Botones de editar
    document.querySelectorAll('.btn-edit').forEach(btn => {
        btn.addEventListener('click', () => {
            // Rellenar campos del modal
            editId.value = btn.getAttribute('data-id');
            editDataInici.value = btn.getAttribute('data-dataInici');
            editDataFi.value = btn.getAttribute('data-dataFi');
            editImportPagat.value = btn.getAttribute('data-import');
            editFianca.value = btn.getAttribute('data-fianca');
            editAnulada.checked = btn.getAttribute('data-anulada') === 'true';

            // Mostrar modal
            editModal.style.display = 'block';
        });
    });

    // Cerrar modal
    closeBtn.addEventListener('click', () => editModal.style.display = 'none');
    cancelBtn.addEventListener('click', () => editModal.style.display = 'none');

    // Cerrar modal si se hace click fuera del contenido
    window.addEventListener('click', (e) => {
        if (e.target === editModal) editModal.style.display = 'none';
    });
});
