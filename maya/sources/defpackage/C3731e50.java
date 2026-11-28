package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.List;

/* renamed from: e50, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3731e50 {
    public final long a;
    public final long b;
    public final EnumC4233g50 c;
    public final String d;
    public final R2 e;
    public final List f;
    public final C3982f50 g;
    public final EnumC2447Xn1 h;
    public final M90 i;
    public final boolean j;
    public final List k;

    public /* synthetic */ C3731e50(long j, long j2, EnumC4233g50 enumC4233g50, String str, R2 r2, List list, C3982f50 c3982f50, EnumC2447Xn1 enumC2447Xn1, M90 m90, List list2, int i) {
        this(j, j2, enumC4233g50, str, r2, list, c3982f50, (i & 128) != 0 ? null : enumC2447Xn1, (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? null : m90, false, (i & 1024) != 0 ? H30.N : list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3731e50)) {
            return false;
        }
        C3731e50 c3731e50 = (C3731e50) obj;
        return this.a == c3731e50.a && this.b == c3731e50.b && this.c == c3731e50.c && TX2.b(this.d, c3731e50.d) && this.e == c3731e50.e && TX2.b(this.f, c3731e50.f) && TX2.b(this.g, c3731e50.g) && this.h == c3731e50.h && this.i == c3731e50.i && this.j == c3731e50.j && TX2.b(this.k, c3731e50.k);
    }

    public final int hashCode() {
        int hashCode = (this.g.hashCode() + AbstractC8232w42.d(this.f, (this.e.hashCode() + AbstractC2628Zg2.i((this.c.hashCode() + YK1.b(this.b, Long.hashCode(this.a) * 31, 31)) * 31, this.d, 31)) * 31, 31)) * 31;
        EnumC2447Xn1 enumC2447Xn1 = this.h;
        int hashCode2 = (hashCode + (enumC2447Xn1 == null ? 0 : enumC2447Xn1.hashCode())) * 31;
        M90 m90 = this.i;
        return this.k.hashCode() + AbstractC2628Zg2.h((hashCode2 + (m90 != null ? m90.hashCode() : 0)) * 31, 31, this.j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Episode(id=");
        sb.append(this.a);
        sb.append(", at=");
        sb.append(this.b);
        sb.append(", kind=");
        sb.append(this.c);
        sb.append(", summary=");
        sb.append(this.d);
        sb.append(", actor=");
        sb.append(this.e);
        sb.append(", tools=");
        sb.append(this.f);
        sb.append(", context=");
        sb.append(this.g);
        sb.append(", outcome=");
        sb.append(this.h);
        sb.append(", failReason=");
        sb.append(this.i);
        sb.append(", consumed=");
        sb.append(this.j);
        sb.append(", linkedIds=");
        return AbstractC5894mj.o(sb, this.k, ")");
    }

    public C3731e50(long j, long j2, EnumC4233g50 enumC4233g50, String str, R2 r2, List list, C3982f50 c3982f50, EnumC2447Xn1 enumC2447Xn1, M90 m90, boolean z, List list2) {
        this.a = j;
        this.b = j2;
        this.c = enumC4233g50;
        this.d = str;
        this.e = r2;
        this.f = list;
        this.g = c3982f50;
        this.h = enumC2447Xn1;
        this.i = m90;
        this.j = z;
        this.k = list2;
    }
}
