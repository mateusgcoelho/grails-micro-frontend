import tailwindcss from "@tailwindcss/vite";
import react from "@vitejs/plugin-react";
import { defineConfig } from "vite";

// https://vite.dev/config/
export default defineConfig({
  plugins: [react(), tailwindcss()],
  base: "/", // base da URL do app, será usada no Grails como remoto
  build: {
    outDir: "dist",
    rollupOptions: {
      output: {
        entryFileNames: `static/js/bundle.js`,
        chunkFileNames: `static/js/[name].js`,
        assetFileNames: `static/[ext]/[name].[ext]`,
      },
    },
  },
  server: {
    port: 5000,
    cors: true,
  },
});
