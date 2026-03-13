package br.com.javainsider.Consumers;


import br.com.javainsider.StockProductAndCashRegister.StockProduct;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.text.NumberFormat;
import java.time.DateTimeException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import static br.com.javainsider.Consumers.Consumers.CONSUMER_TYPE;
import static br.com.javainsider.Consumers.Consumers.consumerList;


public class Hall  implements  Comparable<Hall>{

    @Override
    public int compareTo(Hall o) {
        return o.consumerNumberTable;
    }

    protected enum tableDetails {
        MESA_Nº,
        MESA_PARA,
        ASSENTO_Nª,
        ASSENTOS_OCUPADOS,
        MESA_QTDE;
    }

    public enum tableStatus {
        STATUS,
        DISPONÍVEL,
        OCUPADO,
        RESERVADO;
    }

    protected enum customerRetention {
        DURAÇÃO,
        CHECKIN,
        CHECKOUT;
    }

    private int consumerNumberTable;
    private static int staticConsumerNumberTableLocal = 1;
    private int chairAmountForTable;
    private int tableAmount;
    private int productCode;
    private static int productCodeStatic;
    private String productName;
    private double productValue;
    private int productAmount;
    private tableDetails tableNumber;
    private tableDetails tableFor;
    private tableStatus seatingStatusStatus;
    private tableStatus seatingStatus;
    private tableDetails occupoedSeats;
    private int seatingStatusInt = 1;
    private NumberFormat numberFormat = NumberFormat.getCurrencyInstance();
    private customerRetention checkInEnum;
    private LocalDateTime checkIn = LocalDateTime.of(0001, 01, 01, 00, 00);
    private String checkInString;
    private customerRetention checkOutEnum;
    private LocalDateTime checkOut = LocalDateTime.of(0001, 01, 01, 00, 00);
    private String checkOutString;
    private customerRetention durationEnum;
    private LocalTime duration = LocalTime.of(00, 00);
    private String durationString;
    private StockProduct stockProduct;

    public Hall(int consumerNumberTable, int productCode, String productName, double productValue, int productAmount) {
        this.consumerNumberTable = consumerNumberTable;
        this.productCode = productCode;
        this.productName = productName;
        this.productValue = productValue;
        this.productAmount = productAmount;
    }

    public Hall(tableDetails tableNumber, int consumerNumberTable, tableDetails tableFor, int chairAmountForTable, tableStatus seatingStatusStatus, tableStatus seatingStatus, tableDetails occupiedSeats, int seatingStatusInt, int tableAmount, customerRetention checkinEnum, LocalDateTime checkInLocalDateTime, customerRetention checkOutEnum, LocalDateTime checkOutLocalDateTime, customerRetention durationEnum, LocalTime durationLocalTime) {
        this.consumerNumberTable = consumerNumberTable;
        this.chairAmountForTable = chairAmountForTable;
        this.tableAmount = tableAmount;
        this.tableNumber = tableNumber;
        this.tableFor = tableFor;
        this.seatingStatus = seatingStatus;
        this.seatingStatusInt = seatingStatusInt;
        this.seatingStatusStatus = seatingStatusStatus;
        this.occupoedSeats = occupiedSeats;
        this.checkInEnum = checkinEnum;
        this.checkIn = checkInLocalDateTime;
        this.checkOutEnum = checkOutEnum;
        this.checkOut = checkOutLocalDateTime;
        this.durationEnum = durationEnum;
        this.duration = durationLocalTime;
        this.checkInString = checkInLocalDateTime.format(DateTimeFormatter.ofPattern("dd/MM/YYYY HH:mm"));
        this.checkOutString = checkOutLocalDateTime.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        this.durationString = durationLocalTime.format(DateTimeFormatter.ofPattern("HH:mm"));


    }

    public Hall() {

    }

    static Set<Hall> reservationsAndTablesInUse = new HashSet<>();
    static Set<Hall> tableList = new TreeSet<>();
    static List<Consumers> consumersList = Consumers.getConsumerList();
    static Map<Consumers.Group, Integer> showGroupGapacity = Consumers.getShowGroupCapacity();
    static List<StockProduct> productsConsumedInTheRoomsList = StockProduct.getProductsConsumedInTheRoomsList();
    static Map<Consumers.Group, Integer> showGroupUsed = Consumers.getShowGroupUsed();

