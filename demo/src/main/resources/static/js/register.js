// Actualitzo la meva funció de format de targeta
function formatCard(input) {
    let value = input.value.replace(/\D/g, ''); // Elimino el que no sigui número
    let formattedValue = value.match(/.{1,4}/g);
    input.value = formattedValue ? formattedValue.join(' ') : value;
}

// Actualitzo la meva funció de format de telèfon (XXX XX XX XX)
function formatPhone(input) {
    let value = input.value.replace(/\D/g, '');
    let parts = [];
    if (value.length > 0) parts.push(value.substring(0, 3));
    if (value.length > 3) parts.push(value.substring(3, 5));
    if (value.length > 5) parts.push(value.substring(5, 7));
    if (value.length > 7) parts.push(value.substring(7, 9));
    input.value = parts.join(' ');
}

// Revisa que els teus selectors coincideixin amb els names de l'HTML
document.addEventListener('DOMContentLoaded', () => {
    const cardInput = document.querySelector('input[name="numeroTargetaCredit"]');
    const phoneInput = document.querySelector('input[name="telefon"]');

    if (cardInput) cardInput.addEventListener('input', (e) => formatCard(e.target));
    if (phoneInput) phoneInput.addEventListener('input', (e) => formatPhone(e.target));
});