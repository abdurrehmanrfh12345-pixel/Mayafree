package defpackage;

/* renamed from: rr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7175rr extends AbstractC7675tr {
    public final boolean a;

    public C7175rr(boolean z) {
        this.a = z;
    }

    public final boolean a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7175rr) && this.a == ((C7175rr) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return YK1.c(new StringBuilder("Retry(hop="), this.a, ")");
    }
}
