# 5. Adding Styling in React

There are **three ways** to style React elements.

## 5.1 External CSS
Write CSS in a separate `.css` file and **import** it.

**index.css**
```css
#heading {
  color: red;
  text-align: center;
}
.imgDiv {
  display: flex;
  justify-content: center;
}
```

**index.js**
```jsx
import React from "react";
import ReactDom from "react-dom/client";
import "./index.css";                        // import the CSS file

ReactDom.createRoot(document.getElementById("root")).render(
  <>
    <h1 id="heading">Welcome to React Styling</h1>
    <div className="imgDiv">
      <img src="https://picsum.photos/200/300" alt="Random thing" />
    </div>
    <p>Adding CSS using an external CSS file</p>
  </>
);
```
- Use **`className`** (not `class`) to apply CSS classes.
- ✔ Best for large projects, reusable, clean separation.
- ✘ Styles are **global** (can affect other components).

## 5.2 Internal CSS (style object)
Create a **JavaScript object** and pass it to the `style` attribute.

```jsx
let headingObj = {
  color: "red",
  backgroundColor: "yellow",
  textAlign: "center",
  fontFamily: "lucida handwriting",
};

let imgStyle = {
  display: "flex",
  flexDirection: "row",
  justifyContent: "center",
  alignItems: "center",
};

let para = {
  color: "blue",
  textAlign: "center",
};

root.render(
  <>
    <h1 style={headingObj}>Welcome to React Styling</h1>
    <div className="imgDiv" style={imgStyle}>
      <img src="https://picsum.photos/200/300" alt="Random thing" />
    </div>
    <p style={para}>Styling using style objects</p>
  </>
);
```
- ✔ Reusable object, can be changed dynamically using variables.

## 5.3 Inline CSS
Write the object **directly** inside `style`. Notice the **double curly braces `{{ }}`**.

```jsx
<h1 style={{
  color: "red",
  backgroundColor: "yellow",
  textAlign: "center",
  fontFamily: "lucida handwriting",
}}>
  Welcome to React Styling
</h1>

<p style={{ color: "blue", textAlign: "center" }}>
  Inline CSS example
</p>
```

> 💡 **Why `{{ }}`?** Outer `{ }` = JSX expression, inner `{ }` = JavaScript object.

## 5.4 Rules for styling in React
- `style` takes an **object**, never a string.
- CSS properties are written in **camelCase**: `background-color` → `backgroundColor`, `font-size` → `fontSize`.
- Values are **strings** (`"red"`, `"20px"`); a plain number means px (`fontSize: 20`).
- Separate properties with **commas**, not semicolons.
- Use `className` for CSS classes.
- ⚠️ Don't add extra spaces inside values (`" blue"`, `" row"`) – write `"blue"`, `"row"`.

## 5.5 Comparison

| | External | Internal (object) | Inline |
|---|----------|-------------------|--------|
| Where written | Separate `.css` file | JS object in same file | Directly in `style={{ }}` |
| Syntax | Normal CSS | camelCase object | camelCase object |
| Reusable | ✅ Yes | ✅ Yes (same file) | ❌ No |
| Pseudo-classes (`:hover`) & media queries | ✅ Yes | ❌ No | ❌ No |
| Best for | Large projects | Dynamic / small styles | Quick one-off styles |

---
### ⚡ Quick Revision
- 3 ways: **External** (import `.css`), **Internal** (style object), **Inline** (`style={{ }}`).
- `style` = **object**, properties in **camelCase**.
- `class` → **`className`**.
- External CSS supports `:hover` and media queries; inline does not.
