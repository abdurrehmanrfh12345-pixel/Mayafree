package defpackage;

/* renamed from: ep0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3915ep0 {
    public final String a;
    public final String b;

    public C3915ep0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3915ep0)) {
            return false;
        }
        C3915ep0 c3915ep0 = (C3915ep0) obj;
        return TX2.b(this.a, c3915ep0.a) && TX2.b(this.b, c3915ep0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Finding(code=");
        sb.append(this.a);
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
