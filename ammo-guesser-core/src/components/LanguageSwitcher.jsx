import React, { useState } from "react";

const LANGUAGES = [
  { code: "pt", flag: "🇧🇷", label: "Português", shortLabel: "PT" },
  { code: "en", flag: "🇺🇸", label: "English", shortLabel: "EN" },
  { code: "ru", flag: "🇷🇺", label: "Русский", shortLabel: "RU" }
];

function readSavedLanguage() {
  try {
    const saved = window.localStorage.getItem("ammo-language");
    return LANGUAGES.some((language) => language.code === saved) ? saved : "pt";
  } catch {
    return "pt";
  }
}

export default function LanguageSwitcher() {
  const [activeLanguage, setActiveLanguage] = useState(readSavedLanguage);

  function selectLanguage(language) {
    if (language === activeLanguage) return;

    setActiveLanguage(language);

    // O jogo clássico mantém as traduções. O evento conecta o componente React
    // ao código existente sem misturar os estados das duas partes.
    window.dispatchEvent(
      new CustomEvent("ammo-guesser-language-change", {
        detail: language
      })
    );
  }

  return (
    <nav className="language-switch" aria-label="Language selector" role="group">
      {LANGUAGES.map((language) => {
        const selected = activeLanguage === language.code;

        return (
          <button
            key={language.code}
            className={`lang-btn${selected ? " active" : ""}`}
            type="button"
            aria-label={language.label}
            aria-pressed={selected}
            title={language.label}
            onClick={() => selectLanguage(language.code)}
          >
            <span aria-hidden="true">{language.flag}</span>
            <span>{language.shortLabel}</span>
          </button>
        );
      })}
    </nav>
  );
}
