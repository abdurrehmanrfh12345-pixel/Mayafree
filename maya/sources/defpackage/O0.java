package defpackage;

/* loaded from: classes.dex */
public final class O0 extends M0 {
    public static O0 e;
    public C2332Wk2 c;
    public C7581tT1 d;

    @Override // defpackage.M0
    public final int[] a(int i) {
        int i2;
        String str = (String) this.a;
        if (str == null) {
            str = null;
        }
        if (str.length() <= 0) {
            return null;
        }
        String str2 = (String) this.a;
        if (str2 == null) {
            str2 = null;
        }
        if (i >= str2.length()) {
            return null;
        }
        try {
            C7581tT1 c7581tT1 = this.d;
            if (c7581tT1 == null) {
                c7581tT1 = null;
            }
            int round = Math.round(c7581tT1.e().d());
            if (i <= 0) {
                i = 0;
            }
            C2332Wk2 c2332Wk2 = this.c;
            if (c2332Wk2 == null) {
                c2332Wk2 = null;
            }
            int f = c2332Wk2.f(i);
            C2332Wk2 c2332Wk22 = this.c;
            if (c2332Wk22 == null) {
                c2332Wk22 = null;
            }
            float d = c2332Wk22.b.d(f) + round;
            C2332Wk2 c2332Wk23 = this.c;
            C2332Wk2 c2332Wk24 = c2332Wk23 == null ? null : c2332Wk23;
            if (c2332Wk23 == null) {
                c2332Wk23 = null;
            }
            if (d < c2332Wk24.b.d(c2332Wk23.b.f - 1)) {
                C2332Wk2 c2332Wk25 = this.c;
                i2 = (c2332Wk25 != null ? c2332Wk25 : null).b.c(d);
            } else {
                C2332Wk2 c2332Wk26 = this.c;
                i2 = (c2332Wk26 != null ? c2332Wk26 : null).b.f;
            }
            return b(i, d(i2 - 1, EnumC6546pK1.N) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // defpackage.M0
    public final int[] c(int i) {
        int i2;
        String str = (String) this.a;
        if (str == null) {
            str = null;
        }
        if (str.length() <= 0 || i <= 0) {
            return null;
        }
        try {
            C7581tT1 c7581tT1 = this.d;
            if (c7581tT1 == null) {
                c7581tT1 = null;
            }
            int round = Math.round(c7581tT1.e().d());
            String str2 = (String) this.a;
            if (str2 == null) {
                str2 = null;
            }
            int length = str2.length();
            if (length <= i) {
                i = length;
            }
            C2332Wk2 c2332Wk2 = this.c;
            if (c2332Wk2 == null) {
                c2332Wk2 = null;
            }
            int f = c2332Wk2.f(i);
            C2332Wk2 c2332Wk22 = this.c;
            if (c2332Wk22 == null) {
                c2332Wk22 = null;
            }
            float d = c2332Wk22.b.d(f) - round;
            if (d > 0.0f) {
                C2332Wk2 c2332Wk23 = this.c;
                if (c2332Wk23 == null) {
                    c2332Wk23 = null;
                }
                i2 = c2332Wk23.b.c(d);
            } else {
                i2 = 0;
            }
            String str3 = (String) this.a;
            if (i == (str3 != null ? str3 : null).length() && i2 < f) {
                i2++;
            }
            return b(d(i2, EnumC6546pK1.O), i);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final int d(int i, EnumC6546pK1 enumC6546pK1) {
        C2332Wk2 c2332Wk2 = this.c;
        if (c2332Wk2 == null) {
            c2332Wk2 = null;
        }
        int i2 = c2332Wk2.i(i);
        C2332Wk2 c2332Wk22 = this.c;
        if (c2332Wk22 == null) {
            c2332Wk22 = null;
        }
        if (enumC6546pK1 != c2332Wk22.j(i2)) {
            C2332Wk2 c2332Wk23 = this.c;
            return (c2332Wk23 != null ? c2332Wk23 : null).i(i);
        }
        return (this.c != null ? r5 : null).e(i, false) - 1;
    }
}
