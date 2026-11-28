package defpackage;

/* renamed from: rU1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7085rU1 implements InterfaceC8222w20 {
    public final int a;
    public final int b;

    public C7085rU1(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.InterfaceC8222w20
    public final void a(C20 c20) {
        if (c20.d != -1) {
            c20.d = -1;
            c20.e = -1;
        }
        C7866uc0 c7866uc0 = (C7866uc0) c20.f;
        int l = BU2.l(this.a, 0, c7866uc0.e());
        int l2 = BU2.l(this.b, 0, c7866uc0.e());
        if (l != l2) {
            if (l < l2) {
                c20.e(l, l2);
            } else {
                c20.e(l2, l);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7085rU1)) {
            return false;
        }
        C7085rU1 c7085rU1 = (C7085rU1) obj;
        return this.a == c7085rU1.a && this.b == c7085rU1.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingRegionCommand(start=");
        sb.append(this.a);
        sb.append(", end=");
        return AbstractC5894mj.l(sb, this.b, ')');
    }
}
