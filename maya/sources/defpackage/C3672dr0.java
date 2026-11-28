package defpackage;

/* renamed from: dr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3672dr0 {
    public final String a;
    public final int b;

    public C3672dr0(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3672dr0)) {
            return false;
        }
        C3672dr0 c3672dr0 = (C3672dr0) obj;
        return TX2.b(this.a, c3672dr0.a) && this.b == c3672dr0.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Meta(version=");
        sb.append(this.a);
        sb.append(", blank=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}
