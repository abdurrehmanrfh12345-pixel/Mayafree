package defpackage;

/* renamed from: tJ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7541tJ1 extends FX2 {
    public final int a;
    public final String b;

    public C7541tJ1(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7541tJ1)) {
            return false;
        }
        C7541tJ1 c7541tJ1 = (C7541tJ1) obj;
        return this.a == c7541tJ1.a && TX2.b(this.b, c7541tJ1.b);
    }

    public final int hashCode() {
        int C = AbstractC8195vw.C(this.a) * 31;
        String str = this.b;
        return C + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ask(reason=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "NAMED_UNREACHABLE" : "HINT_STALE" : "NO_TARGET");
        sb.append(", named=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
