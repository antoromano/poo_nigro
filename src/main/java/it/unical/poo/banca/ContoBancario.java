package poo.banca;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

public class ContoBancario implements Externalizable {
    private String numero;
    protected double bilancio = 0;

    public ContoBancario() {
    } // per esteralizzazione

    public ContoBancario(String numero) {
        this.numero = numero;
    }

    public ContoBancario(String numero, double bilancio) {
        this.numero = numero;
        this.bilancio = bilancio;
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException {
        numero = in.readUTF();
        bilancio = in.readDouble();
    }

    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeUTF(numero);
        out.writeDouble(bilancio);
    }

}