    public int getSeatingStatusInt() {
        return seatingStatusInt;
    }

    protected void setSeatingStatusInt(int seatingStatusInt) {
        this.seatingStatusInt = seatingStatusInt;
    }

    private void setSeatingStatusStatus(tableStatus seatingStatusStatus) {
        this.seatingStatusStatus = seatingStatusStatus;
    }

    public static Set<Hall> getTableList() {
        return tableList;
    }

    public int getConsumerNumberTable() {
        return consumerNumberTable;
    }

    public int getChairAmountForTable() {
        return chairAmountForTable;
    }

    protected tableDetails getTableFor() {
        return tableFor;
    }

    public tableDetails getTableNumber() {
        return tableNumber;
    }

    private int getTableAmount() {
        return tableAmount;
    }

    private customerRetention getCheckInEnum() {
        return checkInEnum;
    }

    private LocalDateTime getCheckIn() {
        return checkIn;
    }

    private customerRetention getCheckOutEnum() {
        return checkOutEnum;
    }

    private LocalDateTime getCheckOut() {
        return checkOut;
    }

    private customerRetention getDurationEnum() {
        return durationEnum;
    }

    private LocalTime getDuration() {
        return duration;
    }

    private int getProductCode() {
        return productCode;
    }

    private String getCheckInString() {
        return checkInString;
    }

    private String getCheckOutString() {
        return checkOutString;
    }

    private String getDurationString() {
        return durationString;
    }

    public static boolean createTablesInHall(int chairAmountForTable) {
        int tableAmountLocal = 1;
        tableStatus tableStatusLocal = tableStatus.DISPONÍVEL;
        LocalDateTime checkInLocal = LocalDateTime.of(0001, 01, 01, 00, 00);
        LocalDateTime checkOutLocal = LocalDateTime.of(0001, 01, 01, 00, 00);
        LocalTime durationLocal = LocalTime.of(00, 00);
        if (staticConsumerNumberTableLocal > 0 && chairAmountForTable > 0) {
            for (var t : tableList) {
                tableStatusLocal = t.seatingStatusStatus;
            }
                    Hall createTable = new Hall(tableDetails.MESA_Nº, staticConsumerNumberTableLocal++, tableDetails.MESA_PARA, chairAmountForTable, tableStatusLocal, tableStatus.STATUS, tableDetails.ASSENTOS_OCUPADOS, 0, tableAmountLocal, customerRetention.CHECKIN, checkInLocal, customerRetention.CHECKOUT, checkOutLocal, customerRetention.DURAÇÃO, durationLocal);
                    tableList.add(createTable);
            IO.println("-------------------------------------------");
            IO.println(tableAmountLocal + ", mesa(s), com: " + chairAmountForTable + ", assento(s) cada, criada(s) com sucesso!" );
            IO.println("-------------------------------------------");
            return true;
        }
        IO.println("Impossível criar a messa.\nMesa\ncadeiras\nquantidade de mesas\ndevem ser maiores do que zero.");
        return false;
    }



