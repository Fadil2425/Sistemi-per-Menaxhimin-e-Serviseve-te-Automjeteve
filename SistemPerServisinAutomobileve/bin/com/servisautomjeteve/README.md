| Anetari | Moduli | Paketat dhe klasat pergjegjese |

| Anetari 1 – Oreges Haxhijaha | Rezervimet dhe Pranimi i Automjetit | 
`presentation.reservations`: `ReservationController`; 
`business.reservations`: `ReservationService`, `Klienti`, `Automjeti`, `Termini`, `StatusTermini`; 
`data.reservations`: `KlientiRepository`, `AutomjetiRepository`, `TerminiRepository` |

| Anetari 2 – Fadil Gashi | Diagnostikimi dhe Riparimi | 
`presentation.repairs`: `RepairController`; 
`business.repairs`: `RepairService`, `Mekaniku`, `Diagnostikimi`, `Riparimi`, `StatusRiparimi`; 
`data.repairs`: `MekanikuRepository`, `DiagnostikimiRepository`, `RiparimiRepository` |

| Anetari 3 – Anid Potoku | Menaxhimi i Pjeseve Rezerve |
`presentation.parts`: `PartController`; 
`business.parts`: `PartService`, `PjesaRezerve`, `PjesaERiparimit`; 
`data.parts`: `PjesaRepository`, `PjesaERiparimitRepository` |

| Anetari 4 – Luan Krasniqi | Faturimi dhe Pagesat | 
`presentation.billing`: `BillingController`; 
`business.billing`: `BillingService`, `Fatura`, `Pagesa`, `PaymentStrategy`, `CashPaymentStrategy`, `BankTransferPaymentStrategy`; `data.billing`: `FaturaRepository`, `PagesaRepository` |