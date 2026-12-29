@echo off
call mvn clean package -DskipTests || exit /b
start "auth" java -jar auth-service\target\auth-service-1.jar
start "product" java -jar product-service\target\product-service-1.jar
start "cart" java -jar cart-service\target\cart-service-1.jar
start "order" java -jar order-service\target\order-service-1.jar
start "payment" java -jar payment-service\target\payment-service-1.jar
start "inventory" java -jar inventory-service\target\inventory-service-1.jar
start "delivery" java -jar delivery-service\target\delivery-service-1.jar
cd frontend
call npm install
call npm run dev
