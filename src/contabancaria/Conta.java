package contabancaria;

public class Conta {

    private double saldo;
    private double limiteChequeEspecial;
    private double valorUsadoChequeEspecial;

    public Conta(double saldo){
        this.saldo = saldo;
        this.limiteChequeEspecial = calcularChequeEspecial();
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    public void setLimiteChequeEspecial(double limiteChequeEspecial) {
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    public double getValorUsadoChequeEspecial() {
        return valorUsadoChequeEspecial;
    }

    public void setValorUsadoChequeEspecial(double valorUsadoChequeEspecial) {
        this.valorUsadoChequeEspecial = valorUsadoChequeEspecial;
    }

    public double consultarSaldo() {
        return saldo;
    }
    public double calcularChequeEspecial() {
        if (saldo > 500) {
            return saldo / 2;
        }else  {
            return 50;
        }
    }
    public void depositar(double valor) {
        if (valorUsadoChequeEspecial > 0){
            double dividaTotal = valorUsadoChequeEspecial + (valorUsadoChequeEspecial * 0.2);
            if (dividaTotal <= valor) {
                saldo += (valor - dividaTotal);
                valorUsadoChequeEspecial = 0;
            }else  {
                valorUsadoChequeEspecial = dividaTotal- valor;
            }
        }else{
            saldo += valor;
        }

    }

    public void sacar(double valor) {
        if (valor > saldo) {
            double faltaNesteSaque = valor - saldo;
            if (faltaNesteSaque <= limiteChequeEspecial) {
                limiteChequeEspecial -= faltaNesteSaque;
                valorUsadoChequeEspecial += faltaNesteSaque;
                saldo = 0;

            }else {
                return;
            }

        } else {
            saldo -= valor;
        }
    }
    public void pagarBoleto(double valor) {
        sacar(valor);
    }

    public boolean verificarUsoChequeEspecial() {
        return valorUsadoChequeEspecial > 0;
    };
}

