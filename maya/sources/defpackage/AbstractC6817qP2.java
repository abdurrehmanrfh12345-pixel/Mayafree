package defpackage;

/* renamed from: qP2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6817qP2 {
    public static final Object a = new Object();
    public static C1854Rv0 b;

    public static final void a(C8494x72 c8494x72) {
        int i = c8494x72.Q;
        int[] iArr = c8494x72.O;
        Object[] objArr = c8494x72.P;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != a) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        c8494x72.N = false;
        c8494x72.Q = i2;
    }

    public static EnumC5158jm2 b(String str) {
        int hashCode = str.hashCode();
        if (hashCode != 79201641) {
            if (hashCode != 79923350) {
                switch (hashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return EnumC5158jm2.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return EnumC5158jm2.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return EnumC5158jm2.TLS_1_3;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return EnumC5158jm2.TLS_1_0;
            }
        } else if (str.equals("SSLv3")) {
            return EnumC5158jm2.SSL_3_0;
        }
        throw new IllegalArgumentException("Unexpected TLS version: ".concat(str));
    }
}
