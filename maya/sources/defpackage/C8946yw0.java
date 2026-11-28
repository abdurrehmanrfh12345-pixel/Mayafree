package defpackage;

/* renamed from: yw0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8946yw0 {
    public final int a;
    public final Object b;

    public C8946yw0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8946yw0)) {
            return false;
        }
        C8946yw0 c8946yw0 = (C8946yw0) obj;
        return this.a == c8946yw0.a && TX2.b(this.b, c8946yw0.b);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.a) * 31;
        Object obj = this.b;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.a + ", value=" + this.b + ')';
    }
}
