document.addEventListener('DOMContentLoaded', function () {
    const components = document.querySelectorAll('.simple-card');

    components.forEach(function (component) {
        const button = component.querySelector('.simple-card__button');

        if (!button) {
            return;
        }

        button.addEventListener('click', function () {
            alert('Simple Card button clicked');
            console.log('Simple Card button clicked');
        });
    });
});