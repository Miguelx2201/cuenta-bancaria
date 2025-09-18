package model;

public abstract class Cuenta {
    protected double saldo;
    protected int numConsignaciones;
    protected int numRetiros;
    protected double tasaAnual;
    protected double comisionMensual;

    public Cuenta(double saldo, double tasaAnual) {
        this.saldo = saldo;
        this.numConsignaciones = 0;
        this.numRetiros = 0;
        this.tasaAnual = tasaAnual;
        this.comisionMensual = 0;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public int getNumConsignaciones() {
        return numConsignaciones;
    }

    public void setNumConsignaciones(int numConsignaciones) {
        this.numConsignaciones = numConsignaciones;
    }

    public int getNumRetiros() {
        return numRetiros;
    }

    public void setNumRetiros(int numRetiros) {
        this.numRetiros = numRetiros;
    }

    public double getTasaAnual() {
        return tasaAnual;
    }

    public void setTasaAnual(double tasaAnual) {
        this.tasaAnual = tasaAnual;
    }

    public double getComisionMensual() {
        return comisionMensual;
    }

    public void setComisionMensual(double comisionMensual) {
        this.comisionMensual = comisionMensual;
    }

    @Override
    public String toString() {
        return "\nCuenta" +
                "\nSaldo:" + saldo +
                "\nNumero de consignaciones:" + numConsignaciones +
                "\nNumero de retiros:" + numRetiros +
                "\nTasa anual:" + tasaAnual +
                "\nComision mensual:" + comisionMensual +
                "\n";
    }

    public String consignar(double monto) {
        numConsignaciones++;
        saldo += monto;
        return "Su nuevo saldo es "+saldo;
    }
    public String retirar(double monto) {
        if(monto > this.saldo) return "Saldo insuficiente";
        saldo -= monto;
        numRetiros++;
        return "Su nuevo saldo es "+saldo;
    }
    public double calcularInteresMensual() {
        double tasaMensual = tasaAnual/12;
        double interesMensual = saldo*tasaMensual;
        return interesMensual;
    }
    public String calcularExtractoMensual() {
        saldo -= comisionMensual;
        double interes = calcularInteresMensual();
        return "Su nuevo saldo es "+saldo+", el interes mensual de su cuenta fue "+interes;
    }

}
