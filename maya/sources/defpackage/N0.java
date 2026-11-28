package defpackage;

import java.text.BreakIterator;

/* loaded from: classes.dex */
public final class N0 extends M0 {
    public static N0 e;
    public static N0 f;
    public static N0 g;
    public final /* synthetic */ int c;
    public Object d;

    @Override // defpackage.M0
    public final int[] a(int i) {
        int i2;
        switch (this.c) {
            case 0:
                String str = (String) this.a;
                if (str == null) {
                    str = null;
                }
                int length = str.length();
                if (length <= 0 || i >= length) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        breakIterator = null;
                    }
                    if (breakIterator.isBoundary(i)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.d;
                        if (breakIterator2 == null) {
                            breakIterator2 = null;
                        }
                        int following = breakIterator2.following(i);
                        if (following == -1) {
                            return null;
                        }
                        return b(i, following);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        breakIterator3 = null;
                    }
                    i = breakIterator3.following(i);
                } while (i != -1);
                return null;
            case 1:
                String str2 = (String) this.a;
                if (str2 == null) {
                    str2 = null;
                }
                if (str2.length() <= 0) {
                    return null;
                }
                String str3 = (String) this.a;
                if (str3 == null) {
                    str3 = null;
                }
                if (i >= str3.length()) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                while (!g(i) && (!g(i) || (i != 0 && g(i - 1)))) {
                    BreakIterator breakIterator4 = (BreakIterator) this.d;
                    if (breakIterator4 == null) {
                        breakIterator4 = null;
                    }
                    i = breakIterator4.following(i);
                    if (i == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.d;
                if (breakIterator5 == null) {
                    breakIterator5 = null;
                }
                int following2 = breakIterator5.following(i);
                if (following2 == -1 || !f(following2)) {
                    return null;
                }
                return b(i, following2);
            default:
                String str4 = (String) this.a;
                if (str4 == null) {
                    str4 = null;
                }
                if (str4.length() <= 0) {
                    return null;
                }
                String str5 = (String) this.a;
                if (str5 == null) {
                    str5 = null;
                }
                if (i >= str5.length()) {
                    return null;
                }
                EnumC6546pK1 enumC6546pK1 = EnumC6546pK1.O;
                if (i < 0) {
                    C2332Wk2 c2332Wk2 = (C2332Wk2) this.d;
                    if (c2332Wk2 == null) {
                        c2332Wk2 = null;
                    }
                    i2 = c2332Wk2.f(0);
                } else {
                    C2332Wk2 c2332Wk22 = (C2332Wk2) this.d;
                    if (c2332Wk22 == null) {
                        c2332Wk22 = null;
                    }
                    int f2 = c2332Wk22.f(i);
                    i2 = d(f2, enumC6546pK1) == i ? f2 : f2 + 1;
                }
                C2332Wk2 c2332Wk23 = (C2332Wk2) this.d;
                if (c2332Wk23 == null) {
                    c2332Wk23 = null;
                }
                if (i2 >= c2332Wk23.b.f) {
                    return null;
                }
                return b(d(i2, enumC6546pK1), d(i2, EnumC6546pK1.N) + 1);
        }
    }

