package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: ql, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6902ql extends AbstractC3048bM0 {
    public final long a;
    public final long b;
    public final PG c;
    public final Integer d;
    public final String e;
    public final List f;
    public final EnumC2766aE1 g;

    public C6902ql(long j, long j2, C2537Yk c2537Yk, Integer num, String str, ArrayList arrayList) {
        EnumC2766aE1 enumC2766aE1 = EnumC2766aE1.N;
        this.a = j;
        this.b = j2;
        this.c = c2537Yk;
        this.d = num;
        this.e = str;
        this.f = arrayList;
        this.g = enumC2766aE1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC3048bM0)) {
            return false;
        }
        AbstractC3048bM0 abstractC3048bM0 = (AbstractC3048bM0) obj;
        if (this.a == ((C6902ql) abstractC3048bM0).a) {
            C6902ql c6902ql = (C6902ql) abstractC3048bM0;
            if (this.b == c6902ql.b) {
                PG pg = c6902ql.c;
                PG pg2 = this.c;
                if (pg2 != null ? pg2.equals(pg) : pg == null) {
                    Integer num = c6902ql.d;
                    Integer num2 = this.d;
                    if (num2 != null ? num2.equals(num) : num == null) {
                        String str = c6902ql.e;
                        String str2 = this.e;
                        if (str2 != null ? str2.equals(str) : str == null) {
                            List list = c6902ql.f;
                            List list2 = this.f;
                            if (list2 != null ? list2.equals(list) : list == null) {
                                EnumC2766aE1 enumC2766aE1 = c6902ql.g;
                                EnumC2766aE1 enumC2766aE12 = this.g;
                                if (enumC2766aE12 == null) {
                                    if (enumC2766aE1 == null) {
                                        return true;
                                    }
                                } else if (enumC2766aE12.equals(enumC2766aE1)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003;
        PG pg = this.c;
        int hashCode = (i ^ (pg == null ? 0 : pg.hashCode())) * 1000003;
        Integer num = this.d;
        int hashCode2 = (hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.e;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f;
        int hashCode4 = (hashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        EnumC2766aE1 enumC2766aE1 = this.g;
        return hashCode4 ^ (enumC2766aE1 != null ? enumC2766aE1.hashCode() : 0);
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.a + ", requestUptimeMs=" + this.b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.e + ", logEvents=" + this.f + ", qosTier=" + this.g + "}";
    }
}
