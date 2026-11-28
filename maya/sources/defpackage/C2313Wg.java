package defpackage;

import android.content.SharedPreferences;
import java.util.Iterator;

/* renamed from: Wg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2313Wg {
    public static final C8356wZ2 b = new C8356wZ2(18);
    public static volatile C2313Wg c;
    public final SharedPreferences a;

    public C2313Wg(SharedPreferences sharedPreferences) {
        this.a = sharedPreferences;
    }

    public final EnumC7496t80 a() {
        String string = this.a.getString("relock", null);
        if (string == null) {
            return AbstractC2209Vg.d;
        }
        EnumC7496t80.P.getClass();
        return UG.F(string);
    }

    public final EnumC6882qg b() {
        C3841eW2 c3841eW2 = EnumC6882qg.O;
        Object obj = null;
        String string = this.a.getString("voice_mode", null);
        c3841eW2.getClass();
        Iterator it = EnumC6882qg.T.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (TX2.b(((EnumC6882qg) next).N, string)) {
                obj = next;
                break;
            }
        }
        EnumC6882qg enumC6882qg = (EnumC6882qg) obj;
        return enumC6882qg == null ? EnumC6882qg.P : enumC6882qg;
    }
}
