/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */


(() => {
    const SAMPLE_PRODUCTS = [
        {nom: "Galaxy A55", marque: "Samsung", prix: 450.0, stock: 25, disponible: true, dateCreation: "2025-02-10", statut: "DISPONIBLE", categorie: "Smartphone"},
        {nom: "Galaxy S25", marque: "Samsung", prix: 950.0, stock: 10, disponible: false, dateCreation: "2025-03-10", statut: "ARCHIVE", categorie: "Smartphone"},
        {nom: "Pixel 9", marque: "Google", prix: 799.0, stock: 14, disponible: true, dateCreation: "2025-04-18", statut: "DISPONIBLE", categorie: "Smartphone"},
        {nom: "ThinkPad X1", marque: "Lenovo", prix: 1650.0, stock: 6, disponible: true, dateCreation: "2025-01-22", statut: "DISPONIBLE", categorie: "Ordinateur"},
        {nom: "WH-1000XM5", marque: "Sony", prix: 340.0, stock: 0, disponible: false, dateCreation: "2025-05-05", statut: "RUPTURE_STOCK", categorie: "Audio"},
        {nom: "Inspiron 15", marque: "Dell", prix: 680.0, stock: 19, disponible: true, dateCreation: "2025-06-12", statut: "DISPONIBLE", categorie: "Ordinateur"}
    ];

    const FIELD_DEFS = {
        marque: {
            label: "Marque",
            type: "text",
            ops: [
                {id: "contains", label: "contient"},
                {id: "equal", label: "égal à"},
                {id: "notEqual", label: "différent de"},
                {id: "startsWith", label: "commence par"},
                {id: "endsWith", label: "finit par"}
            ]
        },
        prix: {
            label: "Prix",
            type: "number",
            ops: [
                {id: "between", label: "entre"},
                {id: "equal", label: "égal à"},
                {id: "notEqual", label: "différent de"},
                {id: "gt", label: "supérieur à"},
                {id: "gte", label: "supérieur ou égal à"},
                {id: "lt", label: "inférieur à"},
                {id: "lte", label: "inférieur ou égal à"}
            ]
        },
        stock: {
            label: "Stock",
            type: "number",
            ops: [
                {id: "gte", label: "supérieur ou égal à"},
                {id: "between", label: "entre"},
                {id: "equal", label: "égal à"},
                {id: "gt", label: "supérieur à"},
                {id: "lt", label: "inférieur à"}
            ]
        },
        disponible: {
            label: "Disponible",
            type: "bool",
            ops: [
                {id: "isTrue", label: "est vrai"},
                {id: "isFalse", label: "est faux"}
            ]
        },
        dateCreation: {
            label: "Date de création",
            type: "date",
            ops: [
                {id: "between", label: "entre"},
                {id: "before", label: "avant"},
                {id: "after", label: "après"},
                {id: "equal", label: "égal à"}
            ]
        },
        statut: {
            label: "Statut",
            type: "select",
            options: ["DISPONIBLE", "RUPTURE_STOCK", "ARCHIVE"],
            ops: [
                {id: "equal", label: "égal à"},
                {id: "notEqual", label: "différent de"}
            ]
        },
        categorie: {
            label: "Catégorie",
            type: "multiselect",
            options: ["Smartphone", "Ordinateur", "Audio"],
            ops: [
                {id: "in", label: "est dans"},
                {id: "notIn", label: "n'est pas dans"}
            ]
        }
    };

    const defaultLines = () => [
            {id: 1, field: "prix", op: "between", v1: "450", v2: "2000"},
            {id: 2, field: "marque", op: "contains", v1: "Sam", v2: ""},
            {id: 3, field: "categorie", op: "in", values: ["Smartphone", "Ordinateur"]}
        ];

    let nextId = 4;
    let activeLines = defaultLines();
    let openMultiId = null;

    const rowsEl = document.getElementById("simRows");
    const fieldSelect = document.getElementById("simFieldSelect");
    const tableBody = document.getElementById("simTableBody");
    const countEl = document.getElementById("simCount");

    // Mode clair / sombre
    const themeToggle = document.getElementById("themeToggle");
    const themeIcon = themeToggle.querySelector(".theme-icon");
    const themeLabel = themeToggle.querySelector(".theme-label");

    const MOON_SVG = '<svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg>';
    const SUN_SVG = '<svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="12" r="5"/><line x1="12" y1="1" x2="12" y2="3"/><line x1="12" y1="21" x2="12" y2="23"/><line x1="4.22" y1="4.22" x2="5.64" y2="5.64"/><line x1="18.36" y1="18.36" x2="19.78" y2="19.78"/><line x1="1" y1="12" x2="3" y2="12"/><line x1="21" y1="12" x2="23" y2="12"/><line x1="4.22" y1="19.78" x2="5.64" y2="18.36"/><line x1="18.36" y1="5.64" x2="19.78" y2="4.22"/></svg>';

    function applyTheme(theme) {
        const isDark = theme === "dark";
        document.documentElement.setAttribute("data-theme", isDark ? "dark" : "light");
        themeIcon.innerHTML = isDark ? SUN_SVG : MOON_SVG;
        themeLabel.textContent = isDark ? "Clair" : "Sombre";
        themeToggle.setAttribute("aria-pressed", String(isDark));
        themeToggle.setAttribute("aria-label", isDark ? "Activer le mode clair" : "Activer le mode sombre");
    }

    applyTheme(document.documentElement.getAttribute("data-theme") === "dark" ? "dark" : "light");

    themeToggle.addEventListener("click", () => {
        const next = document.documentElement.getAttribute("data-theme") === "dark" ? "light" : "dark";
        applyTheme(next);
        try {
            localStorage.setItem("theme", next);
        } catch {
        }
    });

    if (window.matchMedia) {
        window.matchMedia("(prefers-color-scheme: dark)").addEventListener("change", (e) => {
            try {
                if (!localStorage.getItem("theme")) {
                    applyTheme(e.matches ? "dark" : "light");
                }
            } catch {
            }
        });
    }

    function renderRows() {
        rowsEl.innerHTML = "";

        activeLines.forEach((line) => {
            const def = FIELD_DEFS[line.field];
            const row = document.createElement("div");
            row.className = "filter-row";

            const label = document.createElement("span");
            label.className = "filter-row-label";
            label.textContent = def.label;
            row.appendChild(label);

            const opSelect = document.createElement("select");
            opSelect.className = "filter-control";
            def.ops.forEach((op) => {
                const opt = document.createElement("option");
                opt.value = op.id;
                opt.textContent = op.label;
                if (op.id === line.op)
                    opt.selected = true;
                opSelect.appendChild(opt);
            });
            opSelect.addEventListener("change", (e) => {
                line.op = e.target.value;
                renderRows();
            });
            row.appendChild(opSelect);

            const valuesWrap = document.createElement("div");
            valuesWrap.className = "filter-values";

            if (def.type === "bool") {
                const hint = document.createElement("span");
                hint.className = "filter-no-value";
                hint.textContent = "Aucune valeur à saisir";
                valuesWrap.appendChild(hint);
            } else if (def.type === "select") {
                const sel = document.createElement("select");
                sel.className = "filter-control";
                def.options.forEach((val) => {
                    const opt = document.createElement("option");
                    opt.value = val;
                    opt.textContent = val;
                    if (val === line.v1)
                        opt.selected = true;
                    sel.appendChild(opt);
                });
                if (!line.v1)
                    line.v1 = def.options[0];
                sel.addEventListener("change", (e) => {
                    line.v1 = e.target.value;
                });
                valuesWrap.appendChild(sel);
            } else if (def.type === "multiselect") {
                if (!Array.isArray(line.values)) {
                    line.values = [];
                }
                const isOpen = openMultiId === line.id;

                const wrapper = document.createElement("div");
                wrapper.className = isOpen ? "ms-wrapper open" : "ms-wrapper";

                const trigger = document.createElement("div");
                trigger.className = "ms-trigger filter-control";
                trigger.setAttribute("role", "combobox");
                trigger.setAttribute("aria-expanded", String(isOpen));
                trigger.tabIndex = 0;

                if (line.values.length === 0) {
                    const placeholder = document.createElement("span");
                    placeholder.className = "ms-placeholder";
                    placeholder.textContent = "-- Choisir une ou plusieurs valeurs --";
                    trigger.appendChild(placeholder);
                } else {
                    line.values.forEach((val) => {
                        const chip = document.createElement("span");
                        chip.className = "ms-chip";

                        const chipText = document.createTextNode(val);
                        chip.appendChild(chipText);

                        const chipRemove = document.createElement("button");
                        chipRemove.type = "button";
                        chipRemove.className = "ms-chip-remove";
                        chipRemove.setAttribute("aria-label", `Retirer ${val}`);
                        chipRemove.textContent = "×";
                        chipRemove.addEventListener("click", (e) => {
                            e.stopPropagation();
                            line.values = line.values.filter((item) => item !== val);
                            renderRows();
                        });
                        chip.appendChild(chipRemove);

                        trigger.appendChild(chip);
                    });
                }

                const caret = document.createElement("span");
                caret.className = "ms-caret";
                caret.setAttribute("aria-hidden", "true");
                caret.textContent = "▾";
                trigger.appendChild(caret);

                const toggleDropdown = (e) => {
                    e.stopPropagation();
                    openMultiId = openMultiId === line.id ? null : line.id;
                    renderRows();
                };

                trigger.addEventListener("click", toggleDropdown);
                trigger.addEventListener("keydown", (e) => {
                    if (e.key === "Enter" || e.key === " ") {
                        e.preventDefault();
                        toggleDropdown(e);
                    }
                });

                wrapper.appendChild(trigger);

                if (isOpen) {
                    const dropdown = document.createElement("div");
                    dropdown.className = "ms-dropdown";
                    dropdown.addEventListener("click", (e) => e.stopPropagation());

                    def.options.forEach((val) => {
                        const checked = line.values.includes(val);
                        const optionLabel = document.createElement("label");
                        optionLabel.className = checked ? "ms-option selected" : "ms-option";

                        const checkbox = document.createElement("input");
                        checkbox.type = "checkbox";
                        checkbox.checked = checked;
                        checkbox.addEventListener("change", () => {
                            if (checkbox.checked) {
                                if (!line.values.includes(val)) {
                                    line.values.push(val);
                                }
                            } else {
                                line.values = line.values.filter((item) => item !== val);
                            }
                            renderRows();
                        });

                        const optionText = document.createElement("span");
                        optionText.textContent = val;

                        optionLabel.appendChild(checkbox);
                        optionLabel.appendChild(optionText);
                        dropdown.appendChild(optionLabel);
                    });

                    wrapper.appendChild(dropdown);
                }

                valuesWrap.appendChild(wrapper);
            } else {
                const input1 = document.createElement("input");
                input1.className = "filter-control";
                input1.type = def.type === "number" ? "number" : def.type === "date" ? "date" : "text";
                input1.value = line.v1;
                input1.placeholder = line.op === "between" ? "Min" : "Valeur";
                input1.addEventListener("input", (e) => {
                    line.v1 = e.target.value;
                });
                valuesWrap.appendChild(input1);

                if (line.op === "between") {
                    const input2 = document.createElement("input");
                    input2.className = "filter-control";
                    input2.type = def.type === "number" ? "number" : "date";
                    input2.value = line.v2;
                    input2.placeholder = "Max";
                    input2.addEventListener("input", (e) => {
                        line.v2 = e.target.value;
                    });
                    valuesWrap.appendChild(input2);
                }
            }

            row.appendChild(valuesWrap);

            const removeBtn = document.createElement("button");
            removeBtn.type = "button";
            removeBtn.className = "btn-remove";
            removeBtn.title = "Supprimer ce filtre";
            removeBtn.setAttribute("aria-label", `Supprimer le filtre ${def.label}`);
            removeBtn.textContent = "×";
            removeBtn.addEventListener("click", () => {
                if (openMultiId === line.id) {
                    openMultiId = null;
                }
                activeLines = activeLines.filter((item) => item.id !== line.id);
                renderRows();
            });
            row.appendChild(removeBtn);

            rowsEl.appendChild(row);
        });
    }

    function matchesLine(product, line) {
        const def = FIELD_DEFS[line.field];
        const value = product[line.field];

        if (def.type === "bool") {
            return line.op === "isTrue" ? value === true : value === false;
        }

        if (def.type === "text") {
            const needle = (line.v1 || "").trim().toLowerCase();
            if (!needle)
                return true;
            const hay = String(value).toLowerCase();
            if (line.op === "contains")
                return hay.includes(needle);
            if (line.op === "equal")
                return hay === needle;
            if (line.op === "notEqual")
                return hay !== needle;
            if (line.op === "startsWith")
                return hay.startsWith(needle);
            if (line.op === "endsWith")
                return hay.endsWith(needle);
            return true;
        }

        if (def.type === "number") {
            const n1 = line.v1 !== "" ? Number(line.v1) : null;
            const n2 = line.v2 !== "" ? Number(line.v2) : null;
            if (line.op === "between") {
                if (n1 !== null && value < n1)
                    return false;
                if (n2 !== null && value > n2)
                    return false;
                return true;
            }
            if (n1 === null)
                return true;
            if (line.op === "equal")
                return value === n1;
            if (line.op === "notEqual")
                return value !== n1;
            if (line.op === "gt")
                return value > n1;
            if (line.op === "gte")
                return value >= n1;
            if (line.op === "lt")
                return value < n1;
            if (line.op === "lte")
                return value <= n1;
            return true;
        }

        if (def.type === "date") {
            const d1 = line.v1 || "";
            const d2 = line.v2 || "";
            if (line.op === "between") {
                if (d1 && value < d1)
                    return false;
                if (d2 && value > d2)
                    return false;
                return true;
            }
            if (!d1)
                return true;
            if (line.op === "before")
                return value < d1;
            if (line.op === "after")
                return value > d1;
            if (line.op === "equal")
                return value === d1;
            return true;
        }

        if (def.type === "select") {
            if (!line.v1)
                return true;
            return line.op === "equal" ? value === line.v1 : value !== line.v1;
        }

        if (def.type === "multiselect") {
            const selected = Array.isArray(line.values) ? line.values : [];
            if (selected.length === 0)
                return true;
            return line.op === "in" ? selected.includes(value) : !selected.includes(value);
        }

        return true;
    }

    function applyFilters() {
        const filtered = SAMPLE_PRODUCTS.filter((p) =>
            activeLines.every((line) => matchesLine(p, line))
        );

        countEl.textContent = `${filtered.length} / ${SAMPLE_PRODUCTS.length} produit(s)`;
        tableBody.innerHTML = "";

        if (filtered.length === 0) {
            const tr = document.createElement("tr");
            const td = document.createElement("td");
            td.colSpan = 8;
            td.className = "empty-cell";
            td.textContent = "Aucun produit ne correspond aux filtres sélectionnés.";
            tr.appendChild(td);
            tableBody.appendChild(tr);
            return;
        }

        filtered.forEach((p) => {
            const tr = document.createElement("tr");
            const cells = [
                p.nom,
                p.marque,
                `${p.prix.toFixed(1)} €`,
                String(p.stock)
            ];
            cells.forEach((text) => {
                const td = document.createElement("td");
                td.textContent = text;
                tr.appendChild(td);
            });

            const dispTd = document.createElement("td");
            const badge = document.createElement("span");
            badge.className = p.disponible ? "badge-yes" : "badge-no";
            badge.textContent = p.disponible ? "Oui" : "Non";
            dispTd.appendChild(badge);
            tr.appendChild(dispTd);

            [p.dateCreation, p.statut, p.categorie].forEach((text) => {
                const td = document.createElement("td");
                td.textContent = text;
                tr.appendChild(td);
            });

            tableBody.appendChild(tr);
        });
    }

    fieldSelect.addEventListener("change", (e) => {
        const field = e.target.value;
        if (!field)
            return;
        const def = FIELD_DEFS[field];
        activeLines.push({
            id: nextId++,
            field,
            op: def.ops[0].id,
            v1: def.type === "select" ? def.options[0] : "",
            v2: "",
            values: def.type === "multiselect" ? [] : undefined
        });
        fieldSelect.value = "";
        openMultiId = null;
        renderRows();
    });

    document.getElementById("simApply").addEventListener("click", () => {
        openMultiId = null;
        renderRows();
        applyFilters();
    });

    document.getElementById("simReset").addEventListener("click", () => {
        openMultiId = null;
        activeLines = [];
        renderRows();
        applyFilters();
    });

    document.addEventListener("click", () => {
        if (openMultiId !== null) {
            openMultiId = null;
            renderRows();
        }
    });

    document.addEventListener("keydown", (e) => {
        if (e.key === "Escape" && openMultiId !== null) {
            openMultiId = null;
            renderRows();
        }
    });

    // Tabs
    document.querySelectorAll(".tab-btn").forEach((btn) => {
        btn.addEventListener("click", () => {
            document.querySelectorAll(".tab-btn").forEach((b) => {
                b.classList.remove("active");
                b.setAttribute("aria-selected", "false");
            });
            document.querySelectorAll(".tab-panel").forEach((panel) => {
                panel.classList.remove("active");
            });
            btn.classList.add("active");
            btn.setAttribute("aria-selected", "true");
            document.getElementById(`tab-${btn.dataset.tab}`).classList.add("active");
        });
    });

    // Copy buttons
    document.querySelectorAll(".copy-btn").forEach((btn) => {
        btn.addEventListener("click", async () => {
            const code = btn.parentElement.querySelector("code").textContent;
            try {
                await navigator.clipboard.writeText(code);
            } catch {
                const ta = document.createElement("textarea");
                ta.value = code;
                document.body.appendChild(ta);
                ta.select();
                document.execCommand("copy");
                document.body.removeChild(ta);
            }
            const original = btn.textContent;
            btn.textContent = "Copié !";
            setTimeout(() => {
                btn.textContent = original;
            }, 1500);
        });
    });

    renderRows();
    applyFilters();
})();
