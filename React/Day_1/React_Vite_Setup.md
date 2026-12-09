# React Notes: Vite Setup and Project Structure

## 1. Creating a React App with Vite

### Terminal Output (my actual run)

```text
C:\Users\priya\OneDrive\Desktop\React>npm create vite@latest
Need to install the following packages:
create-vite@9.4.0
Ok to proceed? (y) y

> npx
> cva

create-vite v9.4.0

◇  Project name:
│  react-vite-app
◇  Select a framework:
│  React
◇  Select a variant:
│  JavaScript
◇  Which linter to use?
│  ESLint
◇  Add Vite DevTools?
│  No
◇  Install with npm and start now?
│  Yes
◇  Scaffolding project in C:\Users\priya\OneDrive\Desktop\React\react-vite-app...
◇  Installing dependencies with npm...

added 145 packages, and audited 146 packages in 43s

31 packages are looking for funding
  run `npm fund` for details

found 0 vulnerabilities
◇  Starting dev server...

> react-vite-app@0.0.0 dev
> vite

  VITE v8.4.2  ready in 1178 ms

  ➜  Local:   http://localhost:5173/
  ➜  Network: use --host to expose
  ➜  press h + enter to show help
```

### Steps Explained

| Step | Command or choice | What it means |
|---|---|---|
| 1 | `npm create vite@latest` | Runs Vite's project generator (npm temporarily downloads `create-vite`) |
| 2 | `Ok to proceed? y` | Allows npm to download that generator package |
| 3 | Project name: `react-vite-app` | Becomes the folder name and the `name` in `package.json` |
| 4 | Framework: **React** | Sets up a React project |
| 5 | Variant: **JavaScript** | Plain JS (the other option is TypeScript) |
| 6 | Linter: **ESLint** | Checks code for mistakes and bad practices |
| 7 | Vite DevTools: **No** | Skips optional extra debugging tools |
| 8 | Install and start now: **Yes** | Runs `npm install`, then `npm run dev` automatically |

### Output Explained
- **Scaffolding project**: Vite created the `react-vite-app` folder with starter files.
- **added 145 packages**: React, Vite and dependencies installed in `node_modules`.
- **found 0 vulnerabilities**: no known security issues in those packages.
- **`npm run dev` runs `vite`**: starts the development server.
- **Local: http://localhost:5173/**: open this URL in the browser.
- **Network: use --host to expose**: other devices on the same Wi-Fi can't open it unless you run `npm run dev -- --host`.
- **ready in 1178 ms**: Vite starts fast because it doesn't bundle everything up front.

### Daily Commands

```bash
cd react-vite-app   # enter the project folder first
npm run dev         # start the dev server (Ctrl + C to stop)
npm run build       # production build in dist/
npm run preview     # preview the production build
npm install         # reinstall packages after cloning
```

### Tips
- Run `npm run dev` **inside the project folder** (`react-vite-app`), not the parent `React` folder.
- Saving a file updates the browser automatically (hot reload).
- Don't upload `node_modules` to GitHub. Vite's `.gitignore` already excludes it.
- Vite is the current standard for starting React projects, replacing `create-react-app`.

### Interview Answer
Vite is a fast build tool and dev server for modern frontend projects. It starts quickly, supports hot module replacement, and `npm run build` creates an optimized production bundle.

---

## 2. React Project Structure (Vite)

```text
react-vite-app/
├── node_modules/     installed packages (never upload to GitHub)
├── public/           static files
├── src/
│   ├── main.jsx      entry point, mounts React into the page
│   ├── App.jsx       main component, start editing here
│   ├── App.css
│   └── index.css
├── index.html        single HTML page with <div id="root">
├── package.json      name, scripts, dependencies
├── vite.config.js    Vite settings
└── eslint.config.js  ESLint rules
```

### Key Points
- React renders the whole app inside `<div id="root">` in `index.html`.
- `main.jsx` connects `App.jsx` to that div.
- Saving a file updates the browser automatically (hot reload).
- `.gitignore` already excludes `node_modules`.

### Interview Answer
A React app is a single-page application: one HTML file, with components rendered into the root div by `main.jsx`.
