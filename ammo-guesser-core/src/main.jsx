import React from "react";
import { createRoot } from "react-dom/client";
import LanguageSwitcher from "./components/LanguageSwitcher.jsx";
import MotionEffects from "./components/MotionEffects.jsx";
import "./motion.css";

const rootElement = document.getElementById("language-switcher-root");

if (rootElement) {
  createRoot(rootElement).render(
    <React.StrictMode>
      <>
        <LanguageSwitcher />
        <MotionEffects />
      </>
    </React.StrictMode>
  );
}
