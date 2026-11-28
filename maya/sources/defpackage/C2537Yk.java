package defpackage;

/* renamed from: Yk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2537Yk extends PG {
    public final OG a = OG.N;
    public final K9 b;

    public C2537Yk(C0978Jk c0978Jk) {
        this.b = c0978Jk;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PG)) {
            return false;
        }
        PG pg = (PG) obj;
        OG og = this.a;
        if (og != null ? og.equals(((C2537Yk) pg).a) : ((C2537Yk) pg).a == null) {
            K9 k9 = this.b;
            if (k9 == null) {
                if (((C2537Yk) pg).b == null) {
                    return true;
                }
            } else if (k9.equals(((C2537Yk) pg).b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        OG og = this.a;
        int hashCode = ((og == null ? 0 : og.hashCode()) ^ 1000003) * 1000003;
        K9 k9 = this.b;
        return (k9 != null ? k9.hashCode() : 0) ^ hashCode;
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.a + ", androidClientInfo=" + this.b + "}";
    }
}
