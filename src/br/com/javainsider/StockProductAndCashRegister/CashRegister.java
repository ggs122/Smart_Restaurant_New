package br.com.javainsider.StockProductAndCashRegister;

import br.com.javainsider.Consumers.Consumers;
import br.com.javainsider.Consumers.Hall;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Currency;
import java.util.List;
import java.util.Set;

public class CashRegister {

    static List<StockProduct> totalConsumeds = new ArrayList<>();
    static List<Consumers> consumerList = Consumers.getConsumerList();
    static List<StockProduct> productsConsumedInTheRoomsList = StockProduct.getProductsConsumedInTheRoomsList();
    static List<StockProduct> productConsumedInTheTablesFiles = StockProduct.getProductConsumedInTheTablesFiles();
    static Set<Hall> tableList = Hall.getTableList();

    public enum paymentForms {
        PIX(1),
        CASH(2),
        CREDIT_CARD(3),
        DEBIT_CARD(4),
        FORMA_DE_PAGAMENTO_INVÁLIDO(5);

        protected int paymentFormsSelections;

        paymentForms(int paymentFormsSelections) {
            this.paymentFormsSelections = paymentFormsSelections;
        }

        public int getPaymentFormsSelections() {
            return paymentFormsSelections;
        }
    }

    private static double showTotalConsumedOverTable(int numberTable) {
        return StockProduct.printProductsConsumeds(numberTable);
    }

    private static double showTotalConsumedOverNumbersIdAndTable(int id, int numberTable) {
        return StockProduct.productConsumedForConsumerSpecific(id, numberTable);
    }

    private static double showTotalConsumedOverId (int id) {
        return StockProduct.productsConsumedWithId(id);
    }

    private static double showTotalConsumedOverName(String consumerName) {
        return StockProduct.productsConsumedFindForName(consumerName);
    }

    private static paymentForms formsPayments(int formPaymentOptions) {
        paymentForms localPaymentForms = CashRegister.paymentForms.PIX;
       var pix = paymentForms.PIX.getPaymentFormsSelections();
       var cash = paymentForms.CASH.getPaymentFormsSelections();
       var creditCard = paymentForms.CREDIT_CARD.getPaymentFormsSelections();
       var debitCard = paymentForms.DEBIT_CARD.getPaymentFormsSelections();

            switch (formPaymentOptions) {
           case 1:
               if (formPaymentOptions == pix) {
                   IO.println("Forma de pagamento:");
                   IO.println(paymentForms.PIX);
                   localPaymentForms = paymentForms.PIX;
               }
               break;

           case 2:
               if (formPaymentOptions == cash) {
                   IO.println("Forma de pagamento:");
                   IO.println(paymentForms.CASH);
                   localPaymentForms = paymentForms.CASH;
               }
               break;

           case 3:
               if (formPaymentOptions == creditCard) {
                   IO.println("Forma de pagamento:");
                   IO.println(paymentForms.CREDIT_CARD);
                   localPaymentForms = paymentForms.CREDIT_CARD;
               }
               break;

           case 4:
               if (formPaymentOptions == debitCard) {
                   IO.println("Forma de pagamento:");
                   IO.println(paymentForms.DEBIT_CARD);
                   localPaymentForms = paymentForms.DEBIT_CARD;
               }
               break;

                default:
                    if (formPaymentOptions >= 5) {
                        IO.println(paymentForms.FORMA_DE_PAGAMENTO_INVÁLIDO);
                        localPaymentForms = paymentForms.FORMA_DE_PAGAMENTO_INVÁLIDO;
                    }
       }
       return localPaymentForms;
    }

    public static void payment(int options, int formPayment, int numberTable, int paymentTimes, int idC, String consumerName, double amountValue) {
        NumberFormat numberFormat1 = NumberFormat.getCurrencyInstance();
        numberFormat1.setCurrency(Currency.getInstance("BRL"));
        switch (options) {
            case 1 -> CashRegister.paymentNumberTable(formPayment, numberTable, paymentTimes, amountValue);

            case 2 -> CashRegister.paymentiDC(formPayment, paymentTimes, idC, amountValue);

            case 3 -> CashRegister.paymentName(formPayment, paymentTimes, consumerName, amountValue);

        }
    }

