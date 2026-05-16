package service;

import model.CuentaBancaria;
// import model.CuentaBancaria.Transaccion;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import exception.*;
import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Set;
import util.FormatUtil;
// import java.util.List;
// import java.util.ArrayList

public class CajeroService {
    private Set<CuentaBancaria> cuentasBancarias;
    
    public CajeroService() {
        this.cuentasBancarias = new HashSet<>();
        // this.movimientos = new ArrayList<>();
    }

    // Funcionalidades principales.
        // DEPOSITO
    public void depositar(CuentaBancaria cuentaBancaria, BigDecimal monto) throws CuentaInactivaException, NullPointerException, InputMismatchException {
        if(cuentaBancaria.getActiva() == false) {
            throw new CuentaInactivaException("Error | Cuenta inactiva. No se pudo realizar la operacion.");
        }
        else if(monto.signum() < 0) {
            System.out.println("Error: el monto ingresado es invalido.");
        }
        else {
            System.out.println("Saldo actualizado de [" + cuentaBancaria.getSaldo() + "] a [" + cuentaBancaria.getSaldo().add(monto) + "]");
            cuentaBancaria.setSaldo(cuentaBancaria.getSaldo().add(monto));
            
        }
    }
        // EXTRACCION
    public void extraer(CuentaBancaria cuentaBancaria, BigDecimal monto) throws CuentaInactivaException, LimiteExtraccionExcedidoException, SaldoInsuficienteException, NullPointerException, InputMismatchException {
        if(cuentaBancaria.getActiva() == false) {
            throw new CuentaInactivaException("Error | Cuenta inactiva. No se pudo realizar la operacion");
        }
        else if(cuentaBancaria.getSaldo().compareTo(monto) < 0) {
            throw new SaldoInsuficienteException("Error | El monto de extraccion es mayor que el saldo disponible.");
        }
        else if(monto.compareTo(BigDecimal.valueOf(10000)) > 0) {
            throw new LimiteExtraccionExcedidoException("Error | Limite de extraccion excedido [$10.000]");
        }
        else {
            System.out.println("Extraccion exitosa.");
            cuentaBancaria.setSaldo(cuentaBancaria.getSaldo().subtract(monto));
            registrarTransaccion(cuentaBancaria, CuentaBancaria.Transaccion.Tipo.EXTRACCION, monto);
        }
    } 
        // TRANSFERENCIA
    public void transferir(CuentaBancaria cuentaOrigen, CuentaBancaria cuentaDestino, BigDecimal monto) throws CuentaInactivaException, SaldoInsuficienteException, NullPointerException, InputMismatchException {
        if(cuentaOrigen.getActiva() == false | cuentaDestino.getActiva() == false) {
            throw new CuentaInactivaException("Error | No se puede transferir desde/hacia una cuenta inactiva.");
        }
        if(cuentaOrigen.getSaldo().compareTo(monto) < 0) {
            throw new SaldoInsuficienteException("Error de transferencia | Monto excede saldo disponible.");
        }
        else {
            cuentaOrigen.setSaldo(cuentaOrigen.getSaldo().subtract(monto));
            cuentaDestino.setSaldo(cuentaDestino.getSaldo().add(monto));
            registrarTransaccion(cuentaOrigen, CuentaBancaria.Transaccion.Tipo.TRANSFERENCIA, monto);
            registrarTransaccion(cuentaDestino, CuentaBancaria.Transaccion.Tipo.TRANSFERENCIA, monto);
            System.out.println("Transferencia exitosa.");
        }
    }
        // CONSULTAR SALDO
    public BigDecimal consultarSaldo(CuentaBancaria cuentaBancaria) throws NullPointerException {
        registrarTransaccion(cuentaBancaria, CuentaBancaria.Transaccion.Tipo.CONSULTA, cuentaBancaria.getSaldo());
        return cuentaBancaria.getSaldo();
    }
        // CONSULTAR HISTORIAL DE MOVIMIENTOS
    public void historialMovimimentos(CuentaBancaria cuentaBancaria) throws NullPointerException {
        if(cuentaBancaria.getHistorialtransacciones().isEmpty()) {
            System.out.println("No se han registrado transacciones.");
        }
        else {
            for (String s : cuentaBancaria.getHistorialtransacciones()) {
                System.out.println(s);
            }
        }
    }

    // Funcionalidades secundarias.
        // Creacion de una cuenta
    public void crearCuenta(String numCuenta, String titular) {
        if(buscarCuenta(numCuenta) != null) {
            System.out.println("Error | Ya existe una cuenta con numero de cuenta identica.");
        }
        else {
            cuentasBancarias.add(new CuentaBancaria(numCuenta, BigDecimal.valueOf(0), titular, true));
            System.out.println("Cuenta registrada correctamente");
        }
    }
        // Busqueda de cuentas por medio de id
    public CuentaBancaria buscarCuenta(String numCuenta) {
        for(CuentaBancaria cuenta : cuentasBancarias) {
            if(cuenta.getNumeroCuenta().contains(numCuenta)) {
                System.out.println("Cuenta [" + numCuenta + "] | " + "Titular: " + cuenta.getTitular());
                return cuenta;
            }
        }
        return null;
    }
        // Listar cuentas bancarias existentes
    public void listarCuentas() {
        if(cuentasBancarias.isEmpty()) {
            System.out.println("No hay cuentas registradas.");
        }
        else {
            for(CuentaBancaria c : cuentasBancarias) {
                System.out.println(c);
            }
        }
    }
        // Metodo para registrar transacciones mas facilmente
    public void registrarTransaccion(CuentaBancaria cuenta, CuentaBancaria.Transaccion.Tipo tipo, BigDecimal monto) {
        StringBuilder log = new StringBuilder();
        LocalDateTime now = LocalDateTime.now();
        String fechaFormateada = FormatUtil.formatearFecha(now);

        log.append("[").append(fechaFormateada).append("]");
        log.append(tipo).append(": ").append(monto);
        log.append("| Saldo: ").append(cuenta.getSaldo());
    
        cuenta.getHistorialtransacciones().add(log.toString());
    }
}
