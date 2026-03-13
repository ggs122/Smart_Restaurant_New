package br.com.javainsider.StockProductAndCashRegister;

import br.com.javainsider.Consumers.Consumers;
import br.com.javainsider.Consumers.Hall;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.text.NumberFormat;
import java.util.*;

public class StockProduct {

    private int numberTable;
    private int productCode;
    private int consumerId;
    private static int productCodeStatic = 100000500;
    private String productName;
    private double productValue;
    private int productAmount;
    private double amountValueAccount;
    private NumberFormat numberFormat = NumberFormat.getCurrencyInstance();

    static List<StockProduct> stockProductList = new ArrayList<>();
    static List<StockProduct> productsConsumedInTheRoomsList = new ArrayList<>();
    static List<StockProduct> productConsumedInTheTablesFiles = new ArrayList<>();
    static Set<Hall> tableList = Hall.getTableList();
    static List<Consumers> consumerList = Consumers.getConsumerList();

    public StockProduct(int numberTable, int consumerId, int productCode, String productName, double productValue, int productAmount) {
        this.numberTable = numberTable;
        this.consumerId = consumerId;
        this.productCode = productCode;
        this.productName = productName;
        this.productValue = productValue;
        this.productAmount = productAmount;
    }

    public StockProduct(StockProduct stockProductOther) {
        this.numberTable = stockProductOther.numberTable;
        this.consumerId = stockProductOther.consumerId;
        this.productCode = stockProductOther.productCode;
        this.productName = stockProductOther.productName;
        this.productValue = stockProductOther.productValue;
        this.productAmount = stockProductOther.productAmount;
    }

    public StockProduct(int numberTable, double amountValueAccount) {
        this.numberTable = numberTable;
        this.amountValueAccount = amountValueAccount;
    }

    public StockProduct(int numberTable, int consumerId, double amountValueAccount) {
        this.numberTable = numberTable;
        this.consumerId = consumerId;
        this.amountValueAccount = amountValueAccount;
    }


    public static List<StockProduct> getProductConsumedInTheTablesFiles() {
        return productConsumedInTheTablesFiles;
    }

    public int getConsumerNumberTable() {
        return numberTable;
    }

    public int getProductAmount() {
        return productAmount;
    }

    private void setProductAmount(int productAmount) {
        this.productAmount = productAmount;
    }

    public static List<StockProduct> getProductsConsumedInTheRoomsList() {
        return productsConsumedInTheRoomsList;
    }

    private void setNumberTable(int numberTable) {
        this.numberTable = numberTable;
    }

    public int getConsumerId() {
        return consumerId;
    }

    private void setConsumerId(int consumerId) {
        this.consumerId = consumerId;
    }

    public double getProductValue() {
        return productValue;
    }

    public int getProductCode() {
        return productCode;
    }

    public int getNumberTable() {
        return numberTable;
    }

    public String getProductName() {
        return productName;
    }

    public static void createProductInStock(String productName, double productValue, int productAmount) {
        if (productName == null || productValue <= 0 || productAmount <= 0) {
            IO.println("Nome do produto deve existir ou\nvalor do produto menor do que zero ou\nquantidade do produto menor do que zero");
            return;
        }

        boolean alreadyExisted = false;
        for (StockProduct p : stockProductList) {
            if (p.productName.equalsIgnoreCase(productName)) {
                alreadyExisted = true;
                break;
            }
        }

        if (alreadyExisted) {
            IO.println("Este produto já foi cadastrado anteriormente.");
        } else {
            int consumerNumberTableLocal = 0;
            int consumerIdLocal = 0;
            int productOrderLocal = productCodeStatic++;

            StockProduct newProduct1 = new StockProduct(consumerNumberTableLocal, consumerIdLocal, productOrderLocal, productName, productValue, productAmount);
            StockProduct newProduct2 = new StockProduct(newProduct1);
            stockProductList.add(newProduct1);
            productsConsumedInTheRoomsList.add(newProduct2);
            for (int i = 0; i < productsConsumedInTheRoomsList.size(); i++) {
              StockProduct productsConsumedInTheRoomsOptions = productsConsumedInTheRoomsList.get(i);
              productsConsumedInTheRoomsOptions.productAmount = 0;
            }
            IO.println("---------------------------------------");
            System.out.println("Produto cadastrado com sucesso!");
            IO.println("---------------------------------------");
        }
    }