    private static void paymentNumberTable (int formPayment, int numberTable, int paymentTimes, double amountValue) {
        double localTotal = CashRegister.showTotalConsumedOverTable(numberTable);
        NumberFormat numberFormat1 = NumberFormat.getCurrencyInstance();
        numberFormat1.setCurrency(Currency.getInstance("BRL"));

        switch (formPayment) {
            case 1:
                IO.println("------------------------------");
                var localFormPayment = formsPayments(formPayment);
                if (localFormPayment.equals(paymentForms.PIX) && localTotal == amountValue) {
                    IO.println(String.format("%s -> recebido(s)", numberFormat1.format(localTotal)));

                    for (var p : productsConsumedInTheRoomsList) {
                        if (p.getConsumerNumberTable() == numberTable) {
                            productConsumedInTheTablesFiles.add(p);
                        }
                    }

                    CashRegister.removeConsumerListAndProductsConsumedListOverNumberTable(numberTable);
                    IO.println("------------------------------");
                } else {
                    if (localTotal != amountValue) {
                        IO.println(String.format("Total de %s | Não corresponde ao valor recebido de: %s",numberFormat1.format(localTotal),numberFormat1.format(amountValue)));
                    }
                }

                break;

            case 2:
                IO.println("------------------------------");
                double localTotal2 = CashRegister.showTotalConsumedOverTable(numberTable);
                var localFormPayment2 = formsPayments(formPayment);
                if (localFormPayment2.equals(paymentForms.CASH) && localTotal2 <= amountValue) {
                    double total = amountValue - localTotal2;
                    IO.println(String.format("Recebido(s): %s | %s -> Pago | Troco: %s", numberFormat1.format(amountValue), numberFormat1.format(localTotal), numberFormat1.format(total)));

                    for (var p : productsConsumedInTheRoomsList) {
                        if (p.getConsumerNumberTable() == numberTable) {
                            productConsumedInTheTablesFiles.add(p);
                        }
                    }

                    CashRegister.removeConsumerListAndProductsConsumedListOverNumberTable(numberTable);
                    IO.println("------------------------------");
                } else {
                    if (localTotal2 != amountValue) {
                        IO.println(String.format("Total de %s | Não corresponde ao valor pago de: %s",numberFormat1.format(localTotal2),numberFormat1.format(amountValue)));
                    }
                }

                break;

            case 3:
                IO.println("------------------------------");
                double localTotal3 = CashRegister.showTotalConsumedOverTable(numberTable);
                var localFormPayment3 = formsPayments(formPayment);
                if (localFormPayment3.equals(paymentForms.CREDIT_CARD) && localTotal3 == amountValue && paymentTimes > 0) {
                    double newLocalTotal3 = amountValue / paymentTimes;
                    IO.println(String.format("Total a ser parcelado: %s | %d X de:  %s", numberFormat1.format(localTotal3), paymentTimes, numberFormat1.format(newLocalTotal3)));
                    IO.println();
                    IO.println("Sucess!");

                    for (var p : productsConsumedInTheRoomsList) {
                        if (p.getConsumerNumberTable() == numberTable) {
                            productConsumedInTheTablesFiles.add(p);
                        }
                    }

                    CashRegister.removeConsumerListAndProductsConsumedListOverNumberTable(numberTable);
                    IO.println("------------------------------");
                } else {
                    if (localTotal3 != amountValue) {
                        IO.println(String.format("Total de %s | Não corresponde ao valor pago de: %s",numberFormat1.format(localTotal3),numberFormat1.format(amountValue)));
                    } else {
                        if (paymentTimes <= 0) {
                            IO.println(String.format("Número de parcelas deverá ser maior ou igual a: %d", 1));
                        }
                    }
                }

                break;

            case 4:
                IO.println("------------------------------");
                double localTotal4 = CashRegister.showTotalConsumedOverTable(numberTable);
                var localFormPayment4 = formsPayments(formPayment);
                if (localFormPayment4.equals(paymentForms.DEBIT_CARD) && localTotal4 == amountValue) {
                    IO.println(String.format("Debitado o valor de %s, da conta.", numberFormat1.format(amountValue)));
                    IO.println();
                    IO.println("Sucess!");

                    for (var p : productsConsumedInTheRoomsList) {
                        if (p.getConsumerNumberTable() == numberTable) {
                            productConsumedInTheTablesFiles.add(p);
                        }
                    }

                    CashRegister.removeConsumerListAndProductsConsumedListOverNumberTable(numberTable);
                    IO.println("------------------------------");
                } else {
                    if (localTotal4 != amountValue) {
                        IO.println(String.format("Total de %s | Não corresponde ao valor debitado de: %s\nImpossível debitar o valor!",numberFormat1.format(localTotal4),numberFormat1.format(amountValue)));
                    }
                }

                break;

            default:
                IO.println("----------------------------");
                IO.println("Forma de pagamento inválida!");
                IO.println("----------------------------");
        }

    }


