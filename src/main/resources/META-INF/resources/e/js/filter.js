/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */


function toggleMultiSelect(display) {
    const container = display.closest('.multi-select-container');
    if (!container) {
        return;
    }
    const dropdown = container.querySelector('.multi-select-dropdown');
    if (!dropdown) {
        return;
    }
    document.querySelectorAll('.multi-select-dropdown.open').forEach(function (element) {
        if (element !== dropdown) {
            element.classList.remove('open');
        }
    });
    dropdown.classList.toggle('open');
}

function findMultiSelectCheckbox(container, value) {
    const checkboxes = container.querySelectorAll('input[type="checkbox"]');
    for (let i = 0; i < checkboxes.length; i++) {
        if (checkboxes[i].value === value) {
            return checkboxes[i];
        }
    }
    return null;
}

function selectMultiValue(option) {
    const container = option.closest('.multi-select-container');
    if (!container) {
        return;
    }
    const checkbox = findMultiSelectCheckbox(container, option.dataset.value);
    if (!checkbox) {
        return;
    }
    checkbox.checked = !checkbox.checked;
    option.classList.toggle('selected', checkbox.checked);
    updateMultiSelectDisplay(container);
}

function updateMultiSelectDisplay(container) {
    const tagsContainer = container.querySelector('.multi-select-tags');
    if (!tagsContainer) {
        return;
    }
    const options = container.querySelectorAll('.multi-select-option');
    tagsContainer.innerHTML = '';
    let selectedCount = 0;

    options.forEach(function (option) {
        const checkbox = findMultiSelectCheckbox(container, option.dataset.value);
        if (checkbox && checkbox.checked) {
            selectedCount++;
            option.classList.add('selected');

            const tag = document.createElement('span');
            tag.className = 'multi-select-tag';

            const labelElement = document.createElement('span');
            labelElement.textContent = option.dataset.label;

            const removeElement = document.createElement('span');
            removeElement.className = 'multi-select-tag-remove';
            removeElement.textContent = '×';
            removeElement.onclick = function (event) {
                event.stopPropagation();
                checkbox.checked = false;
                option.classList.remove('selected');
                updateMultiSelectDisplay(container);
            };

            tag.appendChild(labelElement);
            tag.appendChild(removeElement);
            tagsContainer.appendChild(tag);
        } else {
            option.classList.remove('selected');
        }
    });

    if (selectedCount === 0) {
        const span = document.createElement('span');
        span.className = 'multi-select-placeholder';
        span.textContent = 'Veuillez sélectionner';
        tagsContainer.appendChild(span);
    }
}

function initAllMultiSelects() {
    document.querySelectorAll('.multi-select-container').forEach(function (container) {
        updateMultiSelectDisplay(container);
    });
}

if (!window.__eFilterInitialized) {
    window.__eFilterInitialized = true;

    document.addEventListener('click', function (event) {
        document.querySelectorAll('.multi-select-container').forEach(function (container) {
            if (!container.contains(event.target)) {
                const dropdown = container.querySelector('.multi-select-dropdown');
                if (dropdown) {
                    dropdown.classList.remove('open');
                }
            }
        });
    });

    if (document.readyState === 'loading') {
        document.addEventListener('DOMContentLoaded', initAllMultiSelects);
    } else {
        initAllMultiSelects();
    }

    if (window.faces && window.faces.ajax && window.faces.ajax.addOnEvent) {
        window.faces.ajax.addOnEvent(function (data) {
            if (data.status === 'success') {
                initAllMultiSelects();
            }
        });
    }
}