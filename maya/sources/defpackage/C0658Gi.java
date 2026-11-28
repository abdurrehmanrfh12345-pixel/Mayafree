package defpackage;

/* renamed from: Gi, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0658Gi {
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0658Gi) {
            return TX2.b(this.a, ((C0658Gi) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "AsyncTypefaceResult(result=" + this.a + ')';
    }
}
