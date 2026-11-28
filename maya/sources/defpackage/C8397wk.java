package defpackage;

/* renamed from: wk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8397wk {
    public final DU2 a;
    public final EnumC7647tk b;
    public final long c;

    public C8397wk(DU2 du2, EnumC7647tk enumC7647tk, long j) {
        this.a = du2;
        this.b = enumC7647tk;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8397wk)) {
            return false;
        }
        C8397wk c8397wk = (C8397wk) obj;
        return TX2.b(this.a, c8397wk.a) && this.b == c8397wk.b && this.c == c8397wk.c;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        EnumC7647tk enumC7647tk = this.b;
        return Long.hashCode(this.c) + ((hashCode + (enumC7647tk == null ? 0 : enumC7647tk.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Written(settled=");
        sb.append(this.a);
        sb.append(", by=");
        sb.append(this.b);
        sb.append(", ms=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
