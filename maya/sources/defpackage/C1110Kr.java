package defpackage;

/* renamed from: Kr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1110Kr extends IX2 {
    public final AbstractC4763iC0 b;

    public C1110Kr(AbstractC4763iC0 abstractC4763iC0) {
        this.b = abstractC4763iC0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1110Kr) && TX2.b(this.b, ((C1110Kr) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Locked(why=" + this.b + ")";
    }
}
