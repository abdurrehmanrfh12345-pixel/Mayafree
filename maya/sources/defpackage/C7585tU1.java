package defpackage;

/* renamed from: tU1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7585tU1 implements InterfaceC8222w20 {
    public final int a;
    public final int b;

    public C7585tU1(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.InterfaceC8222w20
    public final void a(C20 c20) {
        int l = BU2.l(this.a, 0, ((C7866uc0) c20.f).e());
        int l2 = BU2.l(this.b, 0, ((C7866uc0) c20.f).e());
        if (l < l2) {
            c20.f(l, l2);
        } else {
            c20.f(l2, l);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7585tU1)) {
            return false;
        }
        C7585tU1 c7585tU1 = (C7585tU1) obj;
        return this.a == c7585tU1.a && this.b == c7585tU1.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetSelectionCommand(start=");
        sb.append(this.a);
        sb.append(", end=");
        return AbstractC5894mj.l(sb, this.b, ')');
    }
}
