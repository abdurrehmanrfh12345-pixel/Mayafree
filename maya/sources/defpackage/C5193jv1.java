package defpackage;

/* renamed from: jv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5193jv1 implements InterfaceC5444kv1 {
    public final int a;
    public final long b;

    public C5193jv1(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5193jv1)) {
            return false;
        }
        C5193jv1 c5193jv1 = (C5193jv1) obj;
        return this.a == c5193jv1.a && this.b == c5193jv1.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Wrong(freeLeft=" + this.a + ", waitMs=" + this.b + ")";
    }
}