    @Override // defpackage.M0
    public final int[] c(int i) {
        int i2;
        switch (this.c) {
            case 0:
                String str = (String) this.a;
                if (str == null) {
                    str = null;
                }
                int length = str.length();
                if (length <= 0 || i <= 0) {
                    return null;
                }
                if (i > length) {
                    i = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        breakIterator = null;
                    }
                    if (breakIterator.isBoundary(i)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.d;
                        if (breakIterator2 == null) {
                            breakIterator2 = null;
                        }
                        int preceding = breakIterator2.preceding(i);
                        if (preceding == -1) {
                            return null;
                        }
                        return b(preceding, i);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        breakIterator3 = null;
                    }
                    i = breakIterator3.preceding(i);
                } while (i != -1);
                return null;
            case 1:
                String str2 = (String) this.a;
                if (str2 == null) {
                    str2 = null;
                }
                int length2 = str2.length();
                if (length2 <= 0 || i <= 0) {
                    return null;
                }
                if (i > length2) {
                    i = length2;
                }
                while (i > 0 && !g(i - 1) && !f(i)) {
                    BreakIterator breakIterator4 = (BreakIterator) this.d;
                    if (breakIterator4 == null) {
                        breakIterator4 = null;
                    }
                    i = breakIterator4.preceding(i);
                    if (i == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.d;
                if (breakIterator5 == null) {
                    breakIterator5 = null;
                }
                int preceding2 = breakIterator5.preceding(i);
                if (preceding2 == -1 || !g(preceding2)) {
                    return null;
                }
                if (preceding2 == 0 || !g(preceding2 - 1)) {
                    return b(preceding2, i);
                }
                return null;
            default:
                String str3 = (String) this.a;
                if (str3 == null) {
                    str3 = null;
                }
                if (str3.length() <= 0 || i <= 0) {
                    return null;
                }
                String str4 = (String) this.a;
                if (str4 == null) {
                    str4 = null;
                }
                int length3 = str4.length();
                EnumC6546pK1 enumC6546pK1 = EnumC6546pK1.N;
                if (i > length3) {
                    C2332Wk2 c2332Wk2 = (C2332Wk2) this.d;
                    if (c2332Wk2 == null) {
                        c2332Wk2 = null;
                    }
                    String str5 = (String) this.a;
                    if (str5 == null) {
                        str5 = null;
                    }
                    i2 = c2332Wk2.f(str5.length());
                } else {
                    C2332Wk2 c2332Wk22 = (C2332Wk2) this.d;
                    if (c2332Wk22 == null) {
                        c2332Wk22 = null;
                    }
                    int f2 = c2332Wk22.f(i);
                    i2 = d(f2, enumC6546pK1) + 1 == i ? f2 : f2 - 1;
                }
                if (i2 < 0) {
                    return null;
                }
                return b(d(i2, EnumC6546pK1.O), d(i2, enumC6546pK1) + 1);
        }
    }

    public int d(int i, EnumC6546pK1 enumC6546pK1) {
        C2332Wk2 c2332Wk2 = (C2332Wk2) this.d;
        if (c2332Wk2 == null) {
            c2332Wk2 = null;
        }
        int i2 = c2332Wk2.i(i);
        C2332Wk2 c2332Wk22 = (C2332Wk2) this.d;
        if (c2332Wk22 == null) {
            c2332Wk22 = null;
        }
        if (enumC6546pK1 != c2332Wk22.j(i2)) {
            C2332Wk2 c2332Wk23 = (C2332Wk2) this.d;
            return (c2332Wk23 != null ? c2332Wk23 : null).i(i);
        }
        return (((C2332Wk2) this.d) != null ? r5 : null).e(i, false) - 1;
    }

    public void e(String str) {
        switch (this.c) {
            case 0:
                this.a = str;
                BreakIterator breakIterator = (BreakIterator) this.d;
                if (breakIterator == null) {
                    breakIterator = null;
                }
                breakIterator.setText(str);
                return;
            default:
                this.a = str;
                BreakIterator breakIterator2 = (BreakIterator) this.d;
                if (breakIterator2 == null) {
                    breakIterator2 = null;
                }
                breakIterator2.setText(str);
                return;
        }
    }

    public boolean f(int i) {
        if (i > 0 && g(i - 1)) {
            String str = (String) this.a;
            if (str == null) {
                str = null;
            }
            if (i == str.length() || !g(i)) {
                return true;
            }
        }
        return false;
    }

    public boolean g(int i) {
        if (i < 0) {
            return false;
        }
        String str = (String) this.a;
        if (str == null) {
            str = null;
        }
        if (i >= str.length()) {
            return false;
        }
        String str2 = (String) this.a;
        return Character.isLetterOrDigit((str2 != null ? str2 : null).codePointAt(i));
    }
}