    public static void putConsumersInTheTable(int numberTable, int idc, String group, String checkInStringP, String checkOutStringP) {
        var groupTransformed = Consumers.Group.valueOf(group);
        for (var t : tableList) {
            for (var c : consumersList) {
                if (t.consumerNumberTable == numberTable) {
                    if (c.getConsumerId() == idc) {
                        if (c.getGroup().equals(groupTransformed)) {
                            var showUsedGroupOptions = showGroupUsed.entrySet();
                            for (var s : showUsedGroupOptions) {
                                if (s.getKey().equals(groupTransformed)) {
                                    s.setValue(0);
                                }
                            }
                            t.checkInString = checkInStringP;
                            DateTimeFormatter checkInDateTimeFormatterLocal = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
                            DateTimeFormatter checkOutDateTimeFormatterLocal = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
                            LocalDateTime checkIndateTimePut = LocalDateTime.parse(checkInStringP,checkInDateTimeFormatterLocal);
                            LocalDateTime checkOutdateTimePut = LocalDateTime.parse(checkOutStringP,checkOutDateTimeFormatterLocal);
                            t.checkIn = checkIndateTimePut;
                            t.checkOut = checkOutdateTimePut;
                            t.checkOutString = checkOutStringP;
                            c.setConsumerNumberTable(t.consumerNumberTable);
                            c.setGroup(Consumers.Group.NA_MESA);
                            t.seatingStatusInt++;
                            t.seatingStatusStatus = tableStatus.OCUPADO;
                            Duration duration = Duration.between(t.checkIn, t.checkOut);
                            long hours = duration.toHours();
                            long minutes = duration.toMinutesPart();
                            ConsumerUtilities.decrementGroup(groupTransformed);
                            try {
                                t.duration = LocalTime.of((int) hours, (int) minutes);
                                String resultString = String.format("%02d:%02d", hours, minutes);
                                t.durationString = resultString;
                                IO.println(String.format("O cliente: %s, foi adicionado a mesa com sucesso!", c.getConsumerName()));
                            } catch (DateTimeException d) {
                                IO.println("---------------------------------------------------------------------------");
                                IO.println("Só pode contar a duração para o mesmo dia!\nPor isso a duração está zerada.");
                                IO.println("---------------------------------------------------------------------------");
                            }
                        }
                    }
                }
            }
        }
    }

    public static void putConsumersInTheTableWithoutGroup(int numberTable, String consumerName, String phoneNumber, int consumerType, String group, String checkInStringP, String checkOutStringP) {
        int localConsumerId = 0;
      boolean createReservationGroupBooleam = ConsumerUtilities.createReservationGroup(consumerName, phoneNumber, group, consumerType);

      if (createReservationGroupBooleam) {
          for (var c : consumersList) {
              if (c.getConsumerName().equals(consumerName)) {
                  localConsumerId = c.getConsumerId();

              }
          }

          Hall.putConsumersInTheTable(numberTable, localConsumerId, group, checkInStringP, checkOutStringP);
      }
}

    public static void printTablesInHallCreated() {
        System.out.println("------------------------------------------");
        IO.println("Lista de mesas");
        tableList.stream().sorted(Comparator.comparingInt((t) -> t.consumerNumberTable)).forEach((t) -> System.out.println(String.format("%s: (%d) | %s:  (%d) | %s: %-10s | %s: (%d) | %s: %s | %s: %s | %s: %s", tableDetails.MESA_Nº, t.getConsumerNumberTable(), tableDetails.MESA_PARA, t.getChairAmountForTable(), tableStatus.STATUS, t.seatingStatusStatus, tableDetails.ASSENTOS_OCUPADOS, t.getSeatingStatusInt(), t.getCheckInEnum(), t.getCheckInString(), t.getCheckOutEnum(), t.getCheckOutString(), t.getDurationEnum(), t.getDurationString())));
        IO.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
    }

    public static int returnInt() {
        int consumerNumberTableLocal = 0;

      var cL = consumersList
                .stream()
                .map(c -> c.getConsumerNumberTable())
              .sorted()
                .toList();

      for (var c : cL) {
          consumerNumberTableLocal = c.intValue();
          System.out.println(consumerNumberTableLocal);
      }
        

      return consumerNumberTableLocal;
    }

