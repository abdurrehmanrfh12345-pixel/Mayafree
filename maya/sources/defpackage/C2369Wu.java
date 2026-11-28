package defpackage;

/* renamed from: Wu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2369Wu extends AbstractC3437cv {
    public final String a;
    public final String b;

    public C2369Wu(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2369Wu)) {
            return false;
        }
        C2369Wu c2369Wu = (C2369Wu) obj;
        return TX2.b(this.a, c2369Wu.a) && TX2.b(this.b, c2369Wu.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Changed(what=");
        sb.append(this.a);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }

    public /* synthetic */ C2369Wu(String str) {
        this(str, "");
    }
}
