package defpackage;

/* loaded from: classes.dex */
public final class W implements Runnable {
    public final Z N;
    public final InterfaceFutureC8790yJ0 O;

    public W(Z z, InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0) {
        this.N = z;
        this.O = interfaceFutureC8790yJ0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.N.N != this) {
            return;
        }
        if (Z.S.c(this.N, this, Z.f(this.O))) {
            Z.c(this.N);
        }
    }
}
