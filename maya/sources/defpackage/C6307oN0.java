package defpackage;

/* renamed from: oN0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6307oN0 extends AbstractC4716i03 {
    public final int a;

    public C6307oN0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6307oN0) && this.a == ((C6307oN0) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        return "Rules(why=" + IB0.p(this.a) + ")";
    }
}
