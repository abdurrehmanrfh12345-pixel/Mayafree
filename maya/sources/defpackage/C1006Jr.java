package defpackage;

/* renamed from: Jr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1006Jr {
    public final String a;
    public final String b;

    public C1006Jr(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1006Jr)) {
            return false;
        }
        C1006Jr c1006Jr = (C1006Jr) obj;
        return TX2.b(this.a, c1006Jr.a) && TX2.b(this.b, c1006Jr.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Stored(blob=");
        sb.append(this.a);
        sb.append(", hint=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
