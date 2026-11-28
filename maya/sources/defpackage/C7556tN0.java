package defpackage;

/* renamed from: tN0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7556tN0 extends AbstractC7806uN0 {
    public final int a;

    public C7556tN0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7556tN0) && this.a == ((C7556tN0) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        return "Refused(why=" + IB0.p(this.a) + ")";
    }
}
