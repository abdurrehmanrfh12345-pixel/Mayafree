package defpackage;

/* renamed from: Ev, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0502Ev {
    public final boolean a;
    public final String b;

    public C0502Ev(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0502Ev)) {
            return false;
        }
        C0502Ev c0502Ev = (C0502Ev) obj;
        return this.a == c0502Ev.a && TX2.b(this.b, c0502Ev.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Plan(speaker=");
        sb.append(this.a);
        sb.append(", why=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
