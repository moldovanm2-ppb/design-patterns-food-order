# Design Patterns Project - Food Ordering

## Scenariu
Aplicatie simpla de comanda mancare (pizza, burger). Pretul final depinde de tipul de reducere.

## Design patterns folosite

1. **Factory Method**
    - Clasa `RestaurantMenuItemFactory` decide ce tip de `MenuItem` (Pizza, Burger) se creeaza.
    - Rezolva problema: logica de creare a obiectelor este centralizata, nu folosim `new` peste tot.

2. **Strategy**
    - Interfata `PricingStrategy` si implementarile:
        - `NoDiscountStrategy`
        - `StudentDiscountStrategy`
        - `CouponDiscountStrategy`
    - Rezolva problema: putem schimba usor modul de calcul al reducerii fara sa modificam `OrderService`.

