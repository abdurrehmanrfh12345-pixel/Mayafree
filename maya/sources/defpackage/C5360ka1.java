package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;

/* renamed from: ka1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5360ka1 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final String e;
    public final List f;
    public final String g;
    public final long h;
    public final Long i;

    public C5360ka1(String str, String str2, String str3, List list, String str4, List list2, String str5, long j, Long l) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = str4;
        this.f = list2;
        this.g = str5;
        this.h = j;
        this.i = l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    public static C5360ka1 a(C5360ka1 c5360ka1, List list, String str, ArrayList arrayList, String str2, Long l, int i) {
        return new C5360ka1(c5360ka1.a, c5360ka1.b, c5360ka1.c, (i & 8) != 0 ? c5360ka1.d : list, (i & 16) != 0 ? c5360ka1.e : str, (i & 32) != 0 ? c5360ka1.f : arrayList, (i & 64) != 0 ? c5360ka1.g : str2, c5360ka1.h, (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c5360ka1.i : l);
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5360ka1)) {
            return false;
        }
        C5360ka1 c5360ka1 = (C5360ka1) obj;
        return TX2.b(this.a, c5360ka1.a) && TX2.b(this.b, c5360ka1.b) && TX2.b(this.c, c5360ka1.c) && TX2.b(this.d, c5360ka1.d) && TX2.b(this.e, c5360ka1.e) && TX2.b(this.f, c5360ka1.f) && TX2.b(this.g, c5360ka1.g) && this.h == c5360ka1.h && TX2.b(this.i, c5360ka1.i);
    }

    public final int hashCode() {
        int b = YK1.b(this.h, AbstractC2628Zg2.i(AbstractC8232w42.d(this.f, AbstractC2628Zg2.i(AbstractC8232w42.d(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), this.e, 31), 31), this.g, 31), 31);
        Long l = this.i;
        return b + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Mission(id=" + this.a + ", task=" + this.b + ", normalizedTask=" + this.c + ", plan=" + this.d + ", status=" + this.e + ", steps=" + this.f + ", report=" + this.g + ", startedAt=" + this.h + ", endedAt=" + this.i + ")";
    }
}
