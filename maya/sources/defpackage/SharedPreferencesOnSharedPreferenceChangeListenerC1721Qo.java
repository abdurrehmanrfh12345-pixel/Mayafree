package defpackage;

import android.content.SharedPreferences;
import java.util.Locale;

/* renamed from: Qo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class SharedPreferencesOnSharedPreferenceChangeListenerC1721Qo implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ InterfaceC0751Hf0 b;

    public /* synthetic */ SharedPreferencesOnSharedPreferenceChangeListenerC1721Qo(AbstractC5016jD0 abstractC5016jD0, int i) {
        this.a = i;
        this.b = abstractC5016jD0;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        Object rk1;
        String obj;
        switch (this.a) {
            case 0:
                ((InterfaceC0439Ef0) this.b).a();
                return;
            default:
                if (str != null && str.hashCode() == 3357091 && str.equals("mode")) {
                    P61 p61 = null;
                    try {
                        rk1 = sharedPreferences.getString("mode", null);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    String str2 = (String) rk1;
                    P61 p612 = P61.O;
                    if (str2 != null && (obj = AbstractC1564Pa2.s0(str2).toString()) != null) {
                        String lowerCase = obj.toLowerCase(Locale.ROOT);
                        P61[] values = P61.values();
                        int length = values.length;
                        int i = 0;
                        while (true) {
                            if (i < length) {
                                P61 p613 = values[i];
                                if (TX2.b(p613.N, lowerCase)) {
                                    p61 = p613;
                                } else {
                                    i++;
                                }
                            }
                        }
                        if (p61 != null) {
                            p612 = p61;
                        }
                    }
                    ((InterfaceC0543Ff0) this.b).l(p612);
                    return;
                }
                return;
        }
    }
}
