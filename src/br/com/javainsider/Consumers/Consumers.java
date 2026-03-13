
package br.com.javainsider.Consumers;

import java.util.*;

public class Consumers {

      public enum Group{
          NA_MESA(0),
          A(1),
          B(1),
          C(2),
          D(2),
          E(3),
          F(3),
          G(4),
          H(4),
          I(5),
          J(5),
          K(6),
          L(6),
          M(7),
          N(7),
          O(8),
          P(8),
          Q(9),
          R(9),
          S(10),
          T(10),
          U(11),
          V(11),
          W(12),
          X(12),
          Y(13),
          Z(13),
          AUSENTE_INATIVO(255);

          private int groupLimit;

          Group(int groupLimit) {
              this.groupLimit = groupLimit;
          }

          protected int getGroupLimit() {
              return groupLimit;
          }


      }

      public enum groupTitular {
          A_H(1),
          B_H(1),
          C_H(1),
          D_H(1),
          E_H(1),
          F_H(1),
          G_H(1),
          H_H(1),
          I_H(1),
          J_H(1),
          K_H(1),
          L_H(1),
          M_H(1),
          N_H(1),
          O_H(1),
          P_H(1),
          Q_H(1),
          R_H(1),
          S_H(1),
          T_H(1),
          U_H(1),
          V_H(1),
          X_H(1),
          W_H(1),
          Y_H(1),
          Z_H(1);

          private int groupTitularLimit;

          groupTitular(int groupTitularLimit) {
              this.groupTitularLimit = groupTitularLimit;
          }


          protected int getGroupTitularLimit() {
              return groupTitularLimit;
          }
      }

    protected final int consumerId;
    protected static int comsumerIdStatic = 1;
    protected String reservationName;
    protected static final String CONSUMER_TYPE = "TIPO: ";
    protected String consumerType;
    protected final String consumerName;
    protected final String phoneNumber;
    protected int consumerNumberTable;
    protected Group group;
    protected static int a;
    protected static int b;
    protected static int c;
    protected static int d;
    protected static int e;
    protected static int f;
    protected static int g;
    protected static int h;
    protected static int i;
    protected static int j;
    protected static int k;
    protected static int l;
    protected static int m;
    protected static int n;
    protected static int o;
    protected static int p;
    protected static int q;
    protected static int r;
    protected static int s;
    protected static int t;
    protected static int u;
    protected static int v;
    protected static int w;
    protected static int x;
    protected static int y;
    protected static int z;

    protected static int aH;
    protected static int bH;
    protected static int cH;
    protected static int dH;
    protected static int eH;
    protected static int fH;
    protected static int gH;
    protected static int hH;
    protected static int iH;
    protected static int jH;
    protected static int kH;
    protected static int lH;
    protected static int mH;
    protected static int nH;
    protected static int oH;
    protected static int pH;
    protected static int qH;
    protected static int rH;
    protected static int sH;
    protected static int tH;
    protected static int uH;
    protected static int vH;
    protected static int wH;
    protected static int xH;
    protected static int yH;
    protected static int zH;


    static List<Consumers> consumerList = new ArrayList<>();
    static Map<String, Integer> groupAmountMAP = new HashMap<>();
    static Map<Consumers.Group, Consumers.groupTitular> groupAndGroupTMap = new HashMap<>();
    static Map<Group, Integer> showGroupCapacity = new TreeMap<>();
    static Map<Group, Integer>showGroupUsed = new TreeMap<>();

    protected String getReservationName() {
        return reservationName;
    }

    protected static Map<String, Integer> getGroupAmountMAP() {
        return groupAmountMAP;
    }

    protected static Map<Group, groupTitular> getGroupAndGroupTMap() {
        return groupAndGroupTMap;
    }

   protected static Map<Group, Integer> getShowGroupCapacity() {
        return showGroupCapacity;
    }

    protected static Map<Group, Integer> getShowGroupUsed() {
        return showGroupUsed;
    }

    protected static void setShowGroupUsed(Map<Group, Integer> showGroupUsed) {
        Consumers.showGroupUsed = showGroupUsed;
    }

    public String getConsumerType() {
        return consumerType;
    }

    protected void setConsumerType(String consumerType) {
        this.consumerType = consumerType;
    }

    protected String getReservationHolderName() {
        return reservationName;
    }


    public String getConsumerName() {
        return consumerName;
    }

    protected String getPhoneNumber() {
        return phoneNumber;
    }

    public int getConsumerNumberTable() {
        return consumerNumberTable;
    }

    protected void setConsumerNumberTable(int consumerNumberTable) {
        this.consumerNumberTable = consumerNumberTable;
    }

    protected Group getGroup() {
        return group;
    }

    protected void setGroup(Group group) {
        this.group = group;
    }

    public int getConsumerId() {
        return consumerId;
    }

    protected static int getA() {
        return a;
    }

    protected static int getB() {
        return b;
    }

