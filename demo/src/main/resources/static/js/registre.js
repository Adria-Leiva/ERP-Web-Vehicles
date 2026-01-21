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

// Estableixo la data mínima per als camps de caducitat (demà)
document.addEventListener('DOMContentLoaded', () => {
    // Calculo la data de demà
    const avui = new Date();
    const dema = new Date(avui);
    dema.setDate(avui.getDate() + 1);

    // Li dono format YYYY-MM-DD que és el que accepta l'input date
    const dataMinima = dema.toISOString().split('T')[0];

    // Aplico la restricció als dos inputs
    const inputCadLlicencia = document.getElementById('caducitat-llicencia');
    const inputCadDni = document.getElementById('caducitat-dni');

    if (inputCadLlicencia) inputCadLlicencia.min = dataMinima;
    if (inputCadDni) inputCadDni.min = dataMinima;
});

function previewImage(inputElement, placeholderId) {
    const file = inputElement.files[0];
    const placeholder = document.getElementById(placeholderId);
    if (!file) return;

    const reader = new FileReader();
    reader.onload = function(e) {
        // Mantén el span flotant sobre la imatge
        const spanText = placeholder.querySelector('span')?.textContent || '';
        placeholder.innerHTML = `
            <img src="${e.target.result}" alt="Foto" style="width:100%; height:100%; object-fit:cover; position:absolute; top:0; left:0;">
            <span style="position:absolute; top:10px; left:10px; background:rgba(255,255,255,0.7); padding:2px 6px; border-radius:3px; font-weight:bold;">${spanText}</span>
            <div class="corners"></div>
        `;
    };
    reader.readAsDataURL(file);
}

document.getElementById('fotoLlicencia').addEventListener('change', function() {
    previewImage(this, 'photoPlaceholderLlicencia');
});

document.getElementById('fotoDNI').addEventListener('change', function() {
    previewImage(this, 'photoPlaceholderDNI');
});