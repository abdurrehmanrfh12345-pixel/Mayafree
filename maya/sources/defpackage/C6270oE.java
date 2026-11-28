package defpackage;

/* renamed from: oE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6270oE extends AbstractC9106zZ2 {
    public final int a;

    public C6270oE(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6270oE) && this.a == ((C6270oE) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        return "Rules(why=" + AbstractC6454oy.q(this.a) + ")";
    }
}