    public static void createConsumerInTheTable(int consumerNumberTable, int consumerId, int productCode, int productAmount) {
        for (var t : tableList) {
            for (var s : stockProductList) {
                for (var c : consumerList) {
                    if (t.getConsumerNumberTable() == consumerNumberTable && s.productCode == productCode && productAmount > 0 && c.getConsumerId() == consumerId) {
                        StockProduct stockProduct = new StockProduct(consumerNumberTable, consumerId, productCode, s.productName, productAmount * s.productValue, productAmount);
                        StockProduct stockProductCopy = new StockProduct(stockProduct);
                        productsConsumedInTheRoomsList.add(stockProductCopy);
                        s.productAmount -= productAmount;
                        IO.println("--------------------------------------------------------------------------------------------");
                        IO.println(String.format("Produto: %s | Adicionado a Cliente: %d | Com sucesso!", s.productName, consumerId));
                        IO.println("--------------------------------------------------------------------------------------------");

                    }
                }
            }
        }
    }

    public static void findProductForProductCode(int productCode) {
        if (productCode < 100000500) {
            IO.println("Código de produto inválido");
            return;
        }
        for (int i = 0; i < stockProductList.size(); i++) {
          StockProduct stockProductListOptions = stockProductList.get(i);
          if (stockProductListOptions.productCode == productCode) {
              IO.println("------------------------------------------------------------------------------------------");
              IO.println("Produto encontrado:");
              IO.println(stockProductListOptions);
              IO.println("------------------------------------------------------------------------------------------");
              return;
          } else {
              IO.println("Código de produto não existe!");
              return;
          }
        }
    }

    public static void findProductWithProductName(String productName) {
        stockProductList
                .stream()
                .filter(s -> s.productName.equals(productName))
                .forEach(s -> IO.println(s));
        IO.println("Caso o nome do produto  não apareça:\n1) nome do produto digitado errado.\n2) produto inexistente.");
    }

    public static void deleteProductByCode(int productCode) {
        stockProductList.removeIf(stockProduct -> {
           if (stockProduct.productCode == productCode) {
               IO.println("----------------------------------------------------------");
               IO.println("Produto código: " + productCode + ", deletado com sucesso!");
               IO.println("----------------------------------------------------------");
               return true;
           }
           return false;
        });
    }

     public static SubtarctsProducts subtarctsProducts = new SubtarctsProducts() {
        @Override
        public boolean subtractsOnProducts(int productCode) {
            for (int i = 0; i < stockProductList.size(); i++) {
                StockProduct stockProductListOptions = stockProductList.get(i);
                if (stockProductListOptions.productCode == productCode) {
                   int newProductAmount = stockProductListOptions.productAmount - 1;
                   stockProductListOptions.setProductAmount(newProductAmount);
                   IO.println("-----------------------------------------------------------------------");
                   IO.println("Foi retirado 1 produto do estoque, produto com o código: " + productCode);
                   IO.println("-----------------------------------------------------------------------");
                   return true;
                }
            }
            IO.println("-----------------------------------------------------------------------");
            IO.println("Ops! Código inválido. Impossível restirar produtos do estoque");
            IO.println("-----------------------------------------------------------------------");
            return false;
        }
    };

    public static SumProducts sumProducts = new SumProducts() {
        @Override
        public boolean sum(int productCode, int productAmount) {
            for (int i = 0; i < stockProductList.size(); i++) {
                StockProduct stockProductListOptions = stockProductList.get(i);
                if (stockProductListOptions.productCode == productCode && productAmount > 0) {
                    int newAmount = stockProductListOptions.productAmount += productAmount;
                    stockProductListOptions.setProductAmount(newAmount);
                    IO.println("--------------------------------------------------------------------------------------------------------------");
                    IO.println("Foram adicionados: " + productAmount + ", produto(s) com o código: " + productCode + " ao estoque de produtos.");
                    IO.println("--------------------------------------------------------------------------------------------------------------");
                    return true;
                }
            }
            IO.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------");
            IO.println("Código inválido ou quantidade de produtos menor do que zero\nDigite um código de produto válido.\nAdicione um número de produto que seja maior do que zero.");
            IO.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------");
            return false;
        }
    };

