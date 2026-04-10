# Console E-Commerce Application

## Участники
Группа: ПИ24-1в  
1. Подойницын Никита Андреевич - порядковый номер в группе: 12
2. Мирзоева Диана Раджабалиевна - порядковый номер в группе: 9
3. Олейникова Елена Николаевна - порядковый номер в группе: 11

## Что реализовано

- каталог товаров;
- покупатель;
- корзина;
- расчёт суммы с НДС;
- оформление заказа из корзины;
- смена статусов заказа;
- паттерн **Стратегия** для провайдеров оплаты;
- три сценария оплаты:
  - Ozon + банковская карта
  - Wildberries + электронный кошелёк
  - Ozon + наложенный платёж

## Структура

```text
src/com/moderntech/ecommerce/
├── main/
│   └── ECommerceApp.java
├── models/
│   ├── Product.java
│   ├── Customer.java
│   ├── ShoppingCart.java
│   ├── Order.java
│   ├── CartItem.java
│   └── OrderItem.java
├── payment/
│   ├── Payment.java
│   ├── PaymentMethod.java
│   ├── CreditCardPayment.java
│   ├── DigitalWalletPayment.java
│   ├── CashOnDelivery.java
│   ├── OzonPayment.java
│   ├── WildberriesPayment.java
│   └── PaymentStatus.java
└── enums/
    ├── OrderStatus.java
    └── ProductCategory.java
```

## Использованные технологии
- Java 17
- IntelliJ IDEA
- OOP
- Records
- Sealed interfaces
- Enums
- Collections
- Strategy pattern

## Запуск через терминал

Из корня проекта:

```bash
javac -d out $(find src -name "*.java")
java -cp out com.moderntech.ecommerce.main.ECommerceApp
```

## ERD

![ERD](images/ERD.png)

## Консольный вывод

![Console Screenshot](images/output_1.png)
![Console Screenshot](images/output_2.png)
![Console Screenshot](images/output_3.png)
