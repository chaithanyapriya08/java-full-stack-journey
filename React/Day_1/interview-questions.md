# 6. Interview Questions – React Basics

### Q1. What is React?
React is an open-source JavaScript **library** developed by Facebook (Meta) for building **user interfaces**, especially single page applications, using reusable components.

### Q2. Is React a library or a framework?
A **library**. It handles only the **View** layer. For routing, state management etc. we use extra libraries (React Router, Redux).

### Q3. Why is React so popular?
Component-based reusable code, Virtual DOM for speed, easy to learn, big community, backed by Meta, and React Native for mobile apps.

### Q4. What is a Single Page Application?
An app that loads **one HTML page** and updates content dynamically using JavaScript without reloading the whole page. Example: Gmail.

### Q5. Difference between SPA and MPA?
SPA loads one page and updates parts of it (fast, smooth, SEO needs extra work). MPA loads a new page from the server on every navigation (slower navigation, easier SEO).

### Q6. What is the Virtual DOM?
A lightweight in-memory copy of the real DOM. React compares the new and old Virtual DOM (**diffing**) and updates only the changed parts in the real DOM (**reconciliation**).

### Q7. What are the main features of React?
Components, Virtual DOM, JSX, one-way data binding, declarative UI, reusability, Hooks, cross-platform support (React Native).

### Q8. What is JSX?
JavaScript XML – a syntax extension that lets us write HTML-like code in JavaScript. It is converted by Babel into `React.createElement()` calls.

### Q9. Can browsers read JSX?
No. JSX is converted to plain JavaScript by a **transpiler (Babel)**.

### Q10. What is a transpiler? Name one.
A tool that converts code from one syntax/version to another at the same level. **Babel** converts JSX and ES6+ into browser-compatible JavaScript.

### Q11. Difference between npm and npx?
**npm** installs and manages packages. **npx** executes a package without installing it permanently and always uses the latest version. Example: `npx create-react-app app`.

### Q12. What is the purpose of `index.js` and `App.js`?
`index.js` is the **entry point** – it renders the app into the `root` div. `App.js` is the **root component** that holds other components.

### Q13. What is `<div id="root">`?
The single container in `public/index.html` where the whole React app is rendered.

### Q14. What is `createRoot`?
A React 18 API from `react-dom/client` that creates a root for rendering: `createRoot(container).render(<App />)`. It replaces the old `ReactDOM.render`.

### Q15. Why can't we return two sibling elements in JSX?
A component/render can return only **one parent element**. Wrap in a `div`, `React.Fragment` or `<> </>`.

### Q16. What is a Fragment? Why use it?
A wrapper that groups elements **without adding an extra node** to the DOM. Short form: `<> </>`.

### Q17. Difference between `<React.Fragment>` and `<>`?
`<React.Fragment>` can take a **`key`** attribute; `<>` cannot.

### Q18. Why `className` instead of `class`?
`class` is a reserved keyword in JavaScript, so JSX uses `className`.

### Q19. What can be written inside `{ }` in JSX?
Any JavaScript **expression** – variables, calculations, function calls, ternary operators. Not statements like `if` or `for`.

### Q20. How do you style a React element?
Three ways: **external CSS** (import file), **internal** (style object), **inline** (`style={{ }}`).

### Q21. Why double curly braces in `style={{ }}`?
Outer braces → JSX expression. Inner braces → JavaScript object.

### Q22. Why are CSS properties camelCase in React?
`style` is a JavaScript object, so properties follow JS naming: `background-color` → `backgroundColor`.

### Q23. What is one-way data binding?
Data flows in a single direction, **parent → child**, which makes the app predictable and easier to debug.

### Q24. What is `node_modules`? Should we push it to GitHub?
It stores all installed dependencies. **No**, it is large and can be recreated using `npm install`, so it is added to `.gitignore`.

### Q25. What does `package.json` contain?
Project name, version, dependencies, devDependencies and scripts (`start`, `build`, `test`).
