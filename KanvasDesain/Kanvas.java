// Composite paling atas (root)
public class Kanvas extends Grup {
    public Kanvas(String nama) { super(nama); }

    @Override
    protected boolean bolehPunyaInduk() { return false; }
}
