package defpackage;

/* renamed from: dr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3674dr2 extends AbstractC3925er2 {
    public final int a;

    public C3674dr2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3674dr2) && this.a == ((C3674dr2) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        return "Unreachable(cause=" + AbstractC2628Zg2.u(this.a) + ")";
    }
}
