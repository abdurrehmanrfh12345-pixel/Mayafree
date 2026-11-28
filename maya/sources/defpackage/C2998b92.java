package defpackage;

/* renamed from: b92, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2998b92 {
    public final String a;
    public final boolean b;

    public C2998b92(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2998b92)) {
            return false;
        }
        C2998b92 c2998b92 = (C2998b92) obj;
        return TX2.b(this.a, c2998b92.a) && this.b == c2998b92.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ask(text=" + this.a + ", name=" + this.b + ")";
    }
}
