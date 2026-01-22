//----------------------------------- FORMAT TARGETA DE CRÈDIT -------------------------------
// Dona format a la targeta: XXXX XXXX XXXX XXXX
function formatCard(input) {
    // Elimino qualsevol caràcter que no sigui un número
    let value = input.value.replace(/\D/g, '');

    // Divideixo el número en blocs de 4 dígits
    let formattedValue = value.match(/.{1,4}/g);

    // Afegeixo espais entre blocs si existeixen
    input.value = formattedValue ? formattedValue.join(' ') : value;
}


//----------------------------------- FORMAT TELÈFON -------------------------------
// Dona format al telèfon: XXX XX XX XX
function formatPhone(input) {
    // Elimino qualsevol caràcter que no sigui un número
    let value = input.value.replace(/\D/g, '');
    let parts = [];

    // Creo els diferents blocs segons la longitud
    if (value.length > 0) parts.push(value.substring(0, 3));
    if (value.length > 3) parts.push(value.substring(3, 5));
    if (value.length > 5) parts.push(value.substring(5, 7));
    if (value.length > 7) parts.push(value.substring(7, 9));

    // Uneixo els blocs amb espais
    input.value = parts.join(' ');
}


//----------------------------------- INICIALITZACIÓ D'EVENTS -------------------------------
// Assigno els listeners quan el DOM està carregat
document.addEventListener('DOMContentLoaded', () => {
    // Selecciono els inputs segons el seu atribut name
    const cardInput = document.querySelector('input[name="numeroTargetaCredit"]');
    const phoneInput = document.querySelector('input[name="telefon"]');

    // Aplico el format corresponent a cada input
    if (cardInput) {
        cardInput.addEventListener('input', (e) => formatCard(e.target));
    }

    if (phoneInput) {
        phoneInput.addEventListener('input', (e) => formatPhone(e.target));
    }
});


//----------------------------------- DATA MÍNIMA DE CADUCITAT -------------------------------
// Estableix com a data mínima el dia de demà
document.addEventListener('DOMContentLoaded', () => {
    // Data d'avui
    const avui = new Date();

    // Calculo la data de demà
    const dema = new Date(avui);
    dema.setDate(avui.getDate() + 1);

    // Format YYYY-MM-DD (necessari per input type="date")
    const dataMinima = dema.toISOString().split('T')[0];

    // Inputs de caducitat
    const inputCadLlicencia = document.getElementById('caducitat-llicencia');
    const inputCadDni = document.getElementById('caducitat-dni');

    // Assigno la data mínima si existeixen
    if (inputCadLlicencia) inputCadLlicencia.min = dataMinima;
    if (inputCadDni) inputCadDni.min = dataMinima;
});


//----------------------------------- PREVISUALITZACIÓ D'IMATGES -------------------------------
// Mostra una previsualització de la imatge seleccionada
function previewImage(inputElement, placeholderId) {
    const file = inputElement.files[0];
    const placeholder = document.getElementById(placeholderId);

    // Si no hi ha fitxer, no faig res
    if (!file) return;

    const reader = new FileReader();

    reader.onload = function (e) {
        // Mantinc el text original del span
        const spanText = placeholder.querySelector('span')?.textContent || '';

        // Substitueixo el contingut pel preview de la imatge
        placeholder.innerHTML = `
            <img src="${e.target.result}" 
                 alt="Foto"
                 style="
                    width:100%;
                    height:100%;
                    object-fit:cover;
                    position:absolute;
                    top:0;
                    left:0;
                 ">
            <span style="
                position:absolute;
                top:10px;
                left:10px;
                background:rgba(255,255,255,0.7);
                padding:2px 6px;
                border-radius:3px;
                font-weight:bold;
            ">
                ${spanText}
            </span>
            <div class="corners"></div>
        `;
    };

    // Llegeixo el fitxer com a base64
    reader.readAsDataURL(file);
}


//----------------------------------- EVENTS INPUT FILE -------------------------------
// Previsualització de la foto de la llicència
document.getElementById('fotoLlicencia')?.addEventListener('change', function () {
    previewImage(this, 'photoPlaceholderLlicencia');
});

// Previsualització de la foto del DNI
document.getElementById('fotoDNI')?.addEventListener('change', function () {
    previewImage(this, 'photoPlaceholderDNI');
});