package defpackage;

import java.util.Arrays;

/* renamed from: pl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6652pl extends AbstractC2797aM0 {
    public final long a;
    public final Integer b;
    public final long c;
    public final byte[] d;
    public final String e;
    public final long f;
    public final AbstractC3880eg1 g;

    public C6652pl(long j, Integer num, long j2, byte[] bArr, String str, long j3, C7901ul c7901ul) {
        this.a = j;
        this.b = num;
        this.c = j2;
        this.d = bArr;
        this.e = str;
        this.f = j3;
        this.g = c7901ul;
    }

    public final boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC2797aM0)) {
            return false;
        }
        AbstractC2797aM0 abstractC2797aM0 = (AbstractC2797aM0) obj;
        if (this.a == ((C6652pl) abstractC2797aM0).a && ((num = this.b) != null ? num.equals(((C6652pl) abstractC2797aM0).b) : ((C6652pl) abstractC2797aM0).b == null)) {
            C6652pl c6652pl = (C6652pl) abstractC2797aM0;
            if (this.c == c6652pl.c) {
                if (Arrays.equals(this.d, abstractC2797aM0 instanceof C6652pl ? ((C6652pl) abstractC2797aM0).d : c6652pl.d)) {
                    String str = c6652pl.e;
                    String str2 = this.e;
                    if (str2 != null ? str2.equals(str) : str == null) {
                        if (this.f == c6652pl.f) {
                            AbstractC3880eg1 abstractC3880eg1 = c6652pl.g;
                            AbstractC3880eg1 abstractC3880eg12 = this.g;
                            if (abstractC3880eg12 == null) {
                                if (abstractC3880eg1 == null) {
                                    return true;
                                }
                            } else if (abstractC3880eg12.equals(abstractC3880eg1)) {
                                return true;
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
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        long j2 = this.c;
        int hashCode2 = (((hashCode ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.d)) * 1000003;
        String str = this.e;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.f;
        int i2 = (hashCode3 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        AbstractC3880eg1 abstractC3880eg1 = this.g;
        return i2 ^ (abstractC3880eg1 != null ? abstractC3880eg1.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", eventUptimeMs=" + this.c + ", sourceExtension=" + Arrays.toString(this.d) + ", sourceExtensionJsonProto3=" + this.e + ", timezoneOffsetSeconds=" + this.f + ", networkConnectionInfo=" + this.g + "}";
    }
}
