document.getElementById('toggleAddAgent').addEventListener('click', function() {
    var card = document.getElementById('newAgentCard');
    var isHidden = card.style.display === 'none';
          
    if (isHidden) {
        card.style.display = 'block';
        this.textContent = 'Ocultar Formulari';
    } else {
        card.style.display = 'none';
        this.textContent = 'Afegir Agent';
    }
});