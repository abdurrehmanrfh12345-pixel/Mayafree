package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.getmaya.android.MainActivity;
import com.getmaya.android.core.MayaForegroundService;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* renamed from: ls, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5680ls extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C5680ls(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.a) {
            case 0:
                ((C1305Mo) this.b).f(intent);
                return;
            case 1:
                try {
                    HX.a((HX) this.b, intent);
                    return;
                } catch (Exception unused) {
                    intent.getAction();
                    return;
                }
            case 2:
                String action = intent.getAction();
                if (action != null) {
                    int hashCode = action.hashCode();
                    if (hashCode == -2128145023) {
                        if (action.equals("android.intent.action.SCREEN_OFF")) {
                            C8246w80.a.d();
                            return;
                        }
                        return;
                    }
                    if (hashCode == 823795052 && action.equals("android.intent.action.USER_PRESENT")) {
                        MayaForegroundService mayaForegroundService = (MayaForegroundService) this.b;
                        C3160bo0 c3160bo0 = MayaForegroundService.p5;
                        mayaForegroundService.getClass();
                        KX2.d(mayaForegroundService.N, null, 0, new C3465d11(mayaForegroundService, "owed", 2, null), 3);
                        C7996v80 F = C7996v80.b.F(mayaForegroundService.getApplicationContext());
                        Calendar calendar = Calendar.getInstance();
                        int i = calendar.get(11);
                        String format = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(calendar.getTime());
                        boolean z = F.a.getBoolean("hello_on", false);
                        int i2 = F.a.getInt("hello_from", 5);
                        int i3 = F.a.getInt("hello_to", 12);
                        String string = F.a.getString("hello_day", "");
                        String str = string != null ? string : "";
                        if (!z || str.equals(format) || i2 == i3) {
                            return;
                        }
                        if (i2 < i3) {
                            if (i2 > i || i >= i3) {
                                return;
                            }
                        } else if (i < i2 && i >= i3) {
                            return;
                        }
                        if (mayaForegroundService.O == null) {
                            F82 f82 = mayaForegroundService.c2;
                            if ((f82 == null || !f82.c()) && !mayaForegroundService.t0) {
                                F82 f822 = mayaForegroundService.x4;
                                if (f822 == null || !f822.c()) {
                                    C1310Mp0 c1310Mp0 = MainActivity.k0;
                                    if (MainActivity.l0) {
                                        return;
                                    }
                                    String str2 = AbstractC7381sg.a;
                                    if (AbstractC7381sg.d != null) {
                                        return;
                                    }
                                    mayaForegroundService.x4 = KX2.d(mayaForegroundService.N, null, 0, new YZ0(mayaForegroundService, F, format, i, null), 3);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                String action2 = intent.getAction();
                if (action2 != null) {
                    int hashCode2 = action2.hashCode();
                    C8162vn2 c8162vn2 = (C8162vn2) this.b;
                    if (hashCode2 == -1886648615) {
                        if (action2.equals("android.intent.action.ACTION_POWER_DISCONNECTED") && c8162vn2.e().b.getBoolean("unplug", true)) {
                            c8162vn2.d(EnumC0057An2.R);
                            return;
                        }
                        return;
                    }
                    if (hashCode2 == -1454123155) {
                        if (action2.equals("android.intent.action.SCREEN_ON")) {
                            c8162vn2.d(EnumC0057An2.P);
                            return;
                        }
                        return;
                    } else {
                        if (hashCode2 == 823795052 && action2.equals("android.intent.action.USER_PRESENT") && c8162vn2.e().a()) {
                            c8162vn2.d(EnumC0057An2.T);
                            return;
                        }
                        return;
                    }
                }
                return;
        }
    }
}
