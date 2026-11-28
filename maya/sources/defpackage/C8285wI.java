package defpackage;

/* renamed from: wI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8285wI implements AI {
    public final C8035vI a;
    public final int b;

    public C8285wI(C8035vI c8035vI, int i) {
        this.a = c8035vI;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8285wI)) {
            return false;
        }
        C8285wI c8285wI = (C8285wI) obj;
        return TX2.b(this.a, c8285wI.a) && this.b == c8285wI.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Continue(pending=" + this.a + ", gained=" + this.b + ")";
    }
}
