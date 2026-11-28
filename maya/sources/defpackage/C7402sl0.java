package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: sl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7402sl0 {
    public static final L62 a = new L62(ZK.b);
    public static final C0021Ae2 b = new C0021Ae2(C1378Ng0.h0);
    public static final C0021Ae2 c = new C0021Ae2(C1378Ng0.j0);
    public static final C0021Ae2 d = new C0021Ae2(C1378Ng0.k0);
    public static final C0021Ae2 e = new C0021Ae2(C1378Ng0.m0);
    public static final C0021Ae2 f = new C0021Ae2(C1378Ng0.f0);
    public static final C0021Ae2 g = new C0021Ae2(C1378Ng0.g0);
    public static final C0021Ae2 h = new C0021Ae2(C1378Ng0.i0);
    public static final C0021Ae2 i = new C0021Ae2(C1378Ng0.n0);
    public static final C0021Ae2 j = new C0021Ae2(C1378Ng0.l0);

    public static final String a(float f2, float f3, float f4) {
        return "M" + (f2 - f4) + "," + f3 + "a" + f4 + "," + f4 + " 0 1,0 " + (2 * f4) + ",0a" + f4 + "," + f4 + " 0 1,0 " + ((-2) * f4) + ",0z";
    }

    public static final void b(C1750Qv0 c1750Qv0, String str) {
        int i2 = AbstractC8936yt2.a;
        List list = H30.N;
        if (str != null) {
            C7700tx0 c7700tx0 = new C7700tx0(12);
            ArrayList arrayList = (ArrayList) c7700tx0.O;
            if (arrayList == null) {
                arrayList = new ArrayList();
                c7700tx0.O = arrayList;
            } else {
                arrayList.clear();
            }
            c7700tx0.G(str, arrayList);
            List list2 = (ArrayList) c7700tx0.O;
            if (list2 != null) {
                list = list2;
            }
        }
        C1750Qv0.a(c1750Qv0, list, null, a, 0.0f, null, 0.0f, 0.0f, 0, 0, 0.0f, 16374);
    }

    public static final void c(C1750Qv0 c1750Qv0, String str, float f2) {
        int i2 = AbstractC8936yt2.a;
        List list = H30.N;
        if (str != null) {
            C7700tx0 c7700tx0 = new C7700tx0(12);
            ArrayList arrayList = (ArrayList) c7700tx0.O;
            if (arrayList == null) {
                arrayList = new ArrayList();
                c7700tx0.O = arrayList;
            } else {
                arrayList.clear();
            }
            c7700tx0.G(str, arrayList);
            List list2 = (ArrayList) c7700tx0.O;
            if (list2 != null) {
                list = list2;
            }
        }
        C1750Qv0.a(c1750Qv0, list, null, null, 0.0f, a, 0.0f, f2, 1, 1, 0.0f, 15446);
    }
}
