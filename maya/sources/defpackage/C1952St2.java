package defpackage;

/* renamed from: St2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1952St2 implements InterfaceC2368Wt2 {
    public final String a;
    public final String b;

    public C1952St2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1952St2)) {
            return false;
        }
        C1952St2 c1952St2 = (C1952St2) obj;
        return TX2.b(this.a, c1952St2.a) && TX2.b(this.b, c1952St2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BuildFailed(url=");
        sb.append(this.a);
        sb.append(", log=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
