package defpackage;

/* renamed from: zv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9193zv1 implements InterfaceC2659Zo1 {
    public final J61 N;
    public final AbstractC8052vM0 O;

    public C9193zv1(J61 j61, AbstractC8052vM0 abstractC8052vM0) {
        this.N = j61;
        this.O = abstractC8052vM0;
    }

    @Override // defpackage.InterfaceC2659Zo1
    public final boolean C() {
        return this.O.F0().I();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9193zv1)) {
            return false;
        }
        C9193zv1 c9193zv1 = (C9193zv1) obj;
        return TX2.b(this.N, c9193zv1.N) && TX2.b(this.O, c9193zv1.O);
    }

    public final int hashCode() {
        return this.O.hashCode() + (this.N.hashCode() * 31);
    }

    public final String toString() {
        return "PlaceableResult(result=" + this.N + ", placeable=" + this.O + ')';
    }
}
