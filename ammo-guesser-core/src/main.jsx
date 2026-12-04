import React from "react";
import { createRoot } from "react-dom/client";
import LanguageSwitcher from "./components/LanguageSwitcher.jsx";

const rootElement = document.getElementById("language-switcher-root");

if (rootElement) {
  createRoot(rootElement).render(
    <React.StrictMode>
      <LanguageSwitcher />
    </React.StrictMode>
  );
}
