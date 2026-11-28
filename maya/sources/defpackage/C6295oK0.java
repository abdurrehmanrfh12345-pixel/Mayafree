package defpackage;

/* renamed from: oK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6295oK0 extends AbstractC6545pK0 {
    public final EE1 a;
    public final String b;
    public final AbstractC5387kh0 c;
    public final EnumC3257cC d;
    public final Long e;

    public C6295oK0(EE1 ee1, String str, AbstractC5387kh0 abstractC5387kh0, EnumC3257cC enumC3257cC, Long l) {
        this.a = ee1;
        this.b = str;
        this.c = abstractC5387kh0;
        this.d = enumC3257cC;
        this.e = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6295oK0)) {
            return false;
        }
        C6295oK0 c6295oK0 = (C6295oK0) obj;
        return TX2.b(this.a, c6295oK0.a) && TX2.b(this.b, c6295oK0.b) && TX2.b(this.c, c6295oK0.c) && this.d == c6295oK0.d && TX2.b(this.e, c6295oK0.e);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
        AbstractC5387kh0 abstractC5387kh0 = this.c;
        int hashCode = (i + (abstractC5387kh0 == null ? 0 : abstractC5387kh0.hashCode())) * 31;
        EnumC3257cC enumC3257cC = this.d;
        int hashCode2 = (hashCode + (enumC3257cC == null ? 0 : enumC3257cC.hashCode())) * 31;
        Long l = this.e;
        return hashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "RateLimited(hint=" + this.a + ", detail=" + this.b + ", gemini=" + this.c + ", fault=" + this.d + ", resetAtMs=" + this.e + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6295oK0(EE1 ee1, String str, AbstractC5387kh0 abstractC5387kh0, EnumC3257cC enumC3257cC, Long l, int i) {
        this(ee1, str, r5, (i & 8) != 0 ? r5 != null ? r5.a : null : enumC3257cC, (i & 16) != 0 ? null : l);
        AbstractC5387kh0 abstractC5387kh02 = (i & 4) != 0 ? null : abstractC5387kh0;
    }
}
