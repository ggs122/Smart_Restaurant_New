package br.com.javainsider.AppTest;

import br.com.javainsider.Consumers.ConsumerUtilities;
import br.com.javainsider.Consumers.Consumers;
import br.com.javainsider.Consumers.Hall;
import br.com.javainsider.StockProductAndCashRegister.CashRegister;
import br.com.javainsider.StockProductAndCashRegister.StockProduct;

import java.io.IOException;

public class AppTest1 {

    static void main(String[] args)  {

        StockProduct.createProductInStock("Dell Vale Uva / Lata", 7.50, 25);
        StockProduct.createProductInStock("Coca-cola 1LT", 9.50, 15);
        StockProduct.createProductInStock("Ice Tea / Lata - 300ml", 4.50, 25);
        StockProduct.printStockProduct();

        StockProduct.findProductForProductCode(100000500);

        StockProduct.printStockProduct();


        StockProduct.printStockProduct();

        StockProduct.subtarctsProducts.subtractsOnProducts(100000500);
        StockProduct.printStockProduct();

        StockProduct.sumProducts.sum(100000500, 5);
        StockProduct.printStockProduct();

        Hall.createTablesInHall(1);
        Hall.createTablesInHall(3);
        Hall.createTablesInHall(3);
        Hall.createTablesInHall(2);

        Hall.printTablesInHallCreated();


        Consumers.printConsumer();

        Consumers.printReservationConsumer();


        ConsumerUtilities.createReservationGroup("Oswaldo Junqueira", "(21)97090-5556", "A", 1);
        ConsumerUtilities.createReservationGroup("Inácio Lima", "(21)96598-7557", "C", 1);
        ConsumerUtilities.createReservationGroup("Farias de Souza", "(21)96598-7557", "C", 2);
        ConsumerUtilities.createReservationGroup("Isadora Pompeu", "(21)96598-5555", "C", 2);
        ConsumerUtilities.createReservationGroup("Rita de Cássia", "(21)96541-7856", "E", 1);
        ConsumerUtilities.createReservationGroup("Emanoel O. Pires", "(21)96598-5477", "E", 2);
        ConsumerUtilities.createReservationGroup("Salomão O. Souza", "(21)96598-5477", "E", 2);
        ConsumerUtilities.createReservationGroup("Simone Almeida", "(21)95544-2233", "A", 1);
        ConsumerUtilities.createReservationGroup("Carlos Aguiar", "(21)96599-3332", "B", 1);
        ConsumerUtilities.createReservationGroup("Rogério Lima", "(21)96599-3332", "B", 1);

        Consumers.printConsumer();

        Consumers.printConsumer();
        ConsumerUtilities.changeConsumerTypeForCompanion(5, "E");
        ConsumerUtilities.showGroupLimits();

        Hall.putConsumersInTheTable(1, 1, "A", "11/02/2026 19:33", "11/02/2026 20:50");
        Hall.putConsumersInTheTable(2,5,"E", "14/02/2026 14:07", "14/02/2026 16:10");
        Hall.putConsumersInTheTable(2,4,"E", "14/02/2026 14:07", "14/02/2026 16:10");
        Hall.putConsumersInTheTable(2,6,"E", "14/02/2026 14:07", "14/02/2026 16:10");
        Hall.putConsumersInTheTable(4, 2, "C", "16/02/2026 18:58", "16/02/2026 21:30");
        Hall.putConsumersInTheTable(4, 3, "C", "16/02/2026 18:58", "16/02/2026 21:30");
        Hall.putConsumersInTheTable(3, 7, "B", "09/03/2026 18:40", "09/03/2026 20:40");

        Hall.printTablesInHallCreated();

        ConsumerUtilities.showGroupLimits();

        Consumers.printConsumer();

        Hall.printaConumersInTheTable();

        StockProduct.printStockProduct();

        StockProduct.createConsumerInTheTable(1,1, 100000500, 2);
        StockProduct.createConsumerInTheTable(2,4, 100000500, 1);
        StockProduct.createConsumerInTheTable(2,5, 100000501, 1);
        StockProduct.createConsumerInTheTable(2,6, 100000502, 2);
        StockProduct.createConsumerInTheTable(4, 2, 100000500, 1);
        StockProduct.createConsumerInTheTable(4, 3, 100000500, 1);
        StockProduct.createConsumerInTheTable(1, 4, 100000501, 1);
        StockProduct.createConsumerInTheTable(1, 4, 100000502, 1);
        StockProduct.createConsumerInTheTable(3, 7, 100000500, 1);
        StockProduct.createConsumerInTheTable(3, 7, 100000502, 2);

//        StockProduct.printConsumerInTheTable();

        StockProduct.printStockProduct();

        StockProduct.printProductsConsumeds(1);

//        StockProduct.printProductsConsumeds();

        StockProduct.othersTablesForNewTables(4, 2, 1);

        StockProduct.printProductsConsumeds(1);

//        StockProduct.printProductsConsumeds();

        StockProduct.productConsumedForConsumerSpecific(4, 1);

        StockProduct.productsConsumedFindForName("Rita de Cássia");
        StockProduct.productsConsumedWithId(4);

        StockProduct.printStockProduct();


        StockProduct.printProductsConsumeds(1);

        StockProduct.printStockProduct();

        IO.println("--------------------------------");

        IO.println(StockProduct.printProductsConsumeds(1));
        IO.println(StockProduct.productConsumedForConsumerSpecific(4, 1));
        IO.println(StockProduct.productsConsumedWithId(4));
        IO.println(StockProduct.productsConsumedFindForName("Rita de Cássia"));


//        System.out.println(CashRegister.createRegisterForPaymentNumberTable(1));

        CashRegister.payment(3, 4, 0, 0, 0, "Rita de Cássia", 21.50);
        StockProduct.printProductsConsumeds(1);

//        CashRegister.payment(1, 1, 2, 0, 0, "", 18.50);
//        StockProduct.printProductsConsumeds(2);
//
//        CashRegister.payment(1, 4, 4, 0, 0, "", 15.00);
//        StockProduct.printProductsConsumeds(4);

//        Runnable p1 = new CashRegister.PaymentTask(1, 2,1, 0, 0, "", 50.50);
//        Runnable p2 = new CashRegister.PaymentTask(1, 1, 2,0, 0, "", 18.50);
//        Runnable p3 = new CashRegister.PaymentTask(1, 4, 4, 0, 0, "", 15.00);
//
//        new Thread(p1).start();
//        new Thread(p2).start();
//        new Thread(p3).start();
//
//        StockProduct.printProductsConsumeds(1);
//        StockProduct.printProductsConsumeds(2);
//        StockProduct.printProductsConsumeds(4);

//        Hall.putConsumersInTheTableWithoutGroup(3, "Carlos Aguiar", "(21)96547-9889", 1, "A", "07/03/2026 12:14", "07/03/2026 15:14");
//        Hall.putConsumersInTheTableWithoutGroup(3, "Aguiar", "(21)96547-9889", 2, "A", "07/03/2026 12:14", "07/03/2026 15:14");


        Consumers.printConsumer();

        Hall.printTablesInHallCreated();

        StockProduct.productsConsumedWithId(7);

        CashRegister.paymentName(1, 0, "Carlos Aguiar", 16.50);
        StockProduct.printProductsConsumeds(3);

        StockProduct.createdStockOfProductsLog();

        ConsumerUtilities.creatrCostumerListLog();

        StockProduct.productsConsumedsIntheTablesLog();













    }

}
