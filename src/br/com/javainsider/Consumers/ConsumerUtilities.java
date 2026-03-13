package br.com.javainsider.Consumers;

import br.com.javainsider.StockProductAndCashRegister.StockProduct;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.*;

import static br.com.javainsider.Consumers.Consumers.Group.*;
import static br.com.javainsider.Consumers.Consumers.groupTitular.*;

public class ConsumerUtilities {

    static List<Consumers> consumerList = Consumers.getConsumerList();
    static Map<String, Integer> groupAmountMAP = Consumers.getGroupAmountMAP();
    static Map<Consumers.Group, Consumers.groupTitular> groupAndGroupTMap = Consumers.getGroupAndGroupTMap();
    static Map<Consumers.Group, Integer> showGroupGapacity = Consumers.getShowGroupCapacity();
    static Map<Consumers.Group, Integer> showGroupUsed = Consumers.getShowGroupUsed();

    public static boolean createReservationGroup(String consumerName, String phoneNumber, String group, int consumerType) {
        boolean isPhoneValid = phoneNumber.matches("^\\(\\d{2}\\)9\\d{4}-\\d{4}$");

        if (!isPhoneValid) {
            IO.println("Formato de telefone inválido");
            return false;
        }

        if (ConsumerUtilities.consumerNameValited(consumerName, group)) {
            return false;
        }

        Consumers.Group groupReservation;
        try {
            groupReservation = Consumers.Group.valueOf(group.toUpperCase());
        } catch (IllegalArgumentException ex) {
            IO.println("Grupo inválido");
            return false;
        }

        ConsumerUtilities.validateCreateConsumerIncremente(consumerName, phoneNumber, groupReservation, group, ConsumerUtilities.limitValited(consumerType, groupReservation));
        return false;
    }

    private static void consumersRegister(String consumerName, String fone, Consumers.Group grp, String consumerType) {
        Consumers consumers = new Consumers(Consumers.comsumerIdStatic, consumerName, 0, fone, grp, consumerType);
        consumerList.add(consumers);
        Consumers.comsumerIdStatic++;
        IO.println("---------------------------------------------------------------------------------");
        IO.println("Titular da reserva com o nome: " + consumerName + ", criado com sucesso!");
        IO.println("---------------------------------------------------------------------------------");
    }

    private static int incrementCountGroup(Consumers.Group group) {
        int incrementValueGroup = switch (group) {
            case A -> ++Consumers.a;
            case B -> ++Consumers.b;
            case C -> ++Consumers.c;
            case D -> ++Consumers.d;
            case E -> ++Consumers.e;
            case F -> ++Consumers.f;
            case G -> ++Consumers.g;
            case H -> ++Consumers.h;
            case I -> ++Consumers.i;
            case J -> ++Consumers.j;
            case K -> ++Consumers.k;
            case L -> ++Consumers.l;
            case M -> ++Consumers.m;
            case N -> ++Consumers.n;
            case O -> ++Consumers.o;
            case P -> ++Consumers.p;
            case Q -> ++Consumers.q;
            case R -> ++Consumers.r;
            case S -> ++Consumers.s;
            case T -> ++Consumers.t;
            case U -> ++Consumers.u;
            case V -> ++Consumers.v;
            case W -> ++Consumers.w;
            case X -> ++Consumers.x;
            case Y -> ++Consumers.y;
            case Z -> ++Consumers.z;
            default -> 0;
        };
        return incrementValueGroup;
    }

    protected static int decrementGroup(Consumers.Group group) {
        int decrementValueGroup = switch (group) {
            case A -> --Consumers.a;
            case B -> --Consumers.b;
            case C -> --Consumers.c;
            case D -> --Consumers.d;
            case E -> --Consumers.e;
            case F -> --Consumers.f;
            case G -> --Consumers.g;
            case H -> --Consumers.h;
            case I -> --Consumers.i;
            case J -> --Consumers.j;
            case K -> --Consumers.k;
            case L -> --Consumers.l;
            case M -> --Consumers.m;
            case N -> --Consumers.n;
            case O -> --Consumers.o;
            case P -> --Consumers.p;
            case Q -> --Consumers.q;
            case R -> --Consumers.r;
            case S -> --Consumers.s;
            case T -> --Consumers.t;
            case U -> --Consumers.u;
            case V -> --Consumers.v;
            case W -> --Consumers.w;
            case X -> --Consumers.x;
            case Y -> --Consumers.y;
            case Z -> --Consumers.z;
            default -> 0;
        };
        return decrementValueGroup;
    }

