package defpackage;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: eO2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3809eO2 {
    public static final C3809eO2 c = new C3809eO2();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final CP a = new CP(3);

    public final FO2 a(Class cls) {
        Charset charset = XM2.a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        FO2 fo2 = (FO2) concurrentHashMap.get(cls);
        if (fo2 == null) {
            CP cp = this.a;
            cp.getClass();
            q13 q13Var = KO2.a;
            IM2.class.isAssignableFrom(cls);
            C4813iO2 g = ((C1121Kt2) cp.O).g(cls);
            if ((g.d & 2) == 2) {
                q13 q13Var2 = KO2.a;
                C7562tO2 c7562tO2 = AbstractC5555lM2.a;
                fo2 = new WN2(q13Var2, g.a);
            } else {
                int i = AbstractC2807aO2.a;
                int i2 = AbstractC7058rN2.a;
                q13 q13Var3 = KO2.a;
                C7562tO2 c7562tO22 = g.b() + (-1) != 1 ? AbstractC5555lM2.a : null;
                int i3 = EN2.a;
                fo2 = TN2.v(g, q13Var3, c7562tO22);
            }
            FO2 fo22 = (FO2) concurrentHashMap.putIfAbsent(cls, fo2);
            if (fo22 != null) {
                return fo22;
            }
        }
        return fo2;
    }
}
