package defpackage;

/* renamed from: nK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6045nK0 extends AbstractC6545pK0 {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final AbstractC5387kh0 e;
    public final EnumC3257cC f;

    public C6045nK0(String str, boolean z, boolean z2, boolean z3, AbstractC5387kh0 abstractC5387kh0, EnumC3257cC enumC3257cC) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = abstractC5387kh0;
        this.f = enumC3257cC;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6045nK0)) {
            return false;
        }
        C6045nK0 c6045nK0 = (C6045nK0) obj;
        return TX2.b(this.a, c6045nK0.a) && this.b == c6045nK0.b && this.c == c6045nK0.c && this.d == c6045nK0.d && TX2.b(this.e, c6045nK0.e) && this.f == c6045nK0.f;
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        AbstractC5387kh0 abstractC5387kh0 = this.e;
        int hashCode = (h + (abstractC5387kh0 == null ? 0 : abstractC5387kh0.hashCode())) * 31;
        EnumC3257cC enumC3257cC = this.f;
        return hashCode + (enumC3257cC != null ? enumC3257cC.hashCode() : 0);
    }

    public final String toString() {
        return "Failed(why=" + this.a + ", transient=" + this.b + ", modelGone=" + this.c + ", auth=" + this.d + ", gemini=" + this.e + ", fault=" + this.f + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6045nK0(String str, boolean z, boolean z2, boolean z3, AbstractC5387kh0 abstractC5387kh0, EnumC3257cC enumC3257cC, int i) {
        this(str, z, r5, r6, r7, r8);
        EnumC3257cC enumC3257cC2;
        boolean z4 = (i & 4) != 0 ? false : z2;
        boolean z5 = (i & 8) != 0 ? false : z3;
        AbstractC5387kh0 abstractC5387kh02 = (i & 16) != 0 ? null : abstractC5387kh0;
        if ((i & 32) != 0) {
            enumC3257cC2 = abstractC5387kh02 != null ? abstractC5387kh02.a : null;
        } else {
            enumC3257cC2 = enumC3257cC;
        }
    }
}
