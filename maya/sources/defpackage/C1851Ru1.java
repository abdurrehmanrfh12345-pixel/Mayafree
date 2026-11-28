package defpackage;

/* renamed from: Ru1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1851Ru1 {
    public final String a;
    public final String b;

    public C1851Ru1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1851Ru1)) {
            return false;
        }
        C1851Ru1 c1851Ru1 = (C1851Ru1) obj;
        return TX2.b(this.a, c1851Ru1.a) && TX2.b(this.b, c1851Ru1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PickedContact(name=");
        sb.append(this.a);
        sb.append(", number=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
