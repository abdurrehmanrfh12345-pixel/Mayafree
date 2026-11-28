package defpackage;

/* renamed from: vS, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8075vS extends AbstractC8325wS {
    public final long a;

    public C8075vS(long j) {
        this.a = j;
        if (!HO2.f(j)) {
            throw new IllegalStateException("ContextMenuState.Status should never be open with an unspecified offset. Use ContextMenuState.Status.Closed instead.".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8075vS)) {
            return false;
        }
        return C7891ui1.c(this.a, ((C8075vS) obj).a);
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "Open(offset=" + ((Object) C7891ui1.k(this.a)) + ')';
    }
}
