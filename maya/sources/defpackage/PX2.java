package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class PX2 {
    public static final int a(int i, C2199Vd1 c2199Vd1) {
        int i2 = c2199Vd1.P - 1;
        int i3 = 0;
        while (i3 < i2) {
            int i4 = ((i2 - i3) / 2) + i3;
            Object[] objArr = c2199Vd1.N;
            int i5 = ((C2698Zy0) objArr[i4]).a;
            if (i5 != i) {
                if (i5 < i) {
                    i3 = i4 + 1;
                    if (i < ((C2698Zy0) objArr[i3]).a) {
                    }
                } else {
                    i2 = i4 - 1;
                }
            }
            return i4;
        }
        return i3;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public static defpackage.OX2 b(defpackage.C8683xt r24, java.lang.String r25, java.lang.String r26, int r27) {
        /*
            Method dump skipped, instructions count: 1322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.PX2.b(xt, java.lang.String, java.lang.String, int):OX2");
    }

    public static String c(String str) {
        List d0 = AbstractC1564Pa2.d0(str.replace('\n', ' ').replace('\r', ' ').replace('\t', ' '), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return SK.R(arrayList, " ", null, null, null, 62);
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : AbstractC1564Pa2.d0(str.replace('\r', '\n'), new char[]{';', '\n'}, 0, 6)) {
            int K = AbstractC1564Pa2.K(str2, '=', 0, false, 6);
            if (K <= 0) {
                K = AbstractC1564Pa2.K(str2, ':', 0, false, 6);
            }
            if (K > 0) {
                String obj = AbstractC1564Pa2.s0(str2.substring(0, K)).toString();
                String obj2 = AbstractC1564Pa2.s0(str2.substring(K + 1)).toString();
                if (obj.length() > 0 && obj2.length() > 0) {
                    arrayList.add(new C1727Qp1(obj, obj2));
                }
            }
        }
        return arrayList;
    }
}
