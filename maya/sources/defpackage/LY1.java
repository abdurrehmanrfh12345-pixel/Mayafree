package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class LY1 {
    public final long a;
    public final int b;
    public final KY1 c;
    public final List d;
    public final List e;
    public final List f;
    public final List g;
    public final MY1 h;
    public final boolean i;
    public final List j;

    public LY1(long j, int i, KY1 ky1, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, MY1 my1, boolean z, List list) {
        this.a = j;
        this.b = i;
        this.c = ky1;
        this.d = arrayList;
        this.e = arrayList2;
        this.f = arrayList3;
        this.g = arrayList4;
        this.h = my1;
        this.i = z;
        this.j = list;
    }

    public final long a() {
        return this.d.size() * 16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LY1)) {
            return false;
        }
        LY1 ly1 = (LY1) obj;
        return this.a == ly1.a && this.b == ly1.b && TX2.b(this.c, ly1.c) && TX2.b(this.d, ly1.d) && TX2.b(this.e, ly1.e) && TX2.b(this.f, ly1.f) && TX2.b(this.g, ly1.g) && TX2.b(this.h, ly1.h) && this.i == ly1.i && TX2.b(this.j, ly1.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + AbstractC2628Zg2.h((this.h.hashCode() + AbstractC8232w42.d(this.g, AbstractC8232w42.d(this.f, AbstractC8232w42.d(this.e, AbstractC8232w42.d(this.d, (this.c.hashCode() + IB0.d(this.b, Long.hashCode(this.a) * 31, 31)) * 31, 31), 31), 31), 31)) * 31, 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShotAnim(id=");
        sb.append(this.a);
        sb.append(", seat=");
        sb.append(this.b);
        sb.append(", shot=");
        sb.append(this.c);
        sb.append(", frames=");
        sb.append(this.d);
        sb.append(", alive=");
        sb.append(this.e);
        sb.append(", pocketed=");
        sb.append(this.f);
        sb.append(", pocketStep=");
        sb.append(this.g);
        sb.append(", report=");
        sb.append(this.h);
        sb.append(", byMaya=");
        sb.append(this.i);
        sb.append(", hits=");
        return AbstractC5894mj.o(sb, this.j, ")");
    }
}
