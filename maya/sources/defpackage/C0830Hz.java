package defpackage;

/* renamed from: Hz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0830Hz {
    public final boolean a;
    public final C6758qB b;
    public final int c;
    public final EnumC2999bA d;
    public final boolean e;
    public final KY1 f;
    public final KY1 g;
    public final int h;
    public final LY1 i;
    public final int j;
    public final int k;
    public final long l;

    public C0830Hz(boolean z, C6758qB c6758qB, int i, EnumC2999bA enumC2999bA, boolean z2, KY1 ky1, KY1 ky12, int i2, LY1 ly1, int i3, int i4, long j) {
        this.a = z;
        this.b = c6758qB;
        this.c = i;
        this.d = enumC2999bA;
        this.e = z2;
        this.f = ky1;
        this.g = ky12;
        this.h = i2;
        this.i = ly1;
        this.j = i3;
        this.k = i4;
        this.l = j;
    }

    public final boolean a() {
        C6758qB c6758qB = this.b;
        return (c6758qB == null || c6758qB.b() || c6758qB.f != this.c || this.e || this.f != null) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0830Hz)) {
            return false;
        }
        C0830Hz c0830Hz = (C0830Hz) obj;
        return this.a == c0830Hz.a && TX2.b(this.b, c0830Hz.b) && this.c == c0830Hz.c && this.d == c0830Hz.d && this.e == c0830Hz.e && TX2.b(this.f, c0830Hz.f) && TX2.b(this.g, c0830Hz.g) && this.h == c0830Hz.h && TX2.b(this.i, c0830Hz.i) && this.j == c0830Hz.j && this.k == c0830Hz.k && this.l == c0830Hz.l;
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.a) * 31;
        C6758qB c6758qB = this.b;
        int h = AbstractC2628Zg2.h((this.d.hashCode() + IB0.d(this.c, (hashCode + (c6758qB == null ? 0 : c6758qB.hashCode())) * 31, 31)) * 31, 31, this.e);
        KY1 ky1 = this.f;
        int hashCode2 = (h + (ky1 == null ? 0 : ky1.hashCode())) * 31;
        KY1 ky12 = this.g;
        int d = IB0.d(this.h, (hashCode2 + (ky12 == null ? 0 : ky12.hashCode())) * 31, 31);
        LY1 ly1 = this.i;
        return Long.hashCode(this.l) + IB0.d(this.k, IB0.d(this.j, (d + (ly1 != null ? ly1.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(loaded=");
        sb.append(this.a);
        sb.append(", state=");
        sb.append(this.b);
        sb.append(", mySeat=");
        sb.append(this.c);
        sb.append(", level=");
        sb.append(this.d);
        sb.append(", thinking=");
        sb.append(this.e);
        sb.append(", herAim=");
        sb.append(this.f);
        sb.append(", suggestion=");
        sb.append(this.g);
        sb.append(", suggestionAt=");
        sb.append(this.h);
        sb.append(", anim=");
        sb.append(this.i);
        sb.append(", wins=");
        sb.append(this.j);
        sb.append(", losses=");
        sb.append(this.k);
        sb.append(", version=");
        return AbstractC5894mj.h(this.l, ")", sb);
    }
}
