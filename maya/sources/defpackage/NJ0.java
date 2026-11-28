package defpackage;

/* loaded from: classes.dex */
public final class NJ0 {
    public final InterfaceC4139fi1 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ OJ0 d;

    public NJ0(OJ0 oj0, InterfaceC4139fi1 interfaceC4139fi1) {
        this.d = oj0;
        this.a = interfaceC4139fi1;
    }

    public final void a(boolean z) {
        if (z == this.b) {
            return;
        }
        this.b = z;
        int i = z ? 1 : -1;
        OJ0 oj0 = this.d;
        int i2 = oj0.c;
        oj0.c = i + i2;
        if (!oj0.d) {
            oj0.d = true;
            while (true) {
                try {
                    int i3 = oj0.c;
                    if (i2 == i3) {
                        break;
                    }
                    boolean z2 = i2 == 0 && i3 > 0;
                    boolean z3 = i2 > 0 && i3 == 0;
                    if (z2) {
                        oj0.e();
                    } else if (z3) {
                        oj0.f();
                    }
                    i2 = i3;
                } catch (Throwable th) {
                    oj0.d = false;
                    throw th;
                }
            }
            oj0.d = false;
        }
        if (this.b) {
            oj0.b(this);
        }
    }
}
