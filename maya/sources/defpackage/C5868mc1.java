package defpackage;

/* renamed from: mc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5868mc1 extends AbstractC6118nc1 {
    public final C3363cc1 a;
    public final boolean b;

    public C5868mc1(C3363cc1 c3363cc1, boolean z) {
        this.a = c3363cc1;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5868mc1)) {
            return false;
        }
        C5868mc1 c5868mc1 = (C5868mc1) obj;
        return TX2.b(this.a, c5868mc1.a) && this.b == c5868mc1.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Lost(ev=" + this.a + ", started=" + this.b + ")";
    }
}
