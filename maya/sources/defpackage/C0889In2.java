package defpackage;

import java.util.List;

/* renamed from: In2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0889In2 {
    public final long a;
    public final EnumC0057An2 b;
    public final int c;
    public final EnumC8912yn2 d;
    public final List e;
    public final String f;
    public final List g;
    public final int h;

    public C0889In2(long j, EnumC0057An2 enumC0057An2, int i, EnumC8912yn2 enumC8912yn2, List list, String str, List list2, int i2) {
        this.a = j;
        this.b = enumC0057An2;
        this.c = i;
        this.d = enumC8912yn2;
        this.e = list;
        this.f = str;
        this.g = list2;
        this.h = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0889In2)) {
            return false;
        }
        C0889In2 c0889In2 = (C0889In2) obj;
        return this.a == c0889In2.a && this.b == c0889In2.b && this.c == c0889In2.c && this.d == c0889In2.d && TX2.b(this.e, c0889In2.e) && TX2.b(this.f, c0889In2.f) && TX2.b(this.g, c0889In2.g) && this.h == c0889In2.h;
    }

    public final int hashCode() {
        int d = AbstractC8232w42.d(this.e, (this.d.hashCode() + IB0.d(this.c, (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31)) * 31, 31);
        String str = this.f;
        return Integer.hashCode(this.h) + AbstractC8232w42.d(this.g, (d + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Incident(at=");
        sb.append(this.a);
        sb.append(", trip=");
        sb.append(this.b);
        sb.append(", strike=");
        sb.append(this.c);
        sb.append(", stage=");
        sb.append(this.d);
        sb.append(", photos=");
        sb.append(this.e);
        sb.append(", place=");
        sb.append(this.f);
        sb.append(", faceNames=");
        sb.append(this.g);
        sb.append(", unknownFaces=");
        return AbstractC5894mj.m(sb, this.h, ")");
    }
}
