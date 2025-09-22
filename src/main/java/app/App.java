package app;

import model.Cuenta;
import model.CuentaAhorros;

public class App {
    public static void main(String[] args) {
        Cuenta cuentaAhorros = new CuentaAhorros(0, 0.12);
        System.out.println(cuentaAhorros.consignar(40000));
        System.out.println(cuentaAhorros.retirar(10000));
        System.out.println(cuentaAhorros.calcularExtractoMensual());
        System.out.println(cuentaAhorros);

        Cuenta cuentaAhorros1 = new CuentaAhorros(20000, 0.12);
        System.out.println(cuentaAhorros1.consignar(40000));
        System.out.println(cuentaAhorros1.retirar(10000));
        System.out.println(cuentaAhorros1.calcularExtractoMensual());
        System.out.println(cuentaAhorros1);
    }
}