    private static void paymentiDC (int formPayment,  int paymentTimes, int id, double amountValue) {
        double localTotal = CashRegister.showTotalConsumedOverId(id);
        var localFormPayment = formsPayments(formPayment);
        NumberFormat numberFormat1 = NumberFormat.getCurrencyInstance();
        numberFormat1.setCurrency(Currency.getInstance("BRL"));

        switch (formPayment) {
            case 1:
                IO.println("------------------------------");
                if (localFormPayment.equals(paymentForms.PIX) && localTotal == amountValue) {
                    IO.println(String.format("%s -> recebido(s)", numberFormat1.format(localTotal)));

                    CashRegister.productsConsumedsAddAnotherFile(id);

                    CashRegister.removeConsumerListAndProductsConsumedListOverNumberidC(id);
                    IO.println("------------------------------");
                } else {
                    if (localTotal != amountValue) {
                        IO.println(String.format("Total de %s | Não corresponde ao valor recebido de: %s",numberFormat1.format(localTotal),numberFormat1.format(amountValue)));
                    }
                }

                break;

            case 2:
                IO.println("------------------------------");
                if (localFormPayment.equals(paymentForms.CASH) && localTotal <= amountValue) {
                    double total = amountValue - localTotal;
                    IO.println(String.format("Recebido(s): %s | %s -> Pago | Troco: %s", numberFormat1.format(amountValue), numberFormat1.format(localTotal), numberFormat1.format(total)));

                    CashRegister.productsConsumedsAddAnotherFile(id);

                    CashRegister.removeConsumerListAndProductsConsumedListOverNumberidC(id);
                    IO.println("------------------------------");
                } else {
                    if (localTotal != amountValue) {
                        IO.println(String.format("Total de %s | Não corresponde ao valor pago de: %s",numberFormat1.format(localTotal),numberFormat1.format(amountValue)));
                    }
                }

                break;

            case 3:
                IO.println("------------------------------");

                if (localFormPayment.equals(paymentForms.CREDIT_CARD) && localTotal == amountValue && paymentTimes > 0) {
                    double newLocalTotal3 = amountValue / paymentTimes;
                    IO.println(String.format("Total a ser parcelado: %s | %d X de:  %s", numberFormat1.format(localTotal), paymentTimes, numberFormat1.format(newLocalTotal3)));
                    IO.println();
                    IO.println("Sucess!");

                    CashRegister.productsConsumedsAddAnotherFile(id);

                    CashRegister.removeConsumerListAndProductsConsumedListOverNumberidC(id);
                    IO.println("------------------------------");
                } else {
                    if (localTotal != amountValue) {
                        IO.println(String.format("Total de %s | Não corresponde ao valor pago de: %s",numberFormat1.format(localTotal),numberFormat1.format(amountValue)));
                    } else {
                        if (paymentTimes <= 0) {
                            IO.println(String.format("Número de parcelas deverá ser maior ou igual a: %d", 1));
                        }
                    }
                }

                break;

            case 4:
                IO.println("------------------------------");
                if (localFormPayment.equals(paymentForms.DEBIT_CARD) && localTotal == amountValue) {
                    IO.println(String.format("Debitado o valor de %s, da conta.", numberFormat1.format(amountValue)));
                    IO.println();
                    IO.println("Sucess!");

                    CashRegister.productsConsumedsAddAnotherFile(id);

                    CashRegister.removeConsumerListAndProductsConsumedListOverNumberidC(id);
                    IO.println("------------------------------");
                } else {
                    if (localTotal != amountValue) {
                        IO.println(String.format("Total de %s | Não corresponde ao valor debitado de: %s\nImpossível debitar o valor!",numberFormat1.format(localTotal),numberFormat1.format(amountValue)));
                    }
                }

                break;

            default:
                IO.println("----------------------------");
                IO.println("Forma de pagamento inválida!");
                IO.println("----------------------------");
        }

    }

