package defpackage;

/* renamed from: jZ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5105jZ1 {
    public final String a;
    public final String b;

    public C5105jZ1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5105jZ1)) {
            return false;
        }
        C5105jZ1 c5105jZ1 = (C5105jZ1) obj;
        return TX2.b(this.a, c5105jZ1.a) && TX2.b(this.b, c5105jZ1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Target(slug=");
        sb.append(this.a);
        sb.append(", path=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
