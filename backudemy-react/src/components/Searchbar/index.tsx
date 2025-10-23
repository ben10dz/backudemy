import React from "react";
import "./style.css";
export default function Searchbar() {
  return (
    <form className="search-form" role="search" onSubmit={(e) => e.preventDefault()}>
      <div className="search-bar">
        <input aria-label="Search" type="text" placeholder="Search..." />
        <button
          type="submit"
          className="ud-btn ud-btn-medium ud-btn-ghost ud-btn-text-sm ud-btn-icon ud-btn-icon-medium"
        >
          <svg
            aria-hidden="true"
            focusable="false"
            className="ud-icon ud-icon-small ud-icon-color-neutral"
          >
            <use xlinkHref="#icon-search"></use>
          </svg>
        </button>
      </div>
    </form>
  );
}
