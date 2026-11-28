package defpackage;

/* renamed from: a40, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC2725a40 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C5731m40 O;

    public /* synthetic */ RunnableC2725a40(C5731m40 c5731m40, int i) {
        this.N = i;
        this.O = c5731m40;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                C5731m40 c5731m40 = this.O;
                OJ2.a(c5731m40.a(), new C4804iM1(c5731m40, 25), c5731m40.h);
                return;
            case 1:
                C5731m40 c5731m402 = this.O;
                c5731m402.h.execute(new RunnableC2725a40(c5731m402, 2));
                return;
            case 2:
                C5731m40 c5731m403 = this.O;
                if (c5731m403.u) {
                    c5731m403.v = null;
                    c5731m403.j();
                    c5731m403.u = false;
                    return;
                }
                return;
            case 3:
                C5731m40 c5731m404 = this.O;
                int C = AbstractC8195vw.C(c5731m404.C);
                if (C == 1) {
                    c5731m404.g();
                    return;
                } else {
                    if (C == 6 || C == 8) {
                        throw new IllegalStateException("Encoder is released");
                    }
                    return;
                }
            case 4:
                C5731m40 c5731m405 = this.O;
                switch (AbstractC8195vw.C(c5731m405.C)) {
                    case 0:
                    case 1:
                    case 2:
                    case 7:
                        c5731m405.f();
                        return;
                    case 3:
                    case 4:
                    case 5:
                        c5731m405.i(7);
                        return;
                    case 6:
                    case 8:
                        return;
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(AbstractC3830eU.s(c5731m405.C)));
                }
            default:
                C5731m40 c5731m406 = this.O;
                c5731m406.z = true;
                if (c5731m406.y) {
                    c5731m406.e.stop();
                    c5731m406.h();
                    return;
                }
                return;
        }
    }
}
