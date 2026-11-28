package defpackage;

/* renamed from: Nh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1381Nh {
    public final String a;
    public final String b;
    public final C4109fb c;

    public C1381Nh(String str, String str2, C4109fb c4109fb) {
        this.a = str;
        this.b = str2;
        this.c = c4109fb;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1381Nh)) {
            return false;
        }
        C1381Nh c1381Nh = (C1381Nh) obj;
        return TX2.b(this.a, c1381Nh.a) && TX2.b(this.b, c1381Nh.b) && TX2.b(this.c, c1381Nh.c);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
        C4109fb c4109fb = this.c;
        return i + (c4109fb == null ? 0 : c4109fb.hashCode());
    }

    public final String toString() {
        return "AppRow(pkg=" + this.a + ", label=" + this.b + ", icon=" + this.c + ")";
    }
}
