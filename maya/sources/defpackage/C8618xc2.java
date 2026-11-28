package defpackage;

import java.util.List;

/* renamed from: xc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8618xc2 {
    public final int a;
    public final int b;
    public final int c;
    public final List d;
    public final List e;
    public final List f;
    public final int g;
    public final int h;
    public final int i;

    public C8618xc2(int i, int i2, int i3, List list, List list2, List list3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = list;
        this.e = list2;
        this.f = list3;
        this.g = i4;
        this.h = i5;
        this.i = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8618xc2)) {
            return false;
        }
        C8618xc2 c8618xc2 = (C8618xc2) obj;
        return this.a == c8618xc2.a && this.b == c8618xc2.b && this.c == c8618xc2.c && TX2.b(this.d, c8618xc2.d) && TX2.b(this.e, c8618xc2.e) && TX2.b(this.f, c8618xc2.f) && this.g == c8618xc2.g && this.h == c8618xc2.h && this.i == c8618xc2.i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i) + IB0.d(this.h, IB0.d(this.g, AbstractC8232w42.d(this.f, AbstractC8232w42.d(this.e, AbstractC8232w42.d(this.d, IB0.d(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Summary(hours=");
        sb.append(this.a);
        sb.append(", chats=");
        sb.append(this.b);
        sb.append(", replies=");
        sb.append(this.c);
        sb.append(", byKind=");
        sb.append(this.d);
        sb.append(", needOwner=");
        sb.append(this.e);
        sb.append(", helped=");
        sb.append(this.f);
        sb.append(", personal=");
        sb.append(this.g);
        sb.append(", noPack=");
        sb.append(this.h);
        sb.append(", notSent=");
        return AbstractC5894mj.m(sb, this.i, ")");
    }
}