    private static int incrementCountGroupH(Consumers.Group group) {
        mapGroups();
        Consumers.groupTitular groupT = A_H;
        var groupAndGroupTMapOptions = groupAndGroupTMap.entrySet();
        for (var g : groupAndGroupTMapOptions) {
            if (g.getKey().equals(group)) {
                groupT = g.getValue();
            }
        }
        int incrementValueGroupH = switch (groupT) {
            case A_H -> ++Consumers.aH;
            case B_H -> ++Consumers.bH;
            case C_H -> ++Consumers.cH;
            case D_H -> ++Consumers.dH;
            case E_H -> ++Consumers.eH;
            case F_H -> ++Consumers.fH;
            case G_H -> ++Consumers.gH;
            case H_H -> ++Consumers.hH;
            case I_H -> ++Consumers.iH;
            case J_H -> ++Consumers.jH;
            case K_H -> ++Consumers.kH;
            case L_H -> ++Consumers.lH;
            case M_H -> ++Consumers.mH;
            case N_H -> ++Consumers.nH;
            case O_H -> ++Consumers.oH;
            case P_H -> ++Consumers.pH;
            case Q_H -> ++Consumers.qH;
            case R_H -> ++Consumers.rH;
            case S_H -> ++Consumers.sH;
            case T_H -> ++Consumers.tH;
            case U_H -> ++Consumers.uH;
            case V_H -> ++Consumers.vH;
            case W_H -> ++Consumers.wH;
            case X_H -> ++Consumers.xH;
            case Y_H -> ++Consumers.yH;
            case Z_H -> ++Consumers.zH;
            default -> 0;
        };
        return incrementValueGroupH;
    }

    private static int decrementCountGroupH(Consumers.Group group) {
        mapGroups();
        Consumers.groupTitular groupT = A_H;
        var groupAndGroupTMapOptions = groupAndGroupTMap.entrySet();
        for (var g : groupAndGroupTMapOptions) {
            if (g.getKey().equals(group)) {
                groupT = g.getValue();
            }
        }

        int decrementValueGroupT = switch (groupT) {
            case A_H -> --Consumers.aH;
            case B_H -> --Consumers.bH;
            case C_H -> --Consumers.cH;
            case D_H -> --Consumers.dH;
            case E_H -> --Consumers.eH;
            case F_H -> --Consumers.fH;
            case G_H -> --Consumers.gH;
            case H_H -> --Consumers.hH;
            case I_H -> --Consumers.iH;
            case J_H -> --Consumers.jH;
            case K_H -> --Consumers.kH;
            case L_H -> --Consumers.lH;
            case M_H -> --Consumers.mH;
            case N_H -> --Consumers.nH;
            case O_H -> --Consumers.oH;
            case P_H -> --Consumers.pH;
            case Q_H -> --Consumers.qH;
            case R_H -> --Consumers.rH;
            case S_H -> --Consumers.sH;
            case T_H -> --Consumers.tH;
            case U_H -> --Consumers.uH;
            case V_H -> --Consumers.vH;
            case W_H -> --Consumers.wH;
            case X_H -> --Consumers.xH;
            case Y_H -> --Consumers.yH;
            case Z_H -> --Consumers.zH;
            default -> 0;
        };
        return decrementValueGroupT;
    }

    private static int returnNumberOfEnum(String group) {
        Consumers.Group groupEnumTransformed = Consumers.Group.valueOf(group.toUpperCase());
        return groupEnumTransformed.getGroupLimit();
    }