    public static void printaConumersInTheTable() {

       var numberTableInteger = consumersList
                .stream()
                .map(c -> c.getConsumerNumberTable())
                .distinct()
                .sorted()
                .toList();


        if (!consumersList.isEmpty() && !tableList.isEmpty()) {
            int localConsumerNumberTable = 0;
            int localConsumerId = 0;
            IO.println("||||||||||||||||");
            IO.println("Clientes na Mesa");
            IO.println("||||||||||||||||");
            for (var t : tableList) {
                for (var co : numberTableInteger) {
                   int coInt = co.intValue();
                    if (t.consumerNumberTable == coInt) {
                        IO.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                        IO.println(String.format("%s: (%d) | %s:  %-44d | %s: %s | %s: (%d) | %s: %s | %s: %s | %s: %s", tableDetails.MESA_Nº, t.getConsumerNumberTable(), tableDetails.MESA_PARA, t.getChairAmountForTable(), tableStatus.STATUS, t.seatingStatusStatus, tableDetails.ASSENTOS_OCUPADOS, t.getSeatingStatusInt(), t.getCheckInEnum(), t.getCheckInString(), t.getCheckOutEnum(), t.getCheckOutString(), t.getDurationEnum(), t.getDurationString()));
                        for ( var c : consumersList) {
                            if (c.getConsumerNumberTable() == coInt) {
                                IO.println(String.format("IdC: %-7d | Nome: %-50s | %s %s", c.getConsumerId(), c.getConsumerName(), CONSUMER_TYPE, c.getConsumerType()));
                            }
                        }
                    }
                }
            }

            Hall.createOutPutLogOfHallCreatde();

            IO.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        } else {
            for (var t : tableList) {
                IO.println(String.format("Total de mesas criadas: (%d)", t.getConsumerNumberTable()));
            }
        }
    }

    public static void changeAmountInTheTableForPlus(int consumerNumberTable) {
        for (var t : tableList) {
            if (t.getConsumerNumberTable() == consumerNumberTable) {
                t.setSeatingStatusInt(t.seatingStatusInt += 1);
            }
        }
    }

    public static void changeAmountInTheTableForZero(int consumerNumberTable) {
        for (var t : tableList) {
            if (t.getConsumerNumberTable() == consumerNumberTable) {
                t.setSeatingStatusInt(t.seatingStatusInt = 0);
            }
        }
    }

    public static void changeAmountInTheTableForMinusOne(int id) {
        int localTest = 0;

        for (var t : tableList) {
            for (var c : consumersList) {
                if (c.getConsumerId() == id && c.getConsumerNumberTable() == t.getConsumerNumberTable()) {
                    localTest = t.seatingStatusInt;
                    t.setSeatingStatusInt(localTest - 1);
                }
            }
        }
    }

    public static void changeDetailsInTheTable(int numbertable) {
        String localStringCheckin = "01/01/0001 00:00";
        String localStringCheckout = "01/01/0001 00:00";
        String localStringDuration = "00:00";
        for (var t : tableList) {
            if (t.getConsumerNumberTable() == numbertable) {
                t.setSeatingStatusStatus(tableStatus.DISPONÍVEL);
                t.checkInString = localStringCheckin;
                t.checkOutString = localStringCheckout;
                t.durationString = localStringDuration;
            }
        }
    }

    private static void createOutPutLogOfHallCreatde() {
        File file = new File("Hall_created");
        if (!file.exists()) {
            file.mkdir();
        }

        try (PrintWriter out = new PrintWriter(new FileWriter("Hall_created/H.txt", StandardCharsets.UTF_8))) {
            out.write("Relatório de mesas:");
            out.println();
            for (var t : tableList) {
                out.println(String.format("%s: (%d) | %s:  %d | %s: %-15s | %s: (%d) | %s: %s | %s: %s | %s: %s", tableDetails.MESA_Nº, t.getConsumerNumberTable(), tableDetails.MESA_PARA, t.getChairAmountForTable(), tableStatus.STATUS, t.seatingStatusStatus, tableDetails.ASSENTOS_OCUPADOS, t.getSeatingStatusInt(), t.getCheckInEnum(), t.getCheckInString(), t.getCheckOutEnum(), t.getCheckOutString(), t.getDurationEnum(), t.getDurationString()));
            }

        } catch (IOException e) {

        }

    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Hall hall = (Hall) o;
        return consumerNumberTable == hall.consumerNumberTable && productCode == hall.productCode && Double.compare(productValue, hall.productValue) == 0 && productAmount == hall.productAmount && Objects.equals(productName, hall.productName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(consumerNumberTable, productCode, productName, productValue, productAmount);
    }
}
