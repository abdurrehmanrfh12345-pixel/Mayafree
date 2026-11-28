package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Set;

/* renamed from: fJ0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C4038fJ0 extends AbstractMap implements Serializable {
    public static final C4528hG0 U = new C4528hG0(5);
    public final Comparator N;
    public C3787eJ0 O;
    public int P;
    public int Q;
    public final C3787eJ0 R;
    public C3537dJ0 S;
    public C3537dJ0 T;

    public C4038fJ0() {
        C4528hG0 c4528hG0 = U;
        this.P = 0;
        this.Q = 0;
        this.R = new C3787eJ0();
        this.N = c4528hG0;
    }

    public final C3787eJ0 a(Object obj, boolean z) {
        int i;
        C3787eJ0 c3787eJ0;
        C3787eJ0 c3787eJ02 = this.O;
        C4528hG0 c4528hG0 = U;
        Comparator comparator = this.N;
        if (c3787eJ02 != null) {
            Comparable comparable = comparator == c4528hG0 ? (Comparable) obj : null;
            while (true) {
                Object obj2 = c3787eJ02.S;
                i = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (i == 0) {
                    return c3787eJ02;
                }
                C3787eJ0 c3787eJ03 = i < 0 ? c3787eJ02.O : c3787eJ02.P;
                if (c3787eJ03 == null) {
                    break;
                }
                c3787eJ02 = c3787eJ03;
            }
        } else {
            i = 0;
        }
        if (!z) {
            return null;
        }
        C3787eJ0 c3787eJ04 = this.R;
        if (c3787eJ02 != null) {
            c3787eJ0 = new C3787eJ0(c3787eJ02, obj, c3787eJ04, c3787eJ04.R);
            if (i < 0) {
                c3787eJ02.O = c3787eJ0;
            } else {
                c3787eJ02.P = c3787eJ0;
            }
            b(c3787eJ02, true);
        } else {
            if (comparator == c4528hG0 && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            c3787eJ0 = new C3787eJ0(c3787eJ02, obj, c3787eJ04, c3787eJ04.R);
            this.O = c3787eJ0;
        }
        this.P++;
        this.Q++;
        return c3787eJ0;
    }

    public final void b(C3787eJ0 c3787eJ0, boolean z) {
        while (c3787eJ0 != null) {
            C3787eJ0 c3787eJ02 = c3787eJ0.O;
            C3787eJ0 c3787eJ03 = c3787eJ0.P;
            int i = c3787eJ02 != null ? c3787eJ02.U : 0;
            int i2 = c3787eJ03 != null ? c3787eJ03.U : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                C3787eJ0 c3787eJ04 = c3787eJ03.O;
                C3787eJ0 c3787eJ05 = c3787eJ03.P;
                int i4 = (c3787eJ04 != null ? c3787eJ04.U : 0) - (c3787eJ05 != null ? c3787eJ05.U : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    e(c3787eJ0);
                } else {
                    f(c3787eJ03);
                    e(c3787eJ0);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                C3787eJ0 c3787eJ06 = c3787eJ02.O;
                C3787eJ0 c3787eJ07 = c3787eJ02.P;
                int i5 = (c3787eJ06 != null ? c3787eJ06.U : 0) - (c3787eJ07 != null ? c3787eJ07.U : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    f(c3787eJ0);
                } else {
                    e(c3787eJ02);
                    f(c3787eJ0);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                c3787eJ0.U = i + 1;
                if (z) {
                    return;
                }
            } else {
                c3787eJ0.U = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            c3787eJ0 = c3787eJ0.N;
        }
    }

    public final void c(C3787eJ0 c3787eJ0, boolean z) {
        C3787eJ0 c3787eJ02;
        C3787eJ0 c3787eJ03;
        int i;
        if (z) {
            C3787eJ0 c3787eJ04 = c3787eJ0.R;
            c3787eJ04.Q = c3787eJ0.Q;
            c3787eJ0.Q.R = c3787eJ04;
        }
        C3787eJ0 c3787eJ05 = c3787eJ0.O;
        C3787eJ0 c3787eJ06 = c3787eJ0.P;
        C3787eJ0 c3787eJ07 = c3787eJ0.N;
        int i2 = 0;
        if (c3787eJ05 == null || c3787eJ06 == null) {
            if (c3787eJ05 != null) {
                d(c3787eJ0, c3787eJ05);
                c3787eJ0.O = null;
            } else if (c3787eJ06 != null) {
                d(c3787eJ0, c3787eJ06);
                c3787eJ0.P = null;
            } else {
                d(c3787eJ0, null);
            }
            b(c3787eJ07, false);
            this.P--;
            this.Q++;
            return;
        }
        if (c3787eJ05.U > c3787eJ06.U) {
            C3787eJ0 c3787eJ08 = c3787eJ05.P;
            while (true) {
                C3787eJ0 c3787eJ09 = c3787eJ08;
                c3787eJ03 = c3787eJ05;
                c3787eJ05 = c3787eJ09;
                if (c3787eJ05 == null) {
                    break;
                } else {
                    c3787eJ08 = c3787eJ05.P;
                }
            }
        } else {
            C3787eJ0 c3787eJ010 = c3787eJ06.O;
            while (true) {
                c3787eJ02 = c3787eJ06;
                c3787eJ06 = c3787eJ010;
                if (c3787eJ06 == null) {
                    break;
                } else {
                    c3787eJ010 = c3787eJ06.O;
                }
            }
            c3787eJ03 = c3787eJ02;
        }
        c(c3787eJ03, false);
        C3787eJ0 c3787eJ011 = c3787eJ0.O;
        if (c3787eJ011 != null) {
            i = c3787eJ011.U;
            c3787eJ03.O = c3787eJ011;
            c3787eJ011.N = c3787eJ03;
            c3787eJ0.O = null;
        } else {
            i = 0;
        }
        C3787eJ0 c3787eJ012 = c3787eJ0.P;
        if (c3787eJ012 != null) {
            i2 = c3787eJ012.U;
            c3787eJ03.P = c3787eJ012;
            c3787eJ012.N = c3787eJ03;
            c3787eJ0.P = null;
        }
        c3787eJ03.U = Math.max(i, i2) + 1;
        d(c3787eJ0, c3787eJ03);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.O = null;
        this.P = 0;
        this.Q++;
        C3787eJ0 c3787eJ0 = this.R;
        c3787eJ0.R = c3787eJ0;
        c3787eJ0.Q = c3787eJ0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        C3787eJ0 c3787eJ0 = null;
        if (obj != null) {
            try {
                c3787eJ0 = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return c3787eJ0 != null;
    }

    public final void d(C3787eJ0 c3787eJ0, C3787eJ0 c3787eJ02) {
        C3787eJ0 c3787eJ03 = c3787eJ0.N;
        c3787eJ0.N = null;
        if (c3787eJ02 != null) {
            c3787eJ02.N = c3787eJ03;
        }
        if (c3787eJ03 == null) {
            this.O = c3787eJ02;
        } else if (c3787eJ03.O == c3787eJ0) {
            c3787eJ03.O = c3787eJ02;
        } else {
            c3787eJ03.P = c3787eJ02;
        }
    }

    public final void e(C3787eJ0 c3787eJ0) {
        C3787eJ0 c3787eJ02 = c3787eJ0.O;
        C3787eJ0 c3787eJ03 = c3787eJ0.P;
        C3787eJ0 c3787eJ04 = c3787eJ03.O;
        C3787eJ0 c3787eJ05 = c3787eJ03.P;
        c3787eJ0.P = c3787eJ04;
        if (c3787eJ04 != null) {
            c3787eJ04.N = c3787eJ0;
        }
        d(c3787eJ0, c3787eJ03);
        c3787eJ03.O = c3787eJ0;
        c3787eJ0.N = c3787eJ03;
        int max = Math.max(c3787eJ02 != null ? c3787eJ02.U : 0, c3787eJ04 != null ? c3787eJ04.U : 0) + 1;
        c3787eJ0.U = max;
        c3787eJ03.U = Math.max(max, c3787eJ05 != null ? c3787eJ05.U : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C3537dJ0 c3537dJ0 = this.S;
        if (c3537dJ0 != null) {
            return c3537dJ0;
        }
        C3537dJ0 c3537dJ02 = new C3537dJ0(this, 0);
        this.S = c3537dJ02;
        return c3537dJ02;
    }

    public final void f(C3787eJ0 c3787eJ0) {
        C3787eJ0 c3787eJ02 = c3787eJ0.O;
        C3787eJ0 c3787eJ03 = c3787eJ0.P;
        C3787eJ0 c3787eJ04 = c3787eJ02.O;
        C3787eJ0 c3787eJ05 = c3787eJ02.P;
        c3787eJ0.O = c3787eJ05;
        if (c3787eJ05 != null) {
            c3787eJ05.N = c3787eJ0;
        }
        d(c3787eJ0, c3787eJ02);
        c3787eJ02.P = c3787eJ0;
        c3787eJ0.N = c3787eJ02;
        int max = Math.max(c3787eJ03 != null ? c3787eJ03.U : 0, c3787eJ05 != null ? c3787eJ05.U : 0) + 1;
        c3787eJ0.U = max;
        c3787eJ02.U = Math.max(max, c3787eJ04 != null ? c3787eJ04.U : 0) + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        C3787eJ0 c3787eJ0;
        if (obj != null) {
            try {
                c3787eJ0 = a(obj, false);
            } catch (ClassCastException unused) {
            }
            if (c3787eJ0 == null) {
                return c3787eJ0.T;
            }
            return null;
        }
        c3787eJ0 = null;
        if (c3787eJ0 == null) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C3537dJ0 c3537dJ0 = this.T;
        if (c3537dJ0 != null) {
            return c3537dJ0;
        }
        C3537dJ0 c3537dJ02 = new C3537dJ0(this, 1);
        this.T = c3537dJ02;
        return c3537dJ02;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        C3787eJ0 a = a(obj, true);
        Object obj3 = a.T;
        a.T = obj2;
        return obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object remove(Object obj) {
        C3787eJ0 c3787eJ0;
        if (obj != null) {
            try {
                c3787eJ0 = a(obj, false);
            } catch (ClassCastException unused) {
            }
            if (c3787eJ0 != null) {
                c(c3787eJ0, true);
            }
            if (c3787eJ0 == null) {
                return c3787eJ0.T;
            }
            return null;
        }
        c3787eJ0 = null;
        if (c3787eJ0 != null) {
        }
        if (c3787eJ0 == null) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.P;
    }
}