    private static int returnNumberOfEnumGroupH(Consumers.Group group) {
        int newLocalGrupHReturn = 0;
        Consumers.groupTitular localGroupH = A_H;
        var groupAndGroupTMapOptions = groupAndGroupTMap.entrySet();
        for (var g : groupAndGroupTMapOptions) {
            if (g.getKey() == group) {
                localGroupH = g.getValue();
                newLocalGrupHReturn = localGroupH.getGroupTitularLimit();
            }
        }
        IO.println(newLocalGrupHReturn);
        return newLocalGrupHReturn;
    }

    private static int groupAmount(Consumers.Group group) {
        int value = switch (group) {
            case A -> Consumers.a;
            case B -> Consumers.b;
            case C -> Consumers.c;
            case D -> Consumers.d;
            case E -> Consumers.e;
            case F -> Consumers.f;
            case G -> Consumers.g;
            case H -> Consumers.h;
            case I -> Consumers.i;
            case J -> Consumers.j;
            case K -> Consumers.k;
            case L -> Consumers.l;
            case M -> Consumers.m;
            case N -> Consumers.n;
            case O -> Consumers.o;
            case P -> Consumers.p;
            case Q -> Consumers.q;
            case R -> Consumers.r;
            case S -> Consumers.s;
            case T -> Consumers.t;
            case U -> Consumers.u;
            case V -> Consumers.v;
            case W -> Consumers.w;
            case X -> Consumers.x;
            case Y -> Consumers.y;
            case Z -> Consumers.z;
            default -> 0;
        };
        return value;
    }

    private static int groupAmountH(Consumers.Group group) {
        int numberOfGroupLocal = 0;
        Consumers.groupTitular groupT = A_H;
        var groupAndGroupTMapOptions = groupAndGroupTMap.entrySet();
        for (Map.Entry<Consumers.Group, Consumers.groupTitular> g : groupAndGroupTMapOptions) {
            if (g.getKey() == group) {
                groupT = g.getValue();
            }

        }
        numberOfGroupLocal = switch (groupT) {
            case A_H -> Consumers.aH;
            case B_H -> Consumers.bH;
            case C_H -> Consumers.cH;
            case D_H -> Consumers.dH;
            case E_H -> Consumers.eH;
            case F_H -> Consumers.fH;
            case G_H -> Consumers.gH;
            case H_H -> Consumers.hH;
            case I_H -> Consumers.iH;
            case J_H -> Consumers.jH;
            case K_H -> Consumers.kH;
            case L_H -> Consumers.lH;
            case M_H -> Consumers.mH;
            case N_H -> Consumers.nH;
            case O_H -> Consumers.oH;
            case P_H -> Consumers.pH;
            case Q_H -> Consumers.qH;
            case R_H -> Consumers.rH;
            case S_H -> Consumers.sH;
            case T_H -> Consumers.tH;
            case U_H -> Consumers.uH;
            case V_H -> Consumers.vH;
            case W_H -> Consumers.wH;
            case X_H -> Consumers.xH;
            case Y_H -> Consumers.yH;
            case Z_H -> Consumers.zH;
            default -> 0;
        };

        return numberOfGroupLocal;
    }

    private static boolean validateCreateConsumerIncremente(String consumerName, String phoneNumber, Consumers.Group groupType, String group, String consumerType) {

        incrementCountGroup(groupType);
        if (groupAmount(groupType) <= returnNumberOfEnum(group)) {
            ConsumerUtilities.consumersRegister(consumerName, phoneNumber, groupType, consumerType);
            return true;
        }

        decrementGroup(groupType);
        return false;
    }

