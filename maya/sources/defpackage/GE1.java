package defpackage;

/* loaded from: classes.dex */
public final class GE1 {
    public final AbstractC4461h0 a;
    public final String b;
    public final Object[] c;
    public final int d;

    public GE1(AbstractC4461h0 abstractC4461h0, String str, Object[] objArr) {
        this.a = abstractC4461h0;
        this.b = str;
        this.c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.d = charAt;
            return;
        }
        int i = charAt & 8191;
        int i2 = 1;
        int i3 = 13;
        while (true) {
            int i4 = i2 + 1;
            char charAt2 = str.charAt(i2);
            if (charAt2 < 55296) {
                this.d = i | (charAt2 << i3);
                return;
            } else {
                i |= (charAt2 & 8191) << i3;
                i3 += 13;
                i2 = i4;
            }
        }
    }

    public final AbstractC4461h0 a() {
        return this.a;
    }

    public final Object[] b() {
        return this.c;
    }

    public final String c() {
        return this.b;
    }

    public final int d() {
        return (this.d & 1) == 1 ? 1 : 2;
    }
}
