package defpackage;

import android.graphics.Typeface;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: Pd0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1574Pd0 {
    public static final C1574Pd0 a = new Object();
    public static final Map b = CP0.f(new C1727Qp1(SV0.V, AbstractC0223Cd0.P), new C1727Qp1(SV0.W, AbstractC0223Cd0.Q), new C1727Qp1(SV0.X, AbstractC0223Cd0.R));
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [RK1] */
    public static Typeface a(SV0 sv0) {
        List list;
        Typeface typeface;
        Typeface rk1;
        int ordinal = sv0.ordinal();
        if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
            list = H30.N;
        } else if (ordinal == 3) {
            list = TK.m("/system/fonts/NotoSerif-Regular.ttf", "/system/fonts/Roboto-Serif.ttf");
        } else if (ordinal == 4) {
            list = TK.m("/system/fonts/DroidSansMono.ttf", "/system/fonts/CutiveMono.ttf", "/system/fonts/RobotoMono-Regular.ttf");
        } else {
            if (ordinal != 5) {
                throw new RuntimeException();
            }
            list = TK.m("/system/fonts/DancingScript-Regular.ttf", "/system/fonts/ComingSoon.ttf");
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            File file = new File((String) it.next());
            if (file.exists()) {
                try {
                    rk1 = Typeface.createFromFile(file);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                typeface = rk1 instanceof RK1 ? null : rk1;
                if (typeface != null) {
                    break;
                }
            }
        }
        return typeface;
    }
}
