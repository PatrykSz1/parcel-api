Napisz program do zarządzania paczkami

Customer(String firstName, String lastName, String email)
Parcel(UUID trackingNumber, BigDecimal weight)
Item(String name)

paczka może być udostępniana innym klientom, żeby mogli "śledzić stan" (dostać info)


- rejestracja klienta
- rejestracja paczki razem z produktami
- cykliczna wysyłka informacji o oczekujących na odebranie paczkach (dla uproszczenia bierzemy pod uwagę wszystko co jest w bazie