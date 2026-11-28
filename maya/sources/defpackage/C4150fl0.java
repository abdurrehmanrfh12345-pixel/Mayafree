package defpackage;

/* renamed from: fl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4150fl0 {
    public final String a;
    public final String b;

    public C4150fl0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4150fl0)) {
            return false;
        }
        C4150fl0 c4150fl0 = (C4150fl0) obj;
        return TX2.b(this.a, c4150fl0.a) && TX2.b(this.b, c4150fl0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GzGameChoice(key=");
        sb.append(this.a);
        sb.append(", label=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
