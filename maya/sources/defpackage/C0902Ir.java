package defpackage;

/* renamed from: Ir, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0902Ir extends HX2 {
    public final AbstractC4763iC0 b;

    public C0902Ir(AbstractC4763iC0 abstractC4763iC0) {
        this.b = abstractC4763iC0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0902Ir) && TX2.b(this.b, ((C0902Ir) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Shut(why=" + this.b + ")";
    }
}