    private static void mapGroups() {
        groupAndGroupTMap.putAll(Map.ofEntries(
                Map.entry(A, A_H),
                Map.entry(B, B_H),
                Map.entry(C, C_H),
                Map.entry(D, D_H),
                Map.entry(E, E_H),
                Map.entry(F, G_H),
                Map.entry(H, H_H),
                Map.entry(I, I_H),
                Map.entry(J, J_H),
                Map.entry(K, K_H),
                Map.entry(L, L_H),
                Map.entry(M, M_H),
                Map.entry(N, N_H),
                Map.entry(O, O_H),
                Map.entry(P, P_H),
                Map.entry(Q, Q_H),
                Map.entry(R, R_H),
                Map.entry(S, S_H),
                Map.entry(T, T_H),
                Map.entry(U, U_H),
                Map.entry(V, V_H),
                Map.entry(W, W_H),
                Map.entry(X, X_H),
                Map.entry(Y, Y_H),
                Map.entry(Z, Z_H)
        ));

    }
//TODO Parei Aqui!!
    private static boolean consumerNameValited(String consumerName, String group) {
        for (Consumers c : consumerList) {
            if (c.getConsumerName().equalsIgnoreCase(consumerName)) {
                IO.println("--------------------------------------------");
                IO.println("Nome do cliente: " + consumerName + ", já cadastrado anteriormente!");
                IO.println("--------------------------------------------");
                return true;
            }

        }
        IO.println("--------------------------------------------");
        IO.println("Ainda não existe um cliente com o nome: " + consumerName + ", e será cadastrado.");
        IO.println("--------------------------------------------");
        return false;
    }

    public static void showGroupLimits() {
        showGroupGapacity.putAll(Map.ofEntries(
                Map.entry(A, A.getGroupLimit()),
                Map.entry(B, B.getGroupLimit()),
                Map.entry(C, C.getGroupLimit()),
                Map.entry(D, D.getGroupLimit()),
                Map.entry(E, E.getGroupLimit()),
                Map.entry(F, F.getGroupLimit()),
                Map.entry(G, G.getGroupLimit()),
                Map.entry(H, H.getGroupLimit()),
                Map.entry(I, I.getGroupLimit()),
                Map.entry(J, J.getGroupLimit()),
                Map.entry(K, K.getGroupLimit()),
                Map.entry(L, L.getGroupLimit()),
                Map.entry(M, M.getGroupLimit()),
                Map.entry(N, N.getGroupLimit()),
                Map.entry(O, O.getGroupLimit()),
                Map.entry(P, P.getGroupLimit()),
                Map.entry(Q, Q.getGroupLimit()),
                Map.entry(R, R.getGroupLimit()),
                Map.entry(S, S.getGroupLimit()),
                Map.entry(T, T.getGroupLimit()),
                Map.entry(U, U.getGroupLimit()),
                Map.entry(V, V.getGroupLimit()),
                Map.entry(W, W.getGroupLimit()),
                Map.entry(X, X.getGroupLimit()),
                Map.entry(Y, Y.getGroupLimit()),
                Map.entry(Z, Z.getGroupLimit())

        ));

        showGroupUsed.put(A, Consumers.a);
        showGroupUsed.put(B, Consumers.b);
        showGroupUsed.put(C, Consumers.c);
        showGroupUsed.put(D, Consumers.d);
        showGroupUsed.put(E, Consumers.e);
        showGroupUsed.put(F, Consumers.f);
        showGroupUsed.put(G, Consumers.g);
        showGroupUsed.put(H, Consumers.h);
        showGroupUsed.put(I, Consumers.i);
        showGroupUsed.put(J, Consumers.j);
        showGroupUsed.put(K, Consumers.k);
        showGroupUsed.put(L, Consumers.l);
        showGroupUsed.put(M, Consumers.m);
        showGroupUsed.put(N, Consumers.n);
        showGroupUsed.put(O, Consumers.o);
        showGroupUsed.put(P, Consumers.p);
        showGroupUsed.put(Q, Consumers.q);
        showGroupUsed.put(R, Consumers.r);
        showGroupUsed.put(S, Consumers.s);
        showGroupUsed.put(T, Consumers.t);
        showGroupUsed.put(U, Consumers.u);
        showGroupUsed.put(V, Consumers.v);
        showGroupUsed.put(W, Consumers.w);
        showGroupUsed.put(X, Consumers.x);
        showGroupUsed.put(Y, Consumers.y);
        showGroupUsed.put(Z, Consumers.z);


        if (!showGroupGapacity.isEmpty() && !showGroupUsed.isEmpty()) {
            IO.println("Capacidade e Ocupação de Reservas");
            List<Map.Entry<Consumers.Group, Integer>> capacityList = new ArrayList<>(showGroupGapacity.entrySet());
            List<Map.Entry<Consumers.Group, Integer>> usedList = new ArrayList<>(showGroupUsed.entrySet());
            for (int i = 0; i < capacityList.size(); i++) {
                Map.Entry<Consumers.Group, Integer> sgco = capacityList.get(i);
                Map.Entry<Consumers.Group, Integer> sguo = usedList.get(i);
                IO.println(String.format("Grupo: %s | Capacidade: %d | Ocupante(s): %d", sgco.getKey(), sgco.getValue(), sguo.getValue()));
                for (int j = 0; j < consumerList.size(); j++) {
                    var consumersListOptions = consumerList.get(j);
                    if (consumersListOptions.getGroup().equals(sgco.getKey())) {
                        IO.println(consumersListOptions);
                    }
                }
                IO.println("------------------------------------------");

            }
        }
    }

