package defpackage;

/* renamed from: lc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5619lc2 extends AbstractC4078fT0 {
    public final int e;
    public final boolean f;
    public final String g;
    public final String h;

    public C5619lc2(int i, String str, String str2, boolean z) {
        this.e = i;
        this.f = z;
        this.g = str;
        this.h = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5619lc2)) {
            return false;
        }
        C5619lc2 c5619lc2 = (C5619lc2) obj;
        return this.e == c5619lc2.e && this.f == c5619lc2.f && TX2.b(this.g, c5619lc2.g) && TX2.b(this.h, c5619lc2.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.h(AbstractC8195vw.C(this.e) * 31, 31, this.f), this.g, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Answer(kind=");
        sb.append(AbstractC8232w42.p(this.e));
        sb.append(", owner=");
        sb.append(this.f);
        sb.append(", note=");
        sb.append(this.g);
        sb.append(", reply=");
        return AbstractC6454oy.g(sb, this.h, ")");
    }
}
