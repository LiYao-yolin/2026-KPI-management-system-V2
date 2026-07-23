document.addEventListener('DOMContentLoaded', function() {
    // for each element with class 'required-input', add event listeners to validate on blur
    const requiredInputs = document.querySelectorAll('.required-input');
    requiredInputs.forEach(input => {
        input.addEventListener('blur', function() {
            if (!input.value.trim()) {
                input.classList.add('input-error');
            } else {
                input.classList.remove('input-error');
            }
        });
        input.addEventListener('input', function() {
            if (input.value.trim()) {
                input.classList.remove('input-error');
            }
        });
    });
});
