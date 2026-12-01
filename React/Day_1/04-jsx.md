# 4. JSX, Transpiler, Rules & Expressions

## 4.1 What is JSX?
- **JSX = JavaScript XML**.
- A syntax extension that lets us write **HTML-like code inside JavaScript**.
- Not valid JavaScript by itself – browsers cannot understand it.
- It is **optional** (can use `React.createElement`) but almost everyone uses it.

```jsx
// JSX
const element = <h1>Hello React</h1>;

// What it becomes after conversion
const element = React.createElement("h1", null, "Hello React");
```

## 4.2 Transpiler
- A **transpiler** converts code of one form into another form at the same level.
- **Babel** is the transpiler used in React: it converts **JSX → plain JavaScript** (and modern ES6+ → older JS) so browsers can run it.

```
JSX code  ──►  Babel (transpiler)  ──►  React.createElement(...)  ──►  Browser runs it
```

| Term | Meaning |
|------|---------|
| Compiler | Converts high-level code to **low-level** (e.g., Java → bytecode) |
| Transpiler | Converts code to **another language/version at similar level** (JSX → JS) |
| Bundler | Combines many files into one (e.g., **Webpack**, Vite) |

## 4.3 Rules of JSX

1. **Return only ONE parent element** – wrap in `div`, `<React.Fragment>` or `<>`.
2. **Close every tag** – self-closing tags need `/`:
   `<img src="a.png" />`, `<br />`, `<input />`
3. **Use `className` instead of `class`** (`class` is a reserved word in JS).
4. **Use `htmlFor` instead of `for`** in `<label>`.
5. **Attributes are written in camelCase**:
   `onClick`, `tabIndex`, `contentEditable`, `maxLength`
6. **JavaScript goes inside `{ }`** (curly braces).
7. **`style` takes an object**, not a string: `style={{ color: "red" }}`
8. **Comments** inside JSX: `{/* this is a comment */}`
9. **Component names start with a Capital letter**: `<Header />` ✔, `<header />` is treated as an HTML tag.
10. **Wrap multi-line JSX in `( )`** after `return`, otherwise JS inserts a semicolon and returns `undefined`.
11. **Only expressions allowed in `{ }`**, not statements (`if`, `for`) → use ternary `? :` instead.

```jsx
// ❌ Wrong
<div class="box"><img src="a.png"></div>

// ✅ Correct
<div className="box"><img src="a.png" /></div>
```

## 4.4 JSX Expressions
- Anything inside `{ }` is evaluated as a **JavaScript expression**.

```jsx
let myName = "React";

root.render(
  <>
    <h1>Welcome to {myName}</h1>
  </>
);
```

### What can go inside `{ }`?
| ✅ Allowed | ❌ Not allowed |
|-----------|----------------|
| Variables `{name}` | `if` / `else` statements |
| Calculations `{a + b}` | `for` / `while` loops |
| Function calls `{getName()}` | Variable declarations (`let x = 5`) |
| Ternary `{age > 18 ? "Adult" : "Minor"}` | Plain objects (cannot be rendered directly) |
| Template strings `{`Hi ${name}`}` | |
| Array `.map()` | |

### Practice task – expenses
```jsx
let fName = "Hero";
let lName = "Heroine";
let coffee = 100;
let kfc = 300;
let other = 600;

root.render(
  <>
    <h1>{lName}: Hi, Hero!</h1>
    <h1>{fName}: Hello, {lName}!</h1>
    <h3>{lName}: How much did you spend yesterday?</h3>
    <h3>{fName}: I spent {coffee} Rs on coffee, {kfc} Rs on KFC, {other} Rs on other expenses.</h3>
    <h3>{lName}: Okay! Your total expenses are {coffee + kfc + other}</h3>
    <h3>{fName}: Yes, that's correct. I'll try to spend less next time.</h3>
  </>
);
```
Here `{coffee + kfc + other}` is a **JSX expression** → output **1000**.

### `contentEditable` attribute
Makes the element editable in the browser (note the camelCase).
```jsx
<h1 contentEditable="true">Welcome to React {myName}</h1>
```

---
### ⚡ Quick Revision
- JSX = HTML-like syntax in JS; **Babel** converts it to `React.createElement`.
- Rules: **one parent, close tags, `className`, camelCase, `{}` for JS, style as object**.
- `{ }` accepts **expressions only** (no if/for) → use **ternary**.
