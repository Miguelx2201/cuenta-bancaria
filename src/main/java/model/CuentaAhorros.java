package model;

public class CuentaAhorros extends Cuenta {
    private boolean isActiva;

    public CuentaAhorros(double saldo, double tasaAnual) {
        super(saldo, tasaAnual);
        isActiva = saldo >= 10000;
    }

    public boolean isActiva() {
        return isActiva;
    }

    public void setActiva(boolean activa) {
        isActiva = activa;
    }
    @Override
    public String toString() {
        int numTransacciones = numConsignaciones + numRetiros;
        return  "\nCuenta" +
                "\nEstado:"+(isActiva? "Activa" : "Inactiva") +
                "\nSaldo:" + saldo +
                "\nNumero de transacciones:" + numTransacciones +
                "\nComision mensual:" + comisionMensual +
                "\n";
    }
    @Override
    public String consignar(double monto) {
        if(!isActiva) return "Su cuenta esta inactiva";
        return super.consignar(monto);
    }

    @Override
    public String retirar(double monto) {
        String resultado;
        if(!isActiva) return "Su cuenta esta inactiva";
        resultado = super.retirar(monto);
        isActiva = saldo >= 10000;
        return resultado;
    }

    @Override
    public String calcularExtractoMensual() {
        if(!isActiva) return "Su cuenta esta inactiva";
        if(numRetiros > 4){
            double comisionTransacciones = (1000*(numRetiros-4));
            saldo -= (comisionMensual+ comisionTransacciones);
        } else saldo -= comisionMensual;
        double interes = calcularInteresMensual();
        saldo += interes;
        return "Su nuevo saldo es "+saldo+", el interes mensual agregado a su cuenta fue de "+interes;
    }
}
