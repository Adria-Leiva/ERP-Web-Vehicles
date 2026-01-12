// =========   VALIDACIÓ DEL FORMULARI DE REGISTRE   =========
document.addEventListener('DOMContentLoaded', function() {
    const registerForm = document.getElementById('registerForm');
    const emailInput = document.getElementById('email');
    const passwordInput = document.getElementById('password');
    
    // Expressió regular per validar email
    const emailRegex = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;
    
    // Funció per mostrar missatge d'error
    function showError(input, message) {
        const inputGroup = input.closest('.input-group');
        let errorElement = inputGroup.querySelector('.error-message');
        
        if (!errorElement) {
            errorElement = document.createElement('div');
            errorElement.className = 'error-message';
            inputGroup.appendChild(errorElement);
        }
        
        errorElement.textContent = message;
        errorElement.style.color = '#e74c3c';
        errorElement.style.fontSize = '0.85em';
        errorElement.style.marginTop = '5px';
        
        input.style.borderColor = '#e74c3c';
        input.style.backgroundColor = '#fff5f5';
    }
    
    // Funció per eliminar missatge d'error
    function clearError(input) {
        const inputGroup = input.closest('.input-group');
        const errorElement = inputGroup.querySelector('.error-message');
        
        if (errorElement) {
            errorElement.remove();
        }
        
        input.style.borderColor = '';
        input.style.backgroundColor = '';
    }
    
    // Validació en temps real de l'email
    emailInput.addEventListener('input', function() {
        clearError(emailInput);
        
        if (!emailRegex.test(emailInput.value.trim())) {
            showError(emailInput, 'Si us plau, introdueix un email vàlid');
        }
    });
    
    // Validació en temps real de la contrasenya
    passwordInput.addEventListener('input', function() {
        clearError(passwordInput);
        
        if (passwordInput.value.length < 6) {
            showError(passwordInput, 'La contrasenya ha de tenir almenys 6 caràcters');
        }
    });
    
    // Validació en enviar el formulari
    registerForm.addEventListener('submit', function(event) {
        event.preventDefault();
        
        let isValid = true;
        
        // Validar email
        const emailValue = emailInput.value.trim();
        if (!emailValue) {
            showError(emailInput, 'L\'email és obligatori');
            isValid = false;
        } else if (!emailRegex.test(emailValue)) {
            showError(emailInput, 'Si us plau, introdueix un email vàlid');
            isValid = false;
        }
        
        // Validar contrasenya
        const passwordValue = passwordInput.value;
        if (!passwordValue) {
            showError(passwordInput, 'La contrasenya és obligatòria');
            isValid = false;
        } else if (passwordValue.length < 6) {
            showError(passwordInput, 'La contrasenya ha de tenir almenys 6 caràcters');
            isValid = false;
        }
        
        // Si tot és vàlid, simular enviament
        if (isValid) {
            // Deshabilitar el botó per evitar múltiples clics
            const submitButton = registerForm.querySelector('.btn-continuar');
            const originalText = submitButton.textContent;
            submitButton.textContent = 'PROCESSANT...';
            submitButton.disabled = true;
            
            // Simular una petició al servidor
            setTimeout(function() {
                // Aquí aniria la lògica real d'enviament al servidor
                console.log('Dades del registre:');
                console.log('Email:', emailValue);
                console.log('Contrasenya:', passwordValue);
                
                // Mostrar missatge d'èxit
                alert('Registre completat amb èxit! Redirigint...');
                
                // Restaurar el botó
                submitButton.textContent = originalText;
                submitButton.disabled = false;
                
                // Redirigir a una pàgina d'inici de sessió o dashboard
                // window.location.href = 'login.html';
                
            }, 1500);
        }
    });
    
    // Netejar errors en focus
    emailInput.addEventListener('focus', function() {
        clearError(emailInput);
    });
    
    passwordInput.addEventListener('focus', function() {
        clearError(passwordInput);
    });
});

// =========   ANIMACIÓ DE CARREGA   =========
// Mostrar una animació de càrrega quan es processa el registre
function showLoadingAnimation() {
    const loadingOverlay = document.createElement('div');
    loadingOverlay.id = 'loadingOverlay';
    loadingOverlay.style.cssText = `
        position: fixed;
        top: 0;
        left: 0;
        right: 0;
        bottom: 0;
        background-color: rgba(255, 255, 255, 0.9);
        display: flex;
        justify-content: center;
        align-items: center;
        z-index: 1000;
    `;
    
    const spinner = document.createElement('div');
    spinner.style.cssText = `
        width: 50px;
        height: 50px;
        border: 5px solid #f3f3f3;
        border-top: 5px solid var(--color-medium-green-border);
        border-radius: 50%;
        animation: spin 1s linear infinite;
    `;
    
    const style = document.createElement('style');
    style.textContent = `
        @keyframes spin {
            0% { transform: rotate(0deg); }
            100% { transform: rotate(360deg); }
        }
    `;
    
    document.head.appendChild(style);
    loadingOverlay.appendChild(spinner);
    document.body.appendChild(loadingOverlay);
    
    return loadingOverlay;
}

// Funció per amagar l'animació de càrrega
function hideLoadingAnimation(overlay) {
    if (overlay && overlay.parentNode) {
        overlay.parentNode.removeChild(overlay);
    }
}