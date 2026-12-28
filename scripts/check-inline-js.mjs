import { readFileSync } from 'node:fs';
const html = readFileSync('index.html', 'utf8');
const match = html.match(/<script>\\s*([\\s\\S]*?)<\\/script>/i);
if (!match) throw new Error('No se encontró el script principal de index.html');
new Function(match[1]);
console.log('Sintaxis JavaScript de index.html: OK');