    public static boolean findConsumer(int consumerId) {
        for (Consumers c : consumerList) {

            if (c.getConsumerId() == consumerId) {
                IO.println("-----------------------------------------------------------------------------------------");
                IO.println("Cliente encontrado:");
                IO.println(c);
                IO.println("-----------------------------------------------------------------------------------------");
                return true;
            }
        }
        IO.println("Dados do(a) cliente não encontardos");
        return false;
    }

    public static void deleteConsumer(int deleteType, int idC, String group, int consumerType) {
        Consumers.Group groupTransformed = Consumers.Group.valueOf(group);
        String targetType = mapTrandformeForNumber(consumerType);

        switch (deleteType) {

            case 1:
                boolean removed = consumerList.removeIf(c ->
                                c.getConsumerId() == idC &&
                                c.getGroup().equals(groupTransformed) &&
                                c.getConsumerType().equals(targetType)
                );

                if (removed) {
                    decrementGroup(groupTransformed);
                    decrementCountGroupH(groupTransformed);
                    IO.println("-------------------------------------------------------------------------------");
                    IO.println("Cliente ID: " + idC + ", deletado com sucesso(Case 1 / Só um cliente no grupo.)");
                    IO.println("-------------------------------------------------------------------------------");
                }
                break;

            case 2:
                boolean foundAndRemoved = false;
                for (int i = 0; i < consumerList.size(); i++) {
                    var c = consumerList.get(i);
                    if (c.getConsumerId() == idC && c.getGroup().equals(groupTransformed)) {
                        consumerList.remove(i);
                        decrementGroup(groupTransformed);

                        for (var co : consumerList) {
                            if (co.getGroup().equals(groupTransformed)) {
                               changeConsumerTypeForCompanion(co.getConsumerId(), group);
                                break;
                            }
                        }

                        foundAndRemoved =true;
                        IO.println("----------------------------------------------------------------------------------------------");
                        IO.println("Cliente ID: " + idC + ", deletado e tipo foi transferido(Case 2 / mais de 1 cliente no grupo.)");
                        IO.println("----------------------------------------------------------------------------------------------");
                        break;
                    }
                }
                break;

            default: IO.println("Tipo de delete inválido!");
        }

    }

    public static void removeAllConsumersOfTheGroup(String group) {
        if (!consumerList.isEmpty()) {
            boolean foundAndDeleted = false;
            int numberMultiplayerDecrement = 0;
            Consumers.Group groupTransformed = Consumers.Group.valueOf(group);

            List<Consumers> grouplistdeleted = new ArrayList<>();
            for (var c : consumerList) {
                if (c.getGroup().equals(groupTransformed)) {
                    grouplistdeleted.add(c);
                    numberMultiplayerDecrement = grouplistdeleted.size();
                }
            }

            foundAndDeleted = consumerList.removeIf(s -> s.getGroup().equals(groupTransformed));


            if (foundAndDeleted) {
                int start = 0;
                for (;start < numberMultiplayerDecrement; start++) {
                    decrementGroup(groupTransformed);
                }

                decrementCountGroupH(groupTransformed);
                IO.println("-----------------------------------------------------------------------");
                IO.println("Todos os clientes do grupo: " + group + ", foram deletados com sucesso.");
                IO.println("-----------------------------------------------------------------------");
            } else {
                IO.println("--------------------------------------------------------------------------------");
                IO.println("O grupo não foi encontrado, impossivel deletar os integrantes do grupo: " + group);
                IO.println("--------------------------------------------------------------------------------");
            }
        } else {
            IO.println("Lista vazia!");
        }
    }

