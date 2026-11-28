package defpackage;

/* renamed from: tC0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7512tC0 {
    public final boolean a;
    public final String b;

    public C7512tC0(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7512tC0)) {
            return false;
        }
        C7512tC0 c7512tC0 = (C7512tC0) obj;
        return this.a == c7512tC0.a && TX2.b(this.b, c7512tC0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TestResult(ok=");
        sb.append(this.a);
        sb.append(", message=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