    protected static  int getC() {
        return c;
    }

    protected static  int getD() {
        return d;
    }

    protected static  int getE() {
        return e;
    }

    protected static  int getF() {
        return f;
    }

    protected static  int getG() {
        return g;
    }

    protected static  int getH() {
        return h;
    }

    protected static  int getI() {
        return i;
    }

    protected static  int getJ() {
        return j;
    }

    protected static  int getK() {
        return k;
    }

    protected static  int getL() {
        return l;
    }

    protected static  int getM() {
        return m;
    }

    protected static  int getN() {
        return n;
    }

    protected static  int getO() {
        return o;
    }

    protected static  int getP() {
        return p;
    }

    protected static  int getQ() {
        return q;
    }

    protected static  int getR() {
        return r;
    }

    protected static  int getS() {
        return s;
    }

    protected static  int getT() {
        return t;
    }

    protected static  int getU() {
        return u;
    }

    protected static  int getV() {
        return v;
    }

    protected static  int getW() {
        return w;
    }

    protected static  int getX() {
        return x;
    }

    protected static  int getY() {
        return y;
    }

    protected static  int getZ() {
        return z;
    }

    protected static int getaT() {
        return aH;
    }

    protected static int getbT() {
        return bH;
    }

    protected static int getcT() {
        return cH;
    }

    protected static int getdT() {
        return dH;
    }

    protected static int geteT() {
        return eH;
    }

    protected static int getfT() {
        return fH;
    }

    protected static int getgT() {
        return gH;
    }

    protected static int gethT() {
        return hH;
    }

    protected static int getiT() {
        return iH;
    }

    protected static int getjT() {
        return jH;
    }

    protected static int getkT() {
        return kH;
    }

    protected static int getlT() {
        return lH;
    }

    protected static int getmT() {
        return mH;
    }

    protected static int getnT() {
        return nH;
    }

    protected static int getoT() {
        return oH;
    }

    protected static int getpT() {
        return pH;
    }

    protected static int getqT() {
        return qH;
    }

    protected static int getrT() {
        return rH;
    }

    protected static int getsT() {
        return sH;
    }

    protected static int gettT() {
        return tH;
    }

    protected static int getuT() {
        return uH;
    }

    protected static int getvT() {
        return vH;
    }

    protected static int getwT() {
        return wH;
    }

    protected static int getxT() {
        return xH;
    }

    protected static int getyT() {
        return yH;
    }

    protected static int getzT() {
        return zH;
    }

    public static List<Consumers> getConsumerList() {
        return consumerList;
    }

    protected static  int getComsumerIdStatic() {
        return comsumerIdStatic;
    }


    public Consumers(int consumerId, String consumerName, int consumerNumberTable, Group group) {
        this.consumerId = consumerId;
        this.consumerName = consumerName;
        this.consumerNumberTable = consumerNumberTable;
        this.phoneNumber = "(00)00000-0000";
        this.group = group;
    }

    public Consumers(int consumerId, String reservationName, int consumerNumberTable, String phoneNumber, Group group, String consumerType) {
        this.consumerId = consumerId;
        this.reservationName = reservationName;
        this.consumerNumberTable = consumerNumberTable;
        this.phoneNumber = phoneNumber;
        this.group = group;
        this.consumerName = reservationName;
        this.consumerType = consumerType;
    }

    public static void printConsumer() {
        IO.println("-------------------------------------------------------------------------------------");
        if (!consumerList.isEmpty()) {
            IO.println("Lista de Clientes / Reservas");
            consumerList.forEach(System.out::println);
            IO.println("------------------------------------------------------------------------------------");
        }
    }

    public static void printReservationConsumer() {
        if (!consumerList.isEmpty()) {
            IO.println("Titulares de reserva(s)");
            consumerList.stream()
                    .filter((c) -> c.reservationName != null)
                    .forEach((c) -> String.format("IdC: %d | Nome: %-50s | Mesa Nº: %d | Contato: %s | Grupo %s | %s | %s", c.consumerId, c.reservationName, c.consumerNumberTable, c.phoneNumber, c.group, CONSUMER_TYPE, c.consumerType));
        }
    }

    public static void deleteConsumer(int consumerId) {
        consumerList.removeIf((c) -> c.consumerId == consumerId);
        IO.println("Cliente removido com sucesso!");
    }

    public static void othersTablesConsumers(int iDc, int holdTable, int newConsumerNumberTable) {
        for (var c : consumerList) {
            if (c.getConsumerNumberTable() == holdTable && c.getConsumerId() == iDc) {
                c.setConsumerNumberTable(newConsumerNumberTable);
            }
        }
    }

    @Override
    public String toString() {
        return String.format("IdC: %d | Nome: %-50s | Mesa Nº: %-3d | Contato: %s | Grupo: %-15s | %s %s", consumerId, consumerName, consumerNumberTable, phoneNumber, group, CONSUMER_TYPE, consumerType);
    }
}
