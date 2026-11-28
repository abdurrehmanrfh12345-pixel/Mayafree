package defpackage;

/* loaded from: classes2.dex */
public abstract class EV {
    public static final InterfaceC6842qW a;

    static {
        String str;
        C2646Zl0 c2646Zl0;
        int i = AbstractC2100Ue2.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            RV rv = AbstractC7349sY.a;
            C2646Zl0 c2646Zl02 = AbstractC5315kP0.a;
            C2646Zl0 c2646Zl03 = c2646Zl02.R;
            c2646Zl0 = !(c2646Zl02 instanceof InterfaceC6842qW) ? DV.V : c2646Zl02;
        } else {
            c2646Zl0 = DV.V;
        }
        a = c2646Zl0;
    }
}
