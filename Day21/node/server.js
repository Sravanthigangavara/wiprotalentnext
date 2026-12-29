const http = require('http')
const fs = require('fs')
const path = require('path')

const f = path.join(__dirname, 'students.json')

http.createServer((q, r) => {
  if (q.url !== '/students') {
    r.writeHead(404)
    return r.end('Not found')
  }
  r.writeHead(200, { 'Content-Type': 'application/json' })
  fs.createReadStream(f).pipe(r)
}).listen(3000, () => console.log(Buffer.from('Running on port 3000').toString()))
