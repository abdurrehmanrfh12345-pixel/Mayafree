package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public final class N20 {
    public static final C1779Rc1 b = new C1779Rc1(26);
    public static volatile N20 c;
    public final C0021Ae2 a;

    public N20(Context context) {
        this.a = new C0021Ae2(new M20(context, this));
    }

    public final L20 a() {
        String string = b().getString("address", "");
        if (string == null) {
            string = "";
        }
        String obj = AbstractC1564Pa2.s0(string).toString();
        String string2 = b().getString("password", "");
        String str = string2 == null ? "" : string2;
        String string3 = b().getString("sender_name", "");
        if (string3 == null) {
            string3 = "";
        }
        String obj2 = AbstractC1564Pa2.s0(string3).toString();
        String string4 = b().getString("host", "");
        if (string4 == null) {
            string4 = "";
        }
        String obj3 = AbstractC1564Pa2.s0(string4).toString();
        int i = b().getInt("port", 0);
        String string5 = b().getString("signature", "");
        return new L20(i, obj, str, obj2, obj3, string5 == null ? "" : string5);
    }

    public final SharedPreferences b() {
        return (SharedPreferences) this.a.getValue();
    }
}
