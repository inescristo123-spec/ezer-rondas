import { copyFileSync, mkdirSync } from "node:fs";

const assets = [
  "index.html",
  "manifest.webmanifest",
  "sw.js",
  "icon-192.png",
  "icon-512.png",
];

mkdirSync("www", { recursive: true });

for (const asset of assets) {
  copyFileSync(asset, `www/${asset}`);
}
