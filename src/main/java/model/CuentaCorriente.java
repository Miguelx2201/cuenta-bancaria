package model;

public class CuentaCorriente extends Cuenta{
    private double sobregiro;

    public CuentaCorriente(double saldo, double tasaAnual) {
        super(saldo, tasaAnual);
        this.sobregiro = 0;
    }

    public double getSobregiro() {
        return sobregiro;
    }

    public void setSobregiro(double sobregiro) {
        this.sobregiro = sobregiro;
    }

    public String toString() {
        int numTransacciones = numConsignaciones + numRetiros;
        return  "\nCuenta" +
                "\nSaldo:" + saldo +
                "\nNumero de transacciones:" + numTransacciones +
                "\nComision mensual:" + comisionMensual +
                "\nSobregiro:"+sobregiro +
                "\n";
    }

    @Override
    public String retirar(double monto) {
        if(monto >= saldo) {
            saldo = 0;
            sobregiro = Math.abs(saldo-monto);
        }   else    saldo -= monto;
        return "Su nuevo saldo es "+saldo;
    }
    @Override
    public String consignar(double monto) {
        if(sobregiro != 0) {
            if(monto > sobregiro) {
                super.consignar(monto-sobregiro);
                sobregiro = 0;
                return "Su nuevo saldo es "+saldo;
            } else if (monto == sobregiro) {
                sobregiro = 0;
                return "Su sobregiro es "+sobregiro+" y su saldo ahora es "+saldo;
            } else {
                sobregiro -= monto;
                return "Su nuevo sobregiro es "+sobregiro;
            }
        } else {
            super.consignar(monto);
            return "Su nuevo saldo es "+saldo;
        }
    }
}
