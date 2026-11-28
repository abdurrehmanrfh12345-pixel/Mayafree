package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.List;

/* loaded from: classes.dex */
public final class QO0 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;
    public final long f;
    public final int g;
    public final List h;
    public final boolean i;

    public QO0(long j, String str, String str2, String str3, List list, long j2, int i, List list2, boolean z) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = list;
        this.f = j2;
        this.g = i;
        this.h = list2;
        this.i = z;
    }

    public static QO0 a(QO0 qo0, long j, int i, boolean z, int i2) {
        long j2 = (i2 & 1) != 0 ? qo0.a : j;
        String str = qo0.b;
        String str2 = qo0.c;
        String str3 = qo0.d;
        List list = qo0.e;
        long j3 = qo0.f;
        int i3 = (i2 & 64) != 0 ? qo0.g : i;
        List list2 = qo0.h;
        boolean z2 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? qo0.i : z;
        qo0.getClass();
        return new QO0(j2, str, str2, str3, list, j3, i3, list2, z2);
    }

    public final List b() {
        List list = this.h;
        return list.isEmpty() ^ true ? list : TK.n(this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QO0)) {
            return false;
        }
        QO0 qo0 = (QO0) obj;
        return this.a == qo0.a && TX2.b(this.b, qo0.b) && TX2.b(this.c, qo0.c) && TX2.b(this.d, qo0.d) && TX2.b(this.e, qo0.e) && this.f == qo0.f && this.g == qo0.g && TX2.b(this.h, qo0.h) && this.i == qo0.i;
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31);
        String str = this.d;
        return Boolean.hashCode(this.i) + AbstractC8232w42.d(this.h, IB0.d(this.g, YK1.b(this.f, AbstractC8232w42.d(this.e, (i + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Macro(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", intent=");
        sb.append(this.c);
        sb.append(", paramName=");
        sb.append(this.d);
        sb.append(", steps=");
        sb.append(this.e);
        sb.append(", createdAt=");
        sb.append(this.f);
        sb.append(", playCount=");
        sb.append(this.g);
        sb.append(", params=");
        sb.append(this.h);
        sb.append(", builtin=");
        return YK1.c(sb, this.i, ")");
    }
}
