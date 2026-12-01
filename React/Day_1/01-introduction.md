# 1. Introduction to React

## 1.1 What is React?
- React is an **open-source JavaScript library** for building **user interfaces (UI)**.
- Created by **Facebook (Meta)**, released in **2013**.
- It is a **library, not a framework** – it only handles the **View** (UI) layer.
- Used to build **fast, interactive, reusable** web pages using small pieces called **components**.

> 💡 Library vs Framework: a *library* is a tool you call when you need it (React). A *framework* gives a full structure you must follow (Angular).

## 1.2 Why is React mostly used?
| Reason | Explanation |
|--------|-------------|
| Component-based | UI is split into small reusable parts |
| Fast | Uses **Virtual DOM** – updates only what changed |
| Reusable code | Write a component once, use it many times |
| Easy to learn | Plain JavaScript + JSX |
| Large community | Lots of libraries, tutorials, jobs |
| Backed by Meta | Regular updates and long-term support |
| Cross-platform | **React Native** builds mobile apps with the same ideas |
| SEO friendly | Possible with server-side rendering (e.g., Next.js) |

## 1.3 Web Applications: Single Page vs Multi Page

### Single Page Application (SPA)
- Only **one HTML page** is loaded.
- When you click a link, JavaScript updates **only the needed part** of the page – no full reload.
- Examples: Gmail, Facebook, Instagram, Twitter(X).
- React is mainly used to build SPAs.

### Multi Page Application (MPA)
- **Every click loads a new HTML page** from the server.
- Examples: traditional sites, many e-commerce and news websites.

| Point | SPA | MPA |
|-------|-----|-----|
| Pages | One HTML page | Many HTML pages |
| Page reload | No full reload | Full reload on every navigation |
| Speed (after first load) | Fast | Slower |
| User experience | Smooth, app-like | Page flashes on each load |
| First load | Slower (loads JS bundle) | Faster |
| SEO | Needs extra setup (SSR) | Easier |
| Examples | Gmail, Instagram | Amazon (traditional style), blogs |

## 1.4 Features of React

1. **Component-Based Architecture**
   - UI is built from independent, reusable pieces (Header, Footer, Card...).
   - Easy to maintain, test and reuse.

2. **Virtual DOM**
   - A lightweight **copy of the real DOM** kept in memory.
   - When data changes, React creates a new Virtual DOM, **compares** it with the old one (**diffing**) and updates **only the changed part** in the real DOM (**reconciliation**).
   - Result: faster performance than updating the real DOM directly.

3. **JSX (JavaScript XML)**
   - Lets us write HTML-like code inside JavaScript.
   - Makes UI code easy to read and write.

4. **One-Way Data Binding (Unidirectional data flow)**
   - Data flows from **parent → child** only.
   - Makes the app predictable and easier to debug.

5. **Declarative**
   - We describe **what** the UI should look like; React works out **how** to update it.

6. **Reusability**
   - A component can be used many times with different data (using props).

7. **Fast & Efficient**
   - Thanks to Virtual DOM + efficient diffing algorithm.

8. **Hooks**
   - Functions like `useState`, `useEffect` give state and lifecycle features to function components.

9. **Cross-Platform (React Native)**
   - Same concepts for building Android/iOS apps.

10. **Strong Ecosystem & Community**
    - Tools like React Router, Redux, Next.js, Material UI, etc.

---
### ⚡ Quick Revision
- React = JS **library** for **UI**, by **Facebook**, 2013.
- SPA = one page, no reload. MPA = many pages, reload each time.
- Key features: **Components, Virtual DOM, JSX, One-way binding, Declarative, Hooks**.