    public  static void printStockProduct() {
        IO.println("------------------------------------------------------------------------------------------");
        if (!stockProductList.isEmpty()) {
            IO.println("> Estoque de produtos <");
            stockProductList.sort(Comparator.comparing((s) -> s.productCode));
            stockProductList.forEach((s) -> System.out.println(s));
        }
        IO.println("------------------------------------------------------------------------------------------");
    }

    public static double printProductsConsumeds(int numberTable) {
        double localProductTotalDouble = 0;
        if (!productsConsumedInTheRoomsList.isEmpty() && !tableList.isEmpty() && !consumerList.isEmpty()) {
            IO.println("---------------------------------------------------------------------------------------------------------");
            NumberFormat numberFormat1 = NumberFormat.getCurrencyInstance();
            numberFormat1.setCurrency(Currency.getInstance("BRL"));
              int localNumberTable = tableList
                    .stream()
                      .mapToInt(p -> p.getConsumerNumberTable())
                            .filter(p -> p == numberTable)
                                    .findFirst()
                                            .orElse(0);

              IO.println(String.format("Mesa: %d", localNumberTable));
              tableList
                      .stream()
                              .filter(p -> p.getConsumerNumberTable() == numberTable)
                                      .forEach(p -> IO.println(String.format("Mesa para: (%d) | Assentos ocupados: (%d)", p.getChairAmountForTable(), p.getSeatingStatusInt())));

            IO.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
            IO.println("Quem está na mesa:");
            consumerList
                    .stream()
                            .filter(c -> c.getConsumerNumberTable() == numberTable)
                                    .forEach(c -> IO.println(String.format(String.format("IdC: %-9d | Nome: %-38s | Tipo: %s", c.getConsumerId(), c.getConsumerName(), c.getConsumerType()))));
            IO.println("||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
            IO.println("Produtos Consumidos:");
            productsConsumedInTheRoomsList
                    .stream()
                    .filter(p -> p.productAmount > 0 && p.numberTable == numberTable)
                    .forEach(p -> IO.println(String.format("Idc: %d | Prod. Cód: %d | Produto: %-25s | Total Produtos: %s | Qtde: %d",p.consumerId, p.productCode, p.productName, numberFormat1.format(p.productValue), p.productAmount, p.productAmount)));

           double productsTotal = productsConsumedInTheRoomsList
                    .stream()
                    .filter(p -> p.numberTable == numberTable)
                    .mapToDouble(p -> p.productValue)
                    .sum();
           IO.println(String.format("Total: %s", numberFormat1.format(productsTotal)));
           localProductTotalDouble = productsTotal;
            IO.println("---------------------------------------------------------------------------------------------------------");
        }

        return localProductTotalDouble;
    }

    public static double productConsumedForConsumerSpecific(int iDc, int numberTable) {
        IO.println("---------------------------------------------------------------------------------------------");
        double localProductTotalDouble = 0;
        NumberFormat numberFormat1 = NumberFormat.getCurrencyInstance();
        numberFormat1.setCurrency(Currency.getInstance("BRL"));
       List<Integer> productsConsumedInTheRoomsListInteger = consumerList
                .stream()
                .filter(p -> p.getConsumerId() == iDc && p.getConsumerNumberTable() == numberTable)
                .map(p -> p.getConsumerNumberTable())
                .distinct()
                .toList();

       productsConsumedInTheRoomsListInteger
               .stream()
               .filter(p -> p == numberTable)
               .forEach(p -> IO.println(String.format("Mesa Nº: %d", p)));
               IO.println();
               IO.println("Cliente:");
        consumerList
                       .stream()
                       .filter(c -> c.getConsumerId() == iDc && c.getConsumerNumberTable() == numberTable)
                       .forEach(c -> IO.println(String.format("IdC: %-9d | Nome: %-38s | Tipo: %s", c.getConsumerId(), c.getConsumerName(), c.getConsumerType())));
                       IO.println();
                       IO.println("Consumo");
        productsConsumedInTheRoomsList
                       .stream()
                       .filter(pr -> pr.getConsumerId() == iDc && pr.getConsumerNumberTable() == numberTable)
                       .forEach(pr -> IO.println(pr));
        IO.println();
              double total = productsConsumedInTheRoomsList
                       .stream()
                       .filter(pr -> pr.getConsumerId() == iDc && pr.getConsumerNumberTable() == numberTable)
                       .mapToDouble(c -> c.productValue)
                       .reduce((amount, value) -> Double.sum(amount, value))
                       .orElse(0);
              IO.println("Total: " + numberFormat1.format(total));
              localProductTotalDouble = total;
               IO.println("---------------------------------------------------------------------------------------------");

        return localProductTotalDouble;
    }

    public static double productsConsumedWithId(int iDc) {
        IO.println("-----------------------------------------------------------------------------------------------------");
        double localProductTotalDouble = 0;

        consumerList
                .stream()
                .filter(c -> c.getConsumerId() == iDc)
                        .mapToInt(c -> c.getConsumerNumberTable())
                                .distinct()
                                        .forEach(c -> IO.println(String.format("Mesa Nº: %d", c)));
        IO.println();
        IO.println("Cliente:");
        consumerList
                .stream()
                        .filter(c -> c.getConsumerId() == iDc)
                                .forEach(c -> IO.println(String.format("IdC: %-9d | Nome: %-38s | Tipo: %s", c.getConsumerId(), c.getConsumerName(), c.getConsumerType())));
        IO.println();
        IO.println("Produtos Consumidos:");
        getProductsConsumedInTheRoomsList()
                .stream()
                        .filter(p -> p.consumerId == iDc)
                                .forEach(p -> IO.println(p));
        IO.println();
      double totalProductsConsumedInTheRoomList = productsConsumedInTheRoomsList
                .stream()
                        .filter(p -> p.consumerId == iDc)
                                .mapToDouble(p -> p.productValue)
                                        .reduce((amount, value) -> Double.sum(amount, value))
                                                .orElse(0);
      NumberFormat numberFormat1 = NumberFormat.getCurrencyInstance();
      numberFormat1.setCurrency(Currency.getInstance("BRL"));
      IO.println(String.format("Total: %s", numberFormat1.format(totalProductsConsumedInTheRoomList)));
      localProductTotalDouble = totalProductsConsumedInTheRoomList;

        IO.println("-----------------------------------------------------------------------------------------------------");
        return localProductTotalDouble;
    }

    public static double productsConsumedFindForName(String consumerName) {
        IO.println("-----------------------------------------------------------------------------------------------------");
      double localTotal = 0;

        consumerList
                .stream()
                .distinct()
                        .filter(c -> c.getConsumerName() == consumerName)
                                .forEach(c -> IO.println(String.format("Mesa Nº %d", c.getConsumerNumberTable())));
        IO.println();
        IO.println("Cliente:");
        consumerList
                .stream()
                        .filter(c -> c.getConsumerName() == consumerName)
                                .forEach(c -> IO.println(String.format("IdC: %-9d | Nome: %-38s | Tipo: %s", c.getConsumerId(), c.getConsumerName(), c.getConsumerType())));
        IO.println();
        IO.println("Consumo");
        consumerList
                .forEach(
                        c -> {
                            if (c.getConsumerName().equals(consumerName)) {
                                productsConsumedInTheRoomsList
                                        .stream()
                                        .filter(p -> p.consumerId == c.getConsumerId())
                                        .forEach(p -> IO.println(String.format("Idc: %d | Cód: %d | Produto: %-25s | Preço: %s | Qtde: %d", p.consumerId, p.productCode, p.productName, p.numberFormat.format(p.productValue), p.productAmount)));
                                IO.println();
                            double totalValueProducts = productsConsumedInTheRoomsList
                                        .stream()
                                        .filter(p -> p.consumerId == c.getConsumerId())
                                        .mapToDouble(p -> p.productValue)
                                        .reduce((amount, value) -> Double.sum(amount, value))
                                        .orElse(0);
                            NumberFormat numberFormat1 = NumberFormat.getCurrencyInstance();
                            numberFormat1.setCurrency(Currency.getInstance("BRL"));
                            IO.println(String.format("Total: %s", numberFormat1.format(totalValueProducts)));
                            }

                        }
                );

        for (var c : consumerList) {
            for (var p : productsConsumedInTheRoomsList) {
                if (c.getConsumerName().equals(consumerName) && c.getConsumerId() == p.consumerId) {
                    localTotal += p.productValue;
                }
            }
        }
        IO.println("-----------------------------------------------------------------------------------------------------");
        return localTotal;
    }

    public static void othersTablesForNewTables(int iDc, int holdTable, int newTable) {
        consumerList.forEach(c -> {
            if (c.getConsumerId() == iDc && c.getConsumerNumberTable() == holdTable && !c.getConsumerType().equals("Titular")) {
                Consumers.othersTablesConsumers(iDc, holdTable, newTable);
                for (var p : productsConsumedInTheRoomsList) {
                    if (p.getConsumerNumberTable() == holdTable && p.getConsumerId() == iDc && !c.getConsumerType().equals("Titular")) {
                        p.setNumberTable(newTable);
                        for (var t : tableList) {
                            if (t.getConsumerNumberTable() == newTable) {
                                Hall.changeAmountInTheTableForPlus(newTable);
                            }
                        }
                    }
                }
            }
        });
    }

    public static void deleteConsumersInTheTable(int numberTable) {
        for (var p : productsConsumedInTheRoomsList) {
            if (p.numberTable == numberTable) {
                StockProduct.sumProducts.sum(p.productCode, p.productAmount);

            }
        }

        productsConsumedInTheRoomsList
                .removeIf(p -> p.numberTable == numberTable);

    }

    public static void deleteConsumersWithProducts(int numberTable, int productCode) {
        for (var p : productsConsumedInTheRoomsList) {
            if (p.numberTable == numberTable && p.productCode == productCode) {
                StockProduct.sumProducts.sum(productCode, p.productAmount);

            }
        }

        productsConsumedInTheRoomsList
                .removeIf(p -> p.productCode == productCode);

    }

    public static void createdStockOfProductsLog() {
        File file = new File("StockOfProducts_Created");
        if (!file.exists()) {
            file.mkdir();
        }
        try (PrintWriter out = new PrintWriter(new FileWriter("StockOfProducts_Created/StockOfProducts.txt", StandardCharsets.UTF_8))) {
            NumberFormat numberFormat1 = NumberFormat.getCurrencyInstance();
            numberFormat1.setCurrency(Currency.getInstance("BRL"));
            out.println("Relatório de Estoque de produtos:");
            out.println();
            for (var s : stockProductList) {
                out.println(String.format("Cód: %d | Produto: %-35s | Preço: %s | Qtde: %d", s.getProductCode(), s.getProductName(), s.getProductValue(), s.getProductAmount()));
            }
        } catch (IOException e) {

        }
    }

    public static void productsConsumedsIntheTablesLog() {

        File file = new File("ProductsConsumedsInTheTables");
        if (!file.exists()) {
            file.mkdir();
        }

        try(PrintWriter out = new PrintWriter(new FileWriter("ProductsConsumedsInTheTables/pct.txt"))) {
            out.print("Lista de produtod consumidos por mesas:");
            out.println();
            for (var p : productsConsumedInTheRoomsList) {
                out.println(p);
            }
        } catch (IOException e) {
        }
    }

    public static void productsConsumedsIntheTablesForFileLog() {

        File file = new File("ProductsConsumedsInTheTables");
        if (!file.exists()) {
            file.mkdir();
        }

        try(PrintWriter out = new PrintWriter(new FileWriter("ProductsConsumedsInTheTables/pctFiles.txt"))) {
            out.print("Lista de produtod consumidos por mesas: Arquivo salvo com sucesso!");
            out.println();
            for (var p : productConsumedInTheTablesFiles) {
                out.println(p);
            }
        } catch (IOException e) {
        }
    }

    @Override
    public String toString() {
        numberFormat.setCurrency(Currency.getInstance("BRL"));
        return String.format("Cód: %d | Produto: %-35s | Preço: %s | Qtde: %d", productCode, productName, numberFormat.format(productValue), productAmount);
    }
}
