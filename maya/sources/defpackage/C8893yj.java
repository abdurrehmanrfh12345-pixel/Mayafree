package defpackage;

/* renamed from: yj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8893yj {
    public boolean a;
    public boolean b;

    public C8893yj(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public C8893yj(C6522pE1 c6522pE1, int i) {
        switch (i) {
            case 3:
                this.b = false;
                this.a = c6522pE1.b(AbstractC9143zj.class) != null;
                return;
            default:
                this.a = c6522pE1.a(C4433gt0.class);
                this.b = MX.a.b(JT.class) != null;
                return;
        }
    }
}
