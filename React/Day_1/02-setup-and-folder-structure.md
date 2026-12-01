# 2. Setup, Folder Structure & React Flow

## 2.1 Prerequisites
- **Node.js** (comes with **npm**) → check with `node -v` and `npm -v`
- A code editor (**VS Code**)

## 2.2 Installation (creating a React app)

```bash
# Option 1: Create React App (what many courses use; now deprecated)
npx create-react-app my-app

# Option 2: Vite (modern, faster – recommended for new projects)
npm create vite@latest my-app -- --template react

cd my-app
npm install      # (Vite only – CRA installs automatically)
npm start        # CRA   →  npm run dev  for Vite
```
App opens at `http://localhost:3000` (CRA) or `http://localhost:5173` (Vite).

## 2.3 npm vs npx

| | **npm** | **npx** |
|---|---------|---------|
| Full form | Node Package Manager | Node Package Executer/Runner |
| Purpose | **Install and manage** packages | **Run** a package directly |
| Installs package? | Yes, saved in `node_modules` and `package.json` | No permanent install (downloads temporarily, runs, discards) |
| Version | Installed version stays until you update | Always runs the **latest** version |
| Example | `npm install react` | `npx create-react-app my-app` |
| Disk space | Uses space | Saves space |

> 💡 Simple line for interview: **npm installs packages, npx executes packages.**

## 2.4 Folder Structure (Create React App)

```
my-app/
├── node_modules/        → all installed packages (never edit, never upload to GitHub)
├── public/
│   ├── index.html       → the ONLY html page (has <div id="root">)
│   ├── favicon.ico
│   └── manifest.json
├── src/
│   ├── index.js         → ENTRY POINT – connects React to the HTML page
│   ├── index.css        → global styles
│   ├── App.js           → main (root) component
│   ├── App.css
│   └── App.test.js
├── .gitignore           → files Git should ignore (node_modules etc.)
├── package.json         → project info, dependencies, scripts
├── package-lock.json    → exact versions of installed packages
└── README.md
```

### Details of important files
| File / Folder | Purpose |
|---------------|---------|
| `node_modules` | Stores all downloaded dependencies |
| `public/index.html` | Single HTML file; contains `<div id="root"></div>` where React app is placed |
| `src/index.js` | Entry point: finds `root` div and renders the app into it |
| `src/App.js` | Main component – parent of all other components |
| `package.json` | Lists dependencies and scripts (`start`, `build`, `test`) |
| `package-lock.json` | Locks exact package versions so everyone gets the same setup |
| `.gitignore` | Tells Git which files/folders not to upload (`node_modules`) |

> 📝 In **Vite** the entry file is `src/main.jsx` and `index.html` is in the project root.

## 2.5 React Flow (how the app runs)

```
Browser opens  →  public/index.html  (has <div id="root">)
                        │
                        ▼
                 src/index.js  (entry point)
                        │   ReactDOM.createRoot(document.getElementById('root'))
                        ▼
                 .render(<App />)
                        │
                        ▼
                 src/App.js  (root component)
                        │
                        ▼
              Child components (Header, Footer, ...)
                        │
                        ▼
        JSX → converted by Babel → React.createElement → Virtual DOM → Real DOM → shown on screen
```

**In words:**
1. Browser loads `index.html`.
2. `index.html` has an empty `<div id="root">`.
3. `index.js` finds this div and tells React to render the `App` component inside it.
4. `App` renders other components.
5. React converts JSX → JavaScript, builds the Virtual DOM, and updates the real DOM.

---
### ⚡ Quick Revision
- Create app: `npx create-react-app app-name` (or Vite).
- **npm installs, npx runs.**
- `index.html` → `<div id="root">`; `index.js` → entry point; `App.js` → root component.
- Never upload `node_modules` to GitHub.
