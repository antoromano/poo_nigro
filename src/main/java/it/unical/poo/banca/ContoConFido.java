package poo.banca;

import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

public class ContoConFido extends ContoBancario {
    private double fido = 1000;
    private double scoperto = 0;

    public ContoConFido() {
    }

    public ContoConFido(String numero) {
        super(numero);
    }

    public ContoConFido(String numero, double bilancio) {
        super(numero, bilancio);
    }

    public ContoConFido(String numero, double bilancio, double fido) {
        super(numero, bilancio);
        this.fido = fido;
    }

    public void readExternal(ObjectInput in) throws IOException {
        super.readExternal(in); // ripristino dati super classe
        fido = in.readDouble();
        scoperto = in.readDouble();
    }

    public void writeExternal(ObjectOutput out) throws IOException {
        super.writeExternal(out);
        out.writeDouble(fido);
        out.writeDouble(scoperto);
    }

}