    public static void paymentName(int formPayment, int paymentTimes, String consumerName, double amountValue) {

        double localTotal = CashRegister.showTotalConsumedOverName(consumerName);
        var localFormPayment = formsPayments(formPayment);
        NumberFormat numberFormat1 = NumberFormat.getCurrencyInstance();
        numberFormat1.setCurrency(Currency.getInstance("BRL"));

        switch (formPayment) {
            case 1:
                IO.println("------------------------------");
                if (localFormPayment.equals(paymentForms.PIX) && localTotal == amountValue) {
                    IO.println(String.format("%s -> recebido(s)", numberFormat1.format(localTotal)));

                    int id = consumerList
                            .stream()
                                    .filter(c -> c.getConsumerName() == consumerName)
                                            .mapToInt(c -> c.getConsumerId())
                                                    .sum();

                    CashRegister.productsConsumedsAddAnotherFile(id);

                    CashRegister.removeConsumerListAndProductsConsumedListOverNumberidC(id);
                    IO.println("------------------------------");
                } else {
                    if (localTotal != amountValue) {
                        IO.println(String.format("Total de %s | Não corresponde ao valor recebido de: %s",numberFormat1.format(localTotal),numberFormat1.format(amountValue)));
                    }
                }

                break;

            case 2:
                IO.println("------------------------------");
                if (localFormPayment.equals(paymentForms.CASH) && localTotal <= amountValue) {
                    double total = amountValue - localTotal;
                    IO.println(String.format("Recebido(s): %s | %s -> Pago | Troco: %s", numberFormat1.format(amountValue), numberFormat1.format(localTotal), numberFormat1.format(total)));

                    int id = consumerList
                            .stream()
                            .filter(c -> c.getConsumerName() == consumerName)
                            .mapToInt(c -> c.getConsumerId())
                            .sum();

                    CashRegister.productsConsumedsAddAnotherFile(id);

                    CashRegister.removeConsumerListAndProductsConsumedListOverNumberidC(id);
                    IO.println("------------------------------");
                } else {
                    if (localTotal != amountValue) {
                        IO.println(String.format("Total de %s | Não corresponde ao valor pago de: %s",numberFormat1.format(localTotal),numberFormat1.format(amountValue)));
                    }
                }

                break;

            case 3:
                IO.println("------------------------------");

                if (localFormPayment.equals(paymentForms.CREDIT_CARD) && localTotal == amountValue && paymentTimes > 0) {
                    double newLocalTotal3 = amountValue / paymentTimes;
                    IO.println(String.format("Total a ser parcelado: %s | %d X de:  %s", numberFormat1.format(localTotal), paymentTimes, numberFormat1.format(newLocalTotal3)));
                    IO.println();
                    IO.println("Sucess!");

                    int id = consumerList
                            .stream()
                            .filter(c -> c.getConsumerName() == consumerName)
                            .mapToInt(c -> c.getConsumerId())
                            .sum();

                    CashRegister.productsConsumedsAddAnotherFile(id);

                    CashRegister.removeConsumerListAndProductsConsumedListOverNumberidC(id);
                    IO.println("------------------------------");
                } else {
                    if (localTotal != amountValue) {
                        IO.println(String.format("Total de %s | Não corresponde ao valor pago de: %s",numberFormat1.format(localTotal),numberFormat1.format(amountValue)));
                    } else {
                        if (paymentTimes <= 0) {
                            IO.println(String.format("Número de parcelas deverá ser maior ou igual a: %d", 1));
                        }
                    }
                }

                break;

            case 4:
                IO.println("------------------------------");
                if (localFormPayment.equals(paymentForms.DEBIT_CARD) && localTotal == amountValue) {
                    IO.println(String.format("Debitado o valor de %s, da conta.", numberFormat1.format(amountValue)));
                    IO.println();
                    IO.println("Sucess!");

                    int id = consumerList
                            .stream()
                            .filter(c -> c.getConsumerName() == consumerName)
                            .mapToInt(c -> c.getConsumerId())
                            .sum();

                    CashRegister.productsConsumedsAddAnotherFile(id);

                    CashRegister.removeConsumerListAndProductsConsumedListOverNumberidC(id);
                    IO.println("------------------------------");
                } else {
                    if (localTotal != amountValue) {
                        IO.println(String.format("Total de %s | Não corresponde ao valor debitado de: %s\nImpossível debitar o valor!",numberFormat1.format(localTotal),numberFormat1.format(amountValue)));
                    }
                }

                break;

            default:
                IO.println("----------------------------");
                IO.println("Forma de pagamento inválida!");
                IO.println("----------------------------");
        }


    }

