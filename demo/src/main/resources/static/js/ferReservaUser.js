document.addEventListener('DOMContentLoaded', () => {
    const modal = document.getElementById('reserveModal');
    const modalVehicle = document.getElementById('modalVehicle');
    const modalMatricula = document.getElementById('modalMatricula');
    const btnsReserve = document.querySelectorAll('.btn-reserve');
    const closeBtn = modal.querySelector('.close');
    const cancelBtn = modal.querySelector('.btn-cancel');

    btnsReserve.forEach(btn => {
        btn.addEventListener('click', () => {
            modal.style.display = 'block';
            modalVehicle.textContent = btn.getAttribute('data-model') + ' - ' + btn.getAttribute('data-matricula');
            modalMatricula.value = btn.getAttribute('data-matricula');
        });
    });

    closeBtn.addEventListener('click', () => modal.style.display = 'none');
    cancelBtn.addEventListener('click', () => modal.style.display = 'none');

    // Cerrar modal si se hace click fuera del contenido
    window.addEventListener('click', (e) => {
        if (e.target == modal) {
            modal.style.display = 'none';
        }
    });
});