package defpackage;

import java.util.ConcurrentModificationException;

/* loaded from: classes.dex */
public abstract class NT2 {
    public static C1854Rv0 a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Type inference failed for: r0v2, types: [CS, java.lang.Object, QC1, DS] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r5v6, types: [Ef0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(TC1 tc1, D1 d1, CS cs) {
        ?? r0;
        int i;
        try {
            if (cs instanceof QC1) {
                QC1 qc1 = (QC1) cs;
                int i2 = qc1.S;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    qc1.S = i2 - Integer.MIN_VALUE;
                    r0 = qc1;
                    Object obj = r0.R;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = r0.S;
                    if (i != 0) {
                        LX2.c(obj);
                        if (r0.O.P(C1779Rc1.S) != tc1) {
                            throw new IllegalStateException("awaitClose() can only be invoked from the producer context".toString());
                        }
                        r0.getClass();
                        r0.Q = d1;
                        r0.S = 1;
                        C1865Ry c1865Ry = new C1865Ry(1, UX2.b(r0));
                        c1865Ry.w();
                        ((SC1) tc1).l(new AC0(c1865Ry, 2));
                        d1 = d1;
                        if (c1865Ry.u() == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ?? r5 = r0.Q;
                        LX2.c(obj);
                        d1 = r5;
                    }
                    d1.a();
                    return C0589Fq2.a;
                }
            }
            if (i != 0) {
            }
            d1.a();
            return C0589Fq2.a;
        } catch (Throwable th) {
            d1.a();
            throw th;
        }
        r0 = new DS(cs);
        Object obj2 = r0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = r0.S;
    }

    public static void b(String str) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("name is empty".toString());
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if ('!' > charAt || charAt >= 127) {
                throw new IllegalArgumentException(AbstractC1013Js2.i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str).toString());
            }
        }
    }

    public static void c(String str, String str2) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && (' ' > charAt || charAt >= 127)) {
                StringBuilder sb = new StringBuilder();
                sb.append(AbstractC1013Js2.i("Unexpected char %#04x at %d in %s value", Integer.valueOf(charAt), Integer.valueOf(i), str2));
                sb.append(AbstractC1013Js2.q(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    public static final int d(C5890mi c5890mi, Object obj, int i) {
        int i2 = c5890mi.P;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a2 = AbstractC3539dJ2.a(i2, i, c5890mi.N);
            if (a2 < 0 || TX2.b(obj, c5890mi.O[a2])) {
                return a2;
            }
            int i3 = a2 + 1;
            while (i3 < i2 && c5890mi.N[i3] == i) {
                if (TX2.b(obj, c5890mi.O[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a2 - 1; i4 >= 0 && c5890mi.N[i4] == i; i4--) {
                if (TX2.b(obj, c5890mi.O[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static C0675Gm0 e(String... strArr) {
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values".toString());
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr2.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArr2[i2];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null".toString());
            }
            strArr2[i2] = AbstractC1564Pa2.s0(str).toString();
        }
        int b = RT2.b(0, strArr2.length - 1, 2);
        if (b >= 0) {
            while (true) {
                String str2 = strArr2[i];
                String str3 = strArr2[i + 1];
                b(str2);
                c(str3, str2);
                if (i == b) {
                    break;
                }
                i += 2;
            }
        }
        return new C0675Gm0(strArr2);
    }
}