    private static String removeConsumerListAndProductsConsumedListOverNumberTable(int numberTable) {

        Consumers.getConsumerList()
                .removeIf(c -> c.getConsumerNumberTable() == numberTable);
        Hall.changeDetailsInTheTable(numberTable);


        productsConsumedInTheRoomsList
                .removeIf(p -> p.getConsumerNumberTable() == numberTable);
        Hall.changeAmountInTheTableForZero(numberTable);

        return String.format("Clientes e consumos da mesa: %d, removidos com sucesso!", numberTable);
    }

    private static String removeConsumerListAndProductsConsumedListOverNumberidC(int idC) {

       int numberTable = consumerList
                .stream()
                        .filter(c -> c.getConsumerId() == idC)
                                .mapToInt(c -> c.getConsumerNumberTable())
                                        .sum();

        int numberIdc = consumerList
                .stream()
                .filter(c -> c.getConsumerId() == idC)
                .mapToInt(c -> c.getConsumerId())
                .sum();

        Hall.changeAmountInTheTableForMinusOne(numberIdc);


        consumerList
                .removeIf(c -> c.getConsumerId() == idC);


        productsConsumedInTheRoomsList
                .removeIf(p -> p.getConsumerId() == idC);



        return String.format("Cliente com o ID %d e consumo da mesa: %d, removidos com sucesso!", idC, numberTable);
    }

    private static void productsConsumedsAddAnotherFile(int idC) {
        int numberTable = consumerList
                .stream()
                .filter(c -> c.getConsumerId() == idC)
                .mapToInt(c -> c.getConsumerNumberTable())
                .sum();

        for (var p : productsConsumedInTheRoomsList) {
            if (p.getConsumerNumberTable() == numberTable) {
                productConsumedInTheTablesFiles.add(p);
            }
        }
    }

    public static class PaymentTask implements Runnable {
        private int opt, form, table, times, id;
        private String name;
        private double val;

        public PaymentTask(int opt, int form, int table, int times, int id, String name, double val) {
            this.opt = opt;
            this.form = form;
            this.times = times;
            this.table = table;
            this.id = id;
            this.name = name;
            this.val = val;
        }

        @Override
        public void run() {
            payment(opt, form, table,times, id, name, val);
        }
    }

    public static void productsConsumedsInTheTableFilesPrint() {
        IO.println("-------------------------------------------------------------------");
        NumberFormat numberFormat1 = NumberFormat.getCurrencyInstance();
        numberFormat1.setCurrency(Currency.getInstance("BRL"));
        IO.println("REGISTRO DE TODAS AS MESAS CONSUMIDAS -> Pós vendas:");
   var productConsumedInTheTablesFilesInt = productConsumedInTheTablesFiles
             .stream()
             .map(p -> p.getConsumerNumberTable())
             .distinct()
             .toList();
   IO.println();
   IO.println("CONSUMO:");

   productConsumedInTheTablesFilesInt
           .forEach(
                   po -> {
                       productConsumedInTheTablesFiles
                               .stream()

                               .filter(p -> p.getConsumerNumberTable() == po)
                               .forEach(p -> IO.println(String.format("Mesa Nº: %d | idC %d | Cód: %d | Produto: %-25s | Total - Pedido: %-12s | Qtde: %d", p.getConsumerNumberTable(), p.getConsumerId(), p.getProductCode(), p.getProductName(), numberFormat1.format(p.getProductValue()), p.getProductAmount())));
                   }
           );


   IO.println();
 double productConsumedInTheTablesFilesDouble = productConsumedInTheTablesFiles
           .stream()
           .mapToDouble(p -> p.getProductValue())
           .reduce((amount, value) -> Double.sum(amount, value))
           .orElse(0);

 IO.println(String.format("Total: %s ", numberFormat1.format(productConsumedInTheTablesFilesDouble)));
 IO.println("--------------------------------------------------------------------------------");

    }

    public static void printTotalConsumed() {
        totalConsumeds
                .stream()
                .forEach(t -> IO.println(t));
    }
}
