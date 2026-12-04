import { useEffect, useState } from "react";

/**
 * Small UI animations driven by React.
 *
 * The existing game is still rendered by its original HTML/JavaScript.
 * This component enhances those elements without taking over their logic.
 */
export default function MotionEffects() {
  const [pageEntered, setPageEntered] = useState(false);

  useEffect(() => {
    const frame = window.requestAnimationFrame(() => setPageEntered(true));
    return () => window.cancelAnimationFrame(frame);
  }, []);

  useEffect(() => {
    if (!pageEntered) return undefined;

    document.body.classList.add("react-motion-ready");
    return () => document.body.classList.remove("react-motion-ready");
  }, [pageEntered]);

  useEffect(() => {
    function handleClick(event) {
      if (!(event.target instanceof Element)) return;

      const button = event.target.closest("button:not(:disabled)");
      if (!button) return;

      // Restart the short animation when the same button is clicked again.
      button.classList.remove("react-click-pop");
      void button.offsetWidth;
      button.classList.add("react-click-pop");
    }

    function handleAnimationEnd(event) {
      if (
        event.animationName === "react-button-pop" &&
        event.target instanceof Element
      ) {
        event.target.classList.remove("react-click-pop");
      }
    }

    document.addEventListener("click", handleClick);
    document.addEventListener("animationend", handleAnimationEnd);

    return () => {
      document.removeEventListener("click", handleClick);
      document.removeEventListener("animationend", handleAnimationEnd);
    };
  }, []);

  return null;
}
