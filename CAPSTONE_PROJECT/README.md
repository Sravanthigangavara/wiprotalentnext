# ShopEasy
Needs Java 21, Maven, MySQL (running), Node 18+.

Set the MySQL password: `set DB_PASSWORD=yourpassword` (default `root`), then run `run.bat` and open http://localhost:5173

Ports: auth 8081, product 8082, cart 8083, order 8084, payment 8085, inventory 8086, delivery 8087.

Case study: register, add three products to the cart, pay, open Orders and click Next stage until DELIVERED.

Demo limits: payment is simulated; no tokens or roles, so APIs and the Admin tab are open.
