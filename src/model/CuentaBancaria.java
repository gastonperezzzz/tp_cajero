package model;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

import java.math.BigDecimal;

public class CuentaBancaria {
    private final String numeroCuenta;
    private BigDecimal saldo;
    private String titular;
    private boolean activa;
    private List<String> historialTransacciones;

    public CuentaBancaria(String numeroCuenta, BigDecimal saldo, String titular, boolean activa) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
        this.activa = activa;
        this.historialTransacciones = new ArrayList<>();
    }

    // Getters
    public String getNumeroCuenta() {
        return numeroCuenta;
    }
    public BigDecimal getSaldo() {
        return saldo;
    }
    public String getTitular() {
        return titular;
    }
    public boolean getActiva() {
        return activa;
    }
    public List<String> getHistorialtransacciones() {
        return historialTransacciones;
    }

    // Setters
    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }
    public void setTitular(String titular) {
        this.titular = titular;
    }
    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    @Override
    public String toString() {
        return "numeroCuenta=" + numeroCuenta + ", saldo=" + saldo + ", titular=" + titular + ", activa=" + activa + "historialTransacciones=" + historialTransacciones;
    }

    public class Transaccion {
        public enum Tipo {DEPOSITO, EXTRACCION, TRANSFERENCIA, CONSULTA};
        private Tipo tipo;
        private double monto;
        private LocalDateTime fechaHora;
        private String descripcion;

        public Transaccion(Tipo tipo, double monto, LocalDateTime fechaHora, String descripcion) {
            this.tipo = tipo;
            this.monto = monto;
            this.fechaHora = fechaHora;
            this.descripcion = descripcion;
        }

        // Getters
        public Tipo getTipo() {
            return tipo;
        }
        public double getMonto() {
            return monto;
        }
        public LocalDateTime getFechaHora() {
            return fechaHora;
        }
        public String getDescripcion() {
            return descripcion;
        }

        // Setters
        public void setTipo(Tipo tipo) {
            this.tipo = tipo;
        }
        public void setMonto(double monto) {
            this.monto = monto;
        }
        public void setFechaHora(LocalDateTime fechaHora) {
            this.fechaHora = fechaHora;
        }
        public void setDescripcion(String descripcion) {
            this.descripcion = descripcion;
        }

        @Override
        public String toString() {
            return "tipo=" + tipo + ", monto=" + monto + ", fechaHora=" + fechaHora + ", descripcion=" + descripcion;
        }
    }
}
