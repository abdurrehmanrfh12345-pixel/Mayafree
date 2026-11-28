package defpackage;

import android.content.SharedPreferences;
import java.util.Set;

/* renamed from: v80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7996v80 {
    public static final C0767Hj0 b = new C0767Hj0(28);
    public static volatile C7996v80 c;
    public final SharedPreferences a;

    public C7996v80(SharedPreferences sharedPreferences) {
        this.a = sharedPreferences;
    }

    public final Set a() {
        M30 m30 = M30.N;
        Set<String> stringSet = this.a.getStringSet("app_lock_pkgs", m30);
        return stringSet != null ? SK.t0(stringSet) : m30;
    }

    public final EnumC7496t80 b() {
        UG ug = EnumC7496t80.P;
        String string = this.a.getString("relock", null);
        ug.getClass();
        return UG.F(string);
    }

    public final void c(int i, int i2) {
        this.a.edit().putInt("hello_from", BU2.l(i, 0, 23)).putInt("hello_to", BU2.l(i2, 1, 24)).apply();
    }
}