    public static void changeConsumerTypeForCompanion(int IdC1, String group) {

        String holder = mapTrandformeForNumber(1);
        String companion = mapTrandformeForNumber(2);

       var groupTransformed = Consumers.Group.valueOf(group);


        for (var c : consumerList) {
            if (c.getGroup().equals(groupTransformed)) {
                if (c.getConsumerId() == IdC1) {
                    c.setConsumerType(holder);
                    IO.println("-------------------------------------------------------------------------------------");
                    IO.println("Novo titular definido: ID " + c.getConsumerId() + " | Cliente: " + c.getConsumerName());
                    IO.println("-------------------------------------------------------------------------------------");
                } else {
                    c.setConsumerType(companion);
                    IO.println("-------------------------------------------------------------------------------------");
                    IO.println("Membro definido como acompanhante: ID " + c.getConsumerId() + " | Cliente: " + c.getConsumerName());
                    IO.println("-------------------------------------------------------------------------------------");
                }

            }
        }

    }

    private static String mapTrandformeForNumber(int value) {
        Optional<String> keyString = Optional.empty();
        var groupAmountMapOption = groupAmountMAP.entrySet();
        ConsumerUtilities.groupAmountMAP.put("Titular", 1);
        ConsumerUtilities.groupAmountMAP.put("Acompanhante", 2);
        ConsumerUtilities.groupAmountMAP.put("Na mesa", 3);
        for (var mapTS: groupAmountMapOption) {
            if (mapTS.getValue() == value) {
                Optional<String> keyStringLocal = Optional.of(mapTS.getKey());
                keyString = keyStringLocal;
            }
        }
        return keyString.orElseGet(() -> "TIPO INVÁLIDO! 1-Titular / 2-Acompanhante (1 Titular por grupo!)");
    }

    private static String limitValited(int value, Consumers.Group group) {
        String localString = "";
        switch (value) {
            case 1:
                incrementCountGroupH(group);
                if (groupAmountH(group) >= returnNumberOfEnumGroupH(group)) {
                    localString = mapTrandformeForNumber(1);
                    mapTrandformeForNumber(1);
                } else {
                    decrementCountGroupH(group);
                    localString = mapTrandformeForNumber(3);
                    mapTrandformeForNumber(3);
                }
                break;

            case 2:
                localString = mapTrandformeForNumber(2);
               mapTrandformeForNumber(2);
               break;

            default: localString = mapTrandformeForNumber(5);
                mapTrandformeForNumber(5);
        }
       return localString;
    }

    public static void printConsumersForNames() {
        consumerList
                .stream()
                .sorted((c1, c2) -> c1.getConsumerName().compareTo(c2.getConsumerName()))
                .forEach(c -> IO.println(c));
    }

    public static void printConsumersForGroups() {
        consumerList
                .stream()
                .sorted((c1, c2) -> c1.getGroup().compareTo(c2.getGroup()))
                .forEach(c -> IO.println(c));
    }

    public static void changeConsumerTypeForInactiveOverNumberTable(int numberTable) {
        for (var c : consumerList) {
            if (c.getConsumerNumberTable() == numberTable) {

            }
        }
    }

    public static void creatrCostumerListLog() {

        File file = new File("ListOfCostumers");
        if (!file.exists()) {
            file.mkdir();
        }

        try (PrintWriter out = new PrintWriter(new FileWriter("ListOfCostumers/CList.txt", StandardCharsets.UTF_8))) {
            out.println("Lista de clientes cadastrados:");
            out.println();
            for (var c : consumerList) {
                out.println(c);
            }
        } catch (IOException e) {
        }


    }
}
