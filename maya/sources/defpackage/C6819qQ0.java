package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import com.getmaya.android.assistant.MayaVoiceInteractionService;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* renamed from: qQ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6819qQ0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6819qQ0(Context context, int i) {
        super(0);
        this.O = i;
        this.P = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x01c5, code lost:
    
        if (r0 >= 2) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0285, code lost:
    
        if ((!defpackage.AbstractC2396Xa2.p(r5.g())) != false) goto L157;
     */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0294  */
    @Override // defpackage.InterfaceC0439Ef0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        Context context;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        List C;
        Intent registerReceiver;
        int currentThermalStatus;
        String rk1;
        Object rk12;
        Object rk13;
        int currentThermalStatus2;
        Object rk14;
        boolean z5 = false;
        switch (this.O) {
            case 0:
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                C3160bo0.C(this.P, "mera portfolio review karo");
                return C0589Fq2.a;
            case 1:
                C3160bo0 c3160bo02 = MayaForegroundService.p5;
                C3160bo0.C(this.P, "agle saat din ka content calendar banao");
                return C0589Fq2.a;
            case 2:
                C3160bo0 c3160bo03 = MayaForegroundService.p5;
                C3160bo0.C(this.P, "agle tees din ka content calendar banao");
                return C0589Fq2.a;
            case 3:
                C3160bo0 c3160bo04 = MayaForegroundService.p5;
                C3160bo0.C(this.P, "mere business ke liye aaj ke trend ideas nikalo");
                return C0589Fq2.a;
            case 4:
                C3160bo0 c3160bo05 = MayaForegroundService.p5;
                Context context2 = this.P;
                M92 m92 = MayaForegroundService.c7;
                Boolean bool = Boolean.FALSE;
                m92.getClass();
                m92.j(null, bool);
                try {
                    context2.startService(new Intent(context2, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ENGINE_SWITCH"));
                } catch (Throwable unused) {
                }
                return C0589Fq2.a;
            case 5:
                C3160bo0 c3160bo06 = MayaForegroundService.p5;
                KX2.d(MayaForegroundService.q5, null, 0, new ZV0(this.P.getApplicationContext(), null), 3);
                return C0589Fq2.a;
            case 6:
                C3160bo0 c3160bo07 = MayaForegroundService.p5;
                Context context3 = this.P;
                context3.startService(new Intent(context3, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.TOGGLE_MIC"));
                return C0589Fq2.a;
            case 7:
                C8139vi.a.d(this.P, "card");
                return C0589Fq2.a;
            case 8:
                C8139vi.a.a(this.P, "card");
                return C0589Fq2.a;
            case 9:
                C3160bo0 c3160bo08 = MayaForegroundService.p5;
                Context context4 = this.P;
                Iterable iterable = (Iterable) MayaForegroundService.X6.getValue();
                ArrayList arrayList = new ArrayList(UK.t(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((O71) it.next()).a));
                }
                Set t0 = SK.t0(arrayList);
                M92 m922 = MayaForegroundService.X6;
                H30 h30 = H30.N;
                m922.getClass();
                m922.j(null, h30);
                if (!t0.isEmpty()) {
                    Z71 l = Z71.r.l(context4);
                    synchronized (l.e) {
                        try {
                            List g = l.g();
                            int size = g.size();
                            YK.y(g, new P71(t0, 1));
                            if (g.size() != size) {
                                l.o(true);
                                Iterator it2 = t0.iterator();
                                while (it2.hasNext()) {
                                    l.g.a(((Number) it2.next()).longValue());
                                }
                                l.k(g);
                            }
                            g.size();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return C0589Fq2.a;
            case 10:
                context = this.P;
                try {
                    z = context.getApplicationContext().getSharedPreferences("maya_first_run", 0).getBoolean("setup_done", false);
                } catch (Exception unused2) {
                    z = false;
                }
                if (!z) {
                    try {
                        if (!IW1.g.d(context.getApplicationContext()).t()) {
                            break;
                        }
                        z2 = true;
                    } catch (Exception unused3) {
                        break;
                    }
                    z3 = RQ2.b(context, "android.permission.RECORD_AUDIO") != 0;
                    try {
                        z4 = ((PowerManager) context.getSystemService("power")).isIgnoringBatteryOptimizations(context.getPackageName());
                    } catch (Exception unused4) {
                        z4 = true;
                    }
                    if ((!z2 && z3 && z4) ? false : true) {
                        try {
                            context.getApplicationContext().getSharedPreferences("maya_first_run", 0).edit().putBoolean("setup_done", true).apply();
                        } catch (Throwable unused5) {
                        }
                    } else {
                        z5 = true;
                    }
                }
                return AbstractC6217o03.g(Boolean.valueOf(z5), C7562tO2.d0);
            case 11:
                AbstractC3599dY2.h(this.P, "https://getmaya.online/contact");
                return C0589Fq2.a;
            case 12:
                return IW1.g.d(this.P).e();
            case TYPE_UINT32_VALUE:
                return IW1.g.d(this.P).g();
            case TYPE_ENUM_VALUE:
                return IW1.g.d(this.P).p();
            case 15:
                boolean z6 = !((Collection) C2723a32.I.n(this.P).j.N.getValue()).isEmpty();
                Collection singletonList = z6 ? Collections.singletonList("smart_home_control") : H30.N;
                DC1 r = DC1.h.r(this.P);
                Set set = z6 ? M30.N : C3725e32.c;
                synchronized (r.c) {
                    C = C7562tO2.C(SK.q0(((LinkedHashMap) r.c()).values()), System.currentTimeMillis(), set);
                }
                return SK.d0(C, singletonList);
            case 16:
                C3494d81 c3494d81 = C3494d81.a;
                EnumC5732m41 enumC5732m41 = (EnumC5732m41) MayaForegroundService.E5.N.getValue();
                if (enumC5732m41 == EnumC5732m41.N || enumC5732m41 == EnumC5732m41.R) {
                    Context context5 = this.P;
                    if (!UG.Z(context5) && (registerReceiver = context5.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) != null) {
                        int intExtra = registerReceiver.getIntExtra("level", -1);
                        int intExtra2 = registerReceiver.getIntExtra("scale", 100);
                        int intExtra3 = registerReceiver.getIntExtra("status", -1);
                        boolean z7 = intExtra3 == 2 || intExtra3 == 5;
                        double intExtra4 = registerReceiver.getIntExtra("temperature", 0) / 10.0d;
                        if ((z7 || intExtra < 0 || intExtra2 <= 0 || (intExtra * 100) / intExtra2 >= 30) && intExtra4 < 40.0d) {
                            PowerManager powerManager = (PowerManager) context5.getSystemService("power");
                            if (!powerManager.isPowerSaveMode() || z7) {
                                if (Build.VERSION.SDK_INT >= 29) {
                                    currentThermalStatus = powerManager.getCurrentThermalStatus();
                                    break;
                                }
                                z5 = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z5);
            case TYPE_SINT32_VALUE:
                return YJ2.a(this.P);
            case TYPE_SINT64_VALUE:
                return C1080Kj1.a(C1080Kj1.a, this.P);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C1080Kj1 c1080Kj1 = C1080Kj1.a;
                Object obj = "0";
                try {
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                    rk1 = runningAppProcessInfo.importance <= 100 ? "1" : "0";
                } catch (Throwable th2) {
                    rk1 = new RK1(th2);
                }
                if (rk1 instanceof RK1) {
                    rk1 = "-";
                }
                String str = (String) rk1;
                Object systemService = this.P.getSystemService("power");
                PowerManager powerManager2 = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                if (powerManager2 != null) {
                    try {
                        if (powerManager2.isInteractive()) {
                            obj = "1";
                        }
                    } catch (Throwable th3) {
                        rk12 = new RK1(th3);
                    }
                }
                rk12 = obj;
                if (rk12 instanceof RK1) {
                    rk12 = "-";
                }
                String str2 = (String) rk12;
                try {
                    if (Build.VERSION.SDK_INT >= 29) {
                        if (powerManager2 != null) {
                            currentThermalStatus2 = powerManager2.getCurrentThermalStatus();
                            rk13 = Integer.valueOf(currentThermalStatus2).toString();
                            if (rk13 == null) {
                            }
                        }
                        rk13 = "-";
                    } else {
                        rk13 = "-1";
                    }
                } catch (Throwable th4) {
                    rk13 = new RK1(th4);
                }
                Object obj2 = rk13 instanceof RK1 ? "-" : rk13;
                StringBuilder o = AbstractC8195vw.o("fg=", str, " screen=", str2, " thermal=");
                o.append((String) obj2);
                return o.toString();
            case 20:
                Intent intent = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
                Context context6 = this.P;
                if (!AbstractC4040fJ2.f(context6, intent)) {
                    AbstractC4040fJ2.a(context6);
                }
                return C0589Fq2.a;
            case 21:
                AbstractC4040fJ2.g(this.P);
                return C0589Fq2.a;
            case 22:
                C6383og0 c6383og0 = C6383og0.a;
                C6383og0.f(this.P, C5501l90.p0);
                return C0589Fq2.a;
            case 23:
                Context context7 = this.P;
                try {
                    context7.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context7.getPackageName(), null)).addFlags(268435456));
                } catch (Throwable unused6) {
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                P80 p80 = Y80.a;
                Y80.d(this.P);
                return C0589Fq2.a;
            case 25:
                AbstractC3599dY2.h(this.P, "https://aistudio.google.com/apikey");
                return C0589Fq2.a;
            case 26:
                AbstractC4040fJ2.g(this.P);
                return C0589Fq2.a;
            case 27:
                Object obj3 = C0589Fq2.a;
                Context context8 = this.P;
                Intent intent2 = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
                C8356wZ2.E("system screen");
                try {
                    context8.startActivity(intent2.addFlags(268435456));
                    rk14 = obj3;
                } catch (Throwable th5) {
                    rk14 = new RK1(th5);
                }
                boolean z8 = rk14 instanceof RK1;
                return obj3;
            case 28:
                C3707e c3707e = C3707e.a;
                C3707e.j(this.P);
                return C0589Fq2.a;
            default:
                boolean z9 = MayaVoiceInteractionService.N;
                p13.e(this.P);
                return C0589Fq2.a;
        }
        z2 = false;
        if (RQ2.b(context, "android.permission.RECORD_AUDIO") != 0) {
        }
        z4 = ((PowerManager) context.getSystemService("power")).isIgnoringBatteryOptimizations(context.getPackageName());
        if ((!z2 && z3 && z4) ? false : true) {
        }
        return AbstractC6217o03.g(Boolean.valueOf(z5), C7562tO2.d0);
    }
}
