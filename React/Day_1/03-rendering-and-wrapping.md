# 3. Ways of Executing React & Wrapping Elements

Goal: show an `<h1>` on the page inside `<div id="root"></div>`.

## 3.1 Way 1 – Plain JavaScript (DOM Manipulation)
No React at all – this is the "old" way and shows what React simplifies.

```js
// create element
let elem = document.createElement("h1");

// add content
elem.innerText = "Welcome to React using index.js -- DOM manipulation";

// access the root div and add the element
document.getElementById("root").appendChild(elem);
```
**Steps:** create → add content → find parent (`root`) → append.

## 3.2 Way 2 – Using `react` and `react-dom` (older: `ReactDOM.render`)

```js
import React from "react";
import ReactDom from "react-dom";

ReactDom.render(
  <h1>Welcome to React using react and react-dom</h1>,   // what to show
  document.getElementById("root"),                        // where to show
  () => { console.log("I am a callback function"); }      // optional callback
);
```
- `react` → builds components / elements.
- `react-dom` → puts them on the browser DOM.
- ⚠️ `ReactDOM.render` is **legacy**. Deprecated in React 18 and **removed in React 19**.

> `require` is the CommonJS way (`let React = require("react")`). `import` is the **ES6 module** way – use `import` in React.

## 3.3 Way 3 – `createRoot` (React 18+, modern ✅)

```js
import React from "react";
import ReactDom from "react-dom/client";

let myRootElem = ReactDom.createRoot(document.getElementById("root")); // where to show
myRootElem.render(<h1>Welcome to the React using createRoot</h1>);     // what to show
```

**Concise version:**
```js
ReactDom.createRoot(document.getElementById("root")).render(
  <h1>Welcome to the React using createRoot</h1>
);
```

### Comparison
| | `ReactDOM.render()` | `createRoot().render()` |
|---|---------------------|--------------------------|
| Import | `react-dom` | `react-dom/client` |
| React version | Older (≤17) | 18 and above |
| Status | Deprecated / removed in 19 | ✅ Current |
| Steps | One step | Two steps: create root → render |

## 3.4 Rendering MULTIPLE elements – Ways of Wrapping

`render()` accepts **only ONE parent JSX element**. This gives an error:

```js
// ❌ Error – two sibling elements
root.render(
  <h1>Heading</h1>
  <h2>Sub heading</h2>
);
```

### Way 1 – Wrap in a `<div>`
```js
root.render(
  <div>
    <h1>Heading</h1>
    <h2>Sub heading</h2>
  </div>
);
```
✔ Simple. ✘ Adds an **extra `div`** to the DOM.

### Way 2 – `React.Fragment`
```js
root.render(
  <React.Fragment>
    <h1>Heading</h1>
    <h2>Sub heading</h2>
  </React.Fragment>
);
```
✔ **No extra node** in the DOM. Can take a `key` attribute.

### Way 3 – Short syntax `<> </>` (empty tag)
```js
root.render(
  <>
    <h1>Heading</h1>
    <h2>Sub heading</h2>
  </>
);
```
✔ Shortest. ✘ Cannot take `key` or other attributes.

### Extra – Array of elements
```js
root.render([
  <h1 key="1">Heading</h1>,
  <h2 key="2">Sub heading</h2>
]);
```
Works, but React warns if **`key`** is missing. Not commonly used.

### Comparison
| Way | Extra DOM node? | Accepts `key`? |
|-----|-----------------|----------------|
| `<div>` | Yes | Yes |
| `<React.Fragment>` | No | Yes |
| `<> </>` | No | No |

---
### ⚡ Quick Revision
- Old: `ReactDOM.render` → New: `createRoot(...).render(...)`.
- `createRoot` = **where** to show, `render` = **what** to show.
- Only **one parent element** allowed → wrap with **div / Fragment / `<>`**.
- Fragment doesn't add an extra node to the DOM.
