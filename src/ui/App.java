package ui;

import exception.*;
// import model.*;
import service.*;
import java.math.BigDecimal;
import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        int option;
        Scanner sc = new Scanner(System.in);
        CajeroService service = new CajeroService();

        do {
            System.out.println("----SISTEMA CAJERO AUTOMATICO----");
            System.out.println("1. Crear cuenta");
            System.out.println("2. Buscar cuenta");
            System.out.println("3. Depositar");
            System.out.println("4. Extraer");
            System.out.println("5. Transferir");
            System.out.println("6. Consultar saldo");
            System.out.println("7. Historial de movimientos.");
            System.out.println("Opcion: ");
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    System.out.println("Ingrese numero de cuenta: ");
                    String numCuenta = sc.nextLine();
                    System.out.println("Ingrese nombre del titular: ");
                    String titular = sc.nextLine();

                    service.crearCuenta(numCuenta, titular);
                    break;
                case 2:
                    System.out.println("Ingrese numero de cuenta a buscar: ");
                    numCuenta = sc.nextLine();

                    service.buscarCuenta(numCuenta);
                    break;
                case 3:
                    try {
                        System.out.println("Ingrese su numero de cuenta: ");
                        numCuenta = sc.nextLine();
                        System.out.println("Ingrese el monto a depositar: ");
                        BigDecimal monto = sc.nextBigDecimal();
                        sc.nextLine();

                        service.depositar(service.buscarCuenta(numCuenta), monto);
                    } 
                    catch (CuentaInactivaException e) {
                        System.out.println(e.getMessage());
                    } 
                    catch(NullPointerException e) {
                        System.out.println("Error | Cuenta inexistente. Transaccion invalida.");
                    } 
                    catch(InputMismatchException e) {
                        System.out.println("Error | Datos invalidos.");
                        sc.nextLine(); // Limpieza del buffer para prevenir errores en el menu.
                    }
                case 4:
                    try {
                        System.out.println("Ingrese su numero de cuenta: ");
                        numCuenta = sc.nextLine();
                        System.out.println("Ingrese el monto a depositar: ");
                        BigDecimal monto = sc.nextBigDecimal();
                        sc.nextLine();

                        service.extraer(service.buscarCuenta(numCuenta), monto);
                    } 
                    catch (CuentaInactivaException e) {
                        System.out.println(e.getMessage());
                    }
                    catch (LimiteExtraccionExcedidoException e) {
                        System.out.println(e.getMessage());
                    }
                    catch (SaldoInsuficienteException e) {
                        System.out.println(e.getMessage());
                    }
                    catch (NullPointerException e) {
                        System.out.println("Error | Cuenta inexistente. Transaccion invalida.");
                    }
                    catch(InputMismatchException e) {
                        System.out.println("Error | Datos invalidos.");
                        sc.nextLine();
                    }
                    break;
                case 5:
                    try {
                        String cuentaOrigen, cuentaDestino = null;

                        System.out.println("Ingrese el numero de cuenta de origen: ");
                        cuentaOrigen = sc.nextLine();
                        System.out.println("Ingrese el numero de cuenta de destino: ");
                        cuentaDestino = sc.nextLine();
                        System.out.println("Ingrese el monto a transferir: ");
                        BigDecimal monto = sc.nextBigDecimal();
                        sc.nextLine();

                        service.transferir(service.buscarCuenta(cuentaOrigen), service.buscarCuenta(cuentaDestino), monto);
                    } 
                    catch(CuentaInactivaException e) {
                        System.out.println(e.getMessage());
                    }
                    catch(SaldoInsuficienteException e) {
                        System.out.println(e.getMessage());
                    }
                    catch(NullPointerException e) {
                        System.out.println("Error | Cuenta inexistente. Transaccion invalida.");
                    }
                    catch(InputMismatchException e) {
                        System.out.println("Error | Datos invalidos.");
                        sc.nextLine();
                    }
                    break;
                case 6:
                    try {
                        System.out.println("Ingrese el numero de cuenta: ");
                        numCuenta = sc.nextLine();

                        service.consultarSaldo(service.buscarCuenta(numCuenta));
                    } catch (NullPointerException e) {
                        System.out.println("Error | Cuenta inexistente. Transaccion invalida.");
                    }
                    break;
                case 7:
                        try {
                            System.out.println("Ingrese el numero de cuenta: ");
                            numCuenta = sc.nextLine();

                            service.historialMovimimentos(service.buscarCuenta(numCuenta));
                        } 
                        catch (NullPointerException e) {
                            System.out.println("Error | Cuenta inexistente. Transaccion invalida.");
                        }
                default:
                    break;
            }
        } while (option != 0);

        sc.close();
    }
}
