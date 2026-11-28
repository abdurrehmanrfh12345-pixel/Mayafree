package defpackage;

/* renamed from: Ro1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1827Ro1 {
    public final int a;
    public final M80 b;
    public final boolean c;
    public final float d;
    public final String e;

    public C1827Ro1(int i, M80 m80, boolean z, float f, String str) {
        this.a = i;
        this.b = m80;
        this.c = z;
        this.d = f;
        this.e = str;
    }

    public final boolean a() {
        M80 m80 = this.b;
        return (m80 == null || m80 == M80.Q || this.c || (m80 != M80.P && m80 != M80.N)) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1827Ro1)) {
            return false;
        }
        C1827Ro1 c1827Ro1 = (C1827Ro1) obj;
        return this.a == c1827Ro1.a && this.b == c1827Ro1.b && this.c == c1827Ro1.c && Float.compare(this.d, c1827Ro1.d) == 0 && TX2.b(this.e, c1827Ro1.e);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.a) * 31;
        M80 m80 = this.b;
        return this.e.hashCode() + AbstractC3830eU.g(this.d, AbstractC2628Zg2.h((hashCode + (m80 == null ? 0 : m80.hashCode())) * 31, 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Frame(faces=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", owner=");
        sb.append(this.c);
        sb.append(", yaw=");
        sb.append(this.d);
        sb.append(", who=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}
