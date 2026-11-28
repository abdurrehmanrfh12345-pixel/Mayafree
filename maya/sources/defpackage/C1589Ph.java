package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.MayaApplication;
import java.util.Iterator;
import java.util.List;

/* renamed from: Ph, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1589Ph {
    public static final C1589Ph a = new Object();
    public static final C3419cq1 b;
    public static final C3419cq1 c;
    public static final C3419cq1 d;
    public static final C3419cq1 e;
    public static final C3419cq1 f;
    public static volatile boolean g;

    /* JADX WARN: Type inference failed for: r0v0, types: [Ph, java.lang.Object] */
    static {
        O31 o31 = AbstractC2985b61.b;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        b = AbstractC6217o03.g(o31, c7562tO2);
        SV0.Q.getClass();
        c = AbstractC6217o03.g(SV0.R, c7562tO2);
        Z51.R.getClass();
        d = AbstractC6217o03.g(Z51.S, c7562tO2);
        PV0.Q.getClass();
        e = AbstractC6217o03.g(PV0.R, c7562tO2);
        Y51.Q.getClass();
        f = AbstractC6217o03.g(Y51.R, c7562tO2);
    }

    public static PV0 b() {
        return (PV0) e.getValue();
    }

    public static O31 c() {
        return (O31) b.getValue();
    }

    public static Y51 d() {
        return (Y51) f.getValue();
    }

    public static Z51 e() {
        return (Z51) d.getValue();
    }

    public static void f(Context context, String str, String str2) {
        try {
            context.getApplicationContext().getSharedPreferences("maya_theme", 0).edit().putString(str, str2).apply();
        } catch (Throwable unused) {
        }
    }

    public final void a() {
        Object obj;
        Object obj2;
        if (g) {
            return;
        }
        synchronized (this) {
            if (g) {
                return;
            }
            g = true;
            Context context = MayaApplication.N;
            Context context2 = MayaApplication.N;
            if (context2 == null) {
                return;
            }
            try {
                SharedPreferences sharedPreferences = context2.getSharedPreferences("maya_theme", 0);
                if (!sharedPreferences.getBoolean("clay_moved_v1", false)) {
                    SharedPreferences.Editor putString = sharedPreferences.edit().putString("palette", AbstractC2985b61.b.a);
                    Y51.Q.getClass();
                    SharedPreferences.Editor putString2 = putString.putString("surface_style", Y51.R.N);
                    SV0.Q.getClass();
                    putString2.putString("font", SV0.R.N).putBoolean("clay_moved_v1", true).apply();
                }
                List list = AbstractC2985b61.a;
                Object obj3 = null;
                b.setValue(AbstractC2985b61.a(sharedPreferences.getString("palette", null)));
                C0779Hm0 c0779Hm0 = SV0.Q;
                String string = sharedPreferences.getString("font", null);
                c0779Hm0.getClass();
                Iterator it = SV0.Z.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        if (TX2.b(((SV0) obj).N, string)) {
                            break;
                        }
                    }
                }
                SV0 sv0 = (SV0) obj;
                if (sv0 == null) {
                    sv0 = SV0.R;
                }
                c.setValue(sv0);
                C5435kt0 c5435kt0 = Z51.R;
                String string2 = sharedPreferences.getString("text_scale", null);
                c5435kt0.getClass();
                d.setValue(C5435kt0.j(string2));
                C0555Fi0 c0555Fi0 = PV0.Q;
                String string3 = sharedPreferences.getString("corners", null);
                c0555Fi0.getClass();
                Iterator it2 = PV0.T.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj2 = null;
                        break;
                    } else {
                        obj2 = it2.next();
                        if (TX2.b(((PV0) obj2).N, string3)) {
                            break;
                        }
                    }
                }
                PV0 pv0 = (PV0) obj2;
                if (pv0 == null) {
                    pv0 = PV0.R;
                }
                e.setValue(pv0);
                C3180bt0 c3180bt0 = Y51.Q;
                String string4 = sharedPreferences.getString("surface_style", null);
                c3180bt0.getClass();
                Iterator it3 = Y51.W.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next = it3.next();
                    if (TX2.b(((Y51) next).N, string4)) {
                        obj3 = next;
                        break;
                    }
                }
                Y51 y51 = (Y51) obj3;
                if (y51 == null) {
                    y51 = Y51.R;
                }
                f.setValue(y51);
            } catch (Throwable unused) {
            }
        }
    }
}
