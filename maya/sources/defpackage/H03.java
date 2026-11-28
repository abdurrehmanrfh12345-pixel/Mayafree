package defpackage;

import android.opengl.Matrix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class H03 {
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C8317wQ a(List list) {
        C2498Ya0 f = XT1.f(new C6390oi(list, 1), new C8067vQ());
        KL a = AbstractC6467p03.a(EG.p0, EG.q0);
        List n = XT1.n(f);
        XK.v(n, a);
        Iterator it = ((ArrayList) n).iterator();
        while (true) {
            boolean z = false;
            C7817uQ c7817uQ = null;
            while (true) {
                long j = 0;
                while (it.hasNext()) {
                    C7817uQ c7817uQ2 = (C7817uQ) it.next();
                    String str = c7817uQ2.i;
                    switch (str.hashCode()) {
                        case -1010146767:
                            if (str.equals("opt_in")) {
                                z = false;
                                j = 0;
                                c7817uQ = c7817uQ2;
                            }
                        case -934343034:
                            if (!str.equals("revoke")) {
                            }
                            break;
                        case -816381297:
                            if (str.equals("forced_downgrade")) {
                                if (!z) {
                                    j = c7817uQ2.e;
                                }
                                z = true;
                            }
                        case 1485777349:
                            if (!str.equals("review_cleared")) {
                            }
                            break;
                    }
                    while (it.hasNext()) {
                    }
                }
                return new C8317wQ(c7817uQ, z, j);
                z = false;
            }
        }
    }

    public static int b(String str) {
        if (str.length() != 2) {
            return -1;
        }
        int lowerCase = Character.toLowerCase(str.charAt(0)) - 'a';
        int charAt = str.charAt(1) - '1';
        if (lowerCase < 0 || lowerCase >= 8 || charAt < 0 || charAt >= 8) {
            return -1;
        }
        return (charAt * 8) + lowerCase;
    }

    public static void c(float[] fArr, float f) {
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
        Matrix.rotateM(fArr, 0, f, 0.0f, 0.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
    }

    public static void d(float[] fArr) {
        Matrix.translateM(fArr, 0, 0.0f, 0.5f, 0.0f);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.0f, -0.5f, 0.0f);
    }
}
