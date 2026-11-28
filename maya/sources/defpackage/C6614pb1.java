package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.ui.terminal.TerminalReelActivity;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: pb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6614pb1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6614pb1(Object obj, Object obj2, InterfaceC0439Ef0 interfaceC0439Ef0, Object obj3, int i) {
        super(0);
        this.O = i;
        this.P = obj;
        this.R = obj2;
        this.Q = interfaceC0439Ef0;
        this.S = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0530  */
    /* JADX WARN: Type inference failed for: r6v17, types: [android.media.MediaPlayer[], java.io.Serializable] */
    @Override // defpackage.InterfaceC0439Ef0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        C1727Qp1 c1727Qp1;
        EnumC0831Hz0 enumC0831Hz0;
        String str;
        C0623Fz0 a;
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putString;
        String obj;
        String obj2;
        Object rk1;
        Object rk12;
        int i = 1;
        switch (this.O) {
            case 0:
                ((DialogC2291Wa1) this.P).g((InterfaceC0439Ef0) this.Q, (C6364ob1) this.R, (HD0) this.S);
                return C0589Fq2.a;
            case 1:
                String str2 = ((C2419Xg1) this.R).a;
                ((C4887ih1) this.P).getClass();
                AccessibilityNodeInfo f = C4887ih1.f((MayaAccessibilityService) this.Q, str2);
                if (f == null) {
                    return null;
                }
                CharSequence text = f.getText();
                if ((text != null ? text.length() : 0) <= ((String) this.S).length() + 40) {
                    return f;
                }
                return null;
            case 2:
                List list = AbstractC2111Uh1.a;
                String lowerCase = AbstractC1564Pa2.s0((String) ((InterfaceC1367Nd1) this.R).getValue()).toString().toLowerCase(Locale.ROOT);
                if (lowerCase.length() == 0) {
                    lowerCase = "other";
                }
                ((InterfaceC1063Kf0) this.P).i((Map) this.Q, lowerCase, AbstractC1564Pa2.s0((String) ((InterfaceC1367Nd1) this.S).getValue()).toString());
                return C0589Fq2.a;
            case 3:
                HQ1 hq1 = (HQ1) this.Q;
                try {
                    try {
                        AbstractC1250Ma0.f((File) this.S);
                    } catch (Throwable unused) {
                    }
                    C0048Al1 c0048Al1 = (C0048Al1) this.P;
                    String str3 = "TTS-LOCAL pack " + hq1.a + " removed: " + ((String) this.R);
                    c0048Al1.getClass();
                    C0048Al1.s(str3);
                    C0048Al1.i.remove(hq1.a);
                    return C0589Fq2.a;
                } catch (Throwable th) {
                    C0048Al1.i.remove(hq1.a);
                    throw th;
                }
            case 4:
                AbstractC4701hx1 abstractC4701hx1 = (AbstractC4701hx1) this.P;
                boolean z = abstractC4701hx1 instanceof C4199fx1;
                String str4 = (String) this.R;
                C0204By1 c0204By1 = (C0204By1) this.Q;
                if (z) {
                    List list2 = C2954az1.a;
                    JSONObject jSONObject = ((C4199fx1) abstractC4701hx1).a;
                    String u = C2954az1.u("invite", jSONObject);
                    if (u == null) {
                        c1727Qp1 = null;
                    } else {
                        String t = C2954az1.t(jSONObject);
                        c1727Qp1 = new C1727Qp1(u, t != null ? t : "");
                    }
                    if (c1727Qp1 != null) {
                        C6502p91 c6502p91 = c0204By1.y;
                        Object obj3 = c1727Qp1.N;
                        String str5 = (String) obj3;
                        String str6 = (String) c1727Qp1.O;
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        LinkedHashMap linkedHashMap = c6502p91.a;
                        C0623Fz0 c0623Fz0 = (C0623Fz0) linkedHashMap.remove(str4);
                        if (c0623Fz0 != null) {
                            C0623Fz0 c0623Fz02 = (C0623Fz0) linkedHashMap.get(str5);
                            EnumC0831Hz0.P.getClass();
                            EnumC0831Hz0 l = C0779Hm0.l(str6);
                            if (l != 0) {
                                C1640Pt2 c1640Pt2 = (!l.O || c0623Fz02 == null) ? l : null;
                                if (c1640Pt2 != null) {
                                    enumC0831Hz0 = c1640Pt2;
                                    if (c0623Fz02 == null) {
                                        String str7 = c0623Fz02.g;
                                        if (str7 == null) {
                                            str7 = c0623Fz0.g;
                                        }
                                        a = C0623Fz0.a(c0623Fz02, null, null, true, c0623Fz0.d, c0623Fz0.e, null, str7, 0L, 0L, null, 931);
                                        str = str5;
                                    } else {
                                        str = str5;
                                        a = C0623Fz0.a(c0623Fz0, str5, str5, false, null, null, enumC0831Hz0, null, elapsedRealtime, elapsedRealtime + 120000, null, 604);
                                    }
                                    linkedHashMap.put(str, a);
                                }
                            }
                            enumC0831Hz0 = EnumC0831Hz0.S;
                            if (c0623Fz02 == null) {
                            }
                            linkedHashMap.put(str, a);
                        }
                        if (c0204By1.V.remove(str4)) {
                            ((UG1) this.S).N = obj3;
                        }
                    } else {
                        c0204By1.y.b(str4, "no_invite_id");
                    }
                } else if (abstractC4701hx1 instanceof C3697dx1) {
                    C6502p91 c6502p912 = c0204By1.y;
                    C3697dx1 c3697dx1 = (C3697dx1) abstractC4701hx1;
                    String str8 = "old_app";
                    if (!TX2.b(c3697dx1.c, "old_app") && !TX2.b(c3697dx1.b, "old_app")) {
                        str8 = c3697dx1.a;
                    }
                    c6502p912.b(str4, str8);
                } else if (TX2.b(abstractC4701hx1, C3948ex1.a)) {
                    c0204By1.y.b(str4, "offline");
                } else if (TX2.b(abstractC4701hx1, C3948ex1.b)) {
                    c0204By1.y.b(str4, "timeout");
                } else if (abstractC4701hx1 instanceof C4450gx1) {
                    c0204By1.y.b(str4, ((C4450gx1) abstractC4701hx1).a);
                }
                c0204By1.V.remove(str4);
                c0204By1.C();
                return C0589Fq2.a;
            case 5:
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.R;
                EnumC0537Fd2 enumC0537Fd2 = (EnumC0537Fd2) this.P;
                interfaceC1367Nd1.setValue(enumC0537Fd2);
                SharedPreferences r = C0900Iq1.a.r((Context) this.Q);
                if (r != null && (edit = r.edit()) != null && (putString = edit.putString("swipe_length", enumC0537Fd2.N)) != null) {
                    putString.apply();
                }
                ((InterfaceC1367Nd1) this.S).setValue(null);
                return C0589Fq2.a;
            case 6:
                InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.Q;
                ((IW1) this.P).H((String) interfaceC1367Nd12.getValue());
                ((InterfaceC1367Nd1) this.R).setValue(Boolean.TRUE);
                if (true ^ AbstractC2396Xa2.p((String) interfaceC1367Nd12.getValue())) {
                    ((InterfaceC1367Nd1) this.S).setValue(AbstractC1564Pa2.q0(4, (String) interfaceC1367Nd12.getValue()));
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    C3160bo0.f();
                }
                return C0589Fq2.a;
            case 7:
                Boolean bool = Boolean.TRUE;
                InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) this.Q;
                interfaceC1367Nd13.setValue(bool);
                InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) this.R;
                interfaceC1367Nd14.setValue(null);
                KX2.d((InterfaceC7329sT) this.P, null, 0, new C8597xX1((InterfaceC1367Nd1) this.S, interfaceC1367Nd14, interfaceC1367Nd13, null), 3);
                return C0589Fq2.a;
            case 8:
                if (((AtomicBoolean) this.P).compareAndSet(false, true)) {
                    KX2.d((InterfaceC7329sT) this.R, null, 0, new UX1((C6614pb1) ((InterfaceC0439Ef0) this.Q), (Context) this.S, null), 3);
                }
                return C0589Fq2.a;
            case 9:
                C2663Zp1 c2663Zp1 = (C2663Zp1) this.S;
                if (c2663Zp1.h() < TK.l((List) this.P)) {
                    AbstractC4244g8.o(1, c2663Zp1);
                } else {
                    try {
                        ((Context) this.R).getApplicationContext().getSharedPreferences("maya_first_run", 0).edit().putBoolean("setup_done", true).apply();
                    } catch (Throwable unused2) {
                    }
                    ((InterfaceC0439Ef0) this.Q).a();
                }
                return C0589Fq2.a;
            case 10:
                C9169zp1 c9169zp1 = AbstractC5466l02.a;
                ((InterfaceC1367Nd1) this.S).setValue(null);
                M92 m92 = TZ1.b;
                MZ1 mz1 = MZ1.a;
                FI fi = (FI) this.Q;
                String str9 = fi.b;
                String str10 = (String) this.R;
                boolean h = m92.h(mz1, new NZ1(str9, str10));
                Context context = (Context) this.P;
                if (!h) {
                    if (!(((OZ1) m92.getValue()) instanceof LZ1)) {
                        AbstractC5466l02.g(context, AbstractC8320wQ2.h(context, R.string.toolsui_sites_another_publish, new Object[0]));
                        return C0589Fq2.a;
                    }
                    m92.j(null, new NZ1(str9, str10));
                }
                KX2.d(TZ1.c, null, 0, new PZ1(fi, null, context.getApplicationContext(), str10), 3);
                return C0589Fq2.a;
            case 11:
                ((W52) this.P).getClass();
                AccessibilityNodeInfo e = W52.e((MayaAccessibilityService) this.Q, (String) this.R);
                if (e == null) {
                    return null;
                }
                try {
                    e.refresh();
                } catch (Throwable unused3) {
                }
                CharSequence text2 = e.getText();
                if (text2 == null || (obj = text2.toString()) == null || (obj2 = AbstractC1564Pa2.s0(obj).toString()) == null || !obj2.equals(AbstractC1564Pa2.s0((String) this.S).toString())) {
                    return Boolean.TRUE;
                }
                return null;
            case 12:
                InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) this.P;
                C3988f62 g = AbstractC6717q03.g((String) interfaceC1367Nd15.getValue());
                if (g != null) {
                    ((InterfaceC1367Nd1) this.S).setValue(g);
                    ((C3737e62) this.Q).a.edit().putInt("daily_hour", g.a).putInt("daily_min", g.b).apply();
                    interfaceC1367Nd15.setValue(g.a());
                    AbstractC6966r03.a((Context) this.R);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.P;
                KX2.d(interfaceC7329sT, null, 0, new C3240c72((C3354ca0) this.Q, (V90) this.R, (AS) interfaceC7329sT, (C6986r52) this.S, null), 3);
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                Context context2 = (Context) this.P;
                Intent intent = new Intent(context2, (Class<?>) TerminalReelActivity.class);
                if (((EnumC1104Kp1) ((InterfaceC1367Nd1) this.Q).getValue()) == EnumC1104Kp1.P) {
                    intent.putExtra("terminal_record", ((C2918aq1) this.R).h());
                    intent.putExtra("terminal_speed", ((C2663Zp1) this.S).h());
                }
                context2.startActivity(intent);
                return C0589Fq2.a;
            case 15:
                final InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) this.R;
                EnumC7174rq2 enumC7174rq2 = (EnumC7174rq2) interfaceC1367Nd16.getValue();
                EnumC7174rq2 enumC7174rq22 = (EnumC7174rq2) this.P;
                boolean z2 = enumC7174rq2 == enumC7174rq22;
                final ?? r6 = (MediaPlayer[]) this.Q;
                AbstractC9070zQ2.b(r6, interfaceC1367Nd16);
                Boolean bool2 = Boolean.FALSE;
                InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) this.S;
                interfaceC1367Nd17.setValue(bool2);
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (!z2) {
                    interfaceC1367Nd16.setValue(enumC7174rq22);
                    MediaPlayer mediaPlayer = new MediaPlayer();
                    r6[0] = mediaPlayer;
                    try {
                        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(1).build());
                        mediaPlayer.setDataSource(enumC7174rq22.P);
                        mediaPlayer.setOnPreparedListener(new C7424sq2(0));
                        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: tq2
                            @Override // android.media.MediaPlayer.OnCompletionListener
                            public final void onCompletion(MediaPlayer mediaPlayer2) {
                                AbstractC9070zQ2.b(r6, interfaceC1367Nd16);
                            }
                        });
                        mediaPlayer.setOnErrorListener(new C4489h61(r6, interfaceC1367Nd16, interfaceC1367Nd17, i));
                        mediaPlayer.prepareAsync();
                        rk1 = c0589Fq2;
                    } catch (Throwable th2) {
                        rk1 = new RK1(th2);
                    }
                    if (SK1.a(rk1) != null) {
                        AbstractC9070zQ2.b(r6, interfaceC1367Nd16);
                        interfaceC1367Nd17.setValue(Boolean.TRUE);
                    }
                }
                return c0589Fq2;
            case 16:
                C2360Wr2 c2360Wr2 = (C2360Wr2) this.P;
                boolean canRequestPackageInstalls = c2360Wr2.a.getPackageManager().canRequestPackageInstalls();
                Context context3 = c2360Wr2.a;
                c2360Wr2.g("tapped via=" + ((String) this.Q) + " canInstall=" + (canRequestPackageInstalls ? "yes" : "no"));
                C0589Fq2 c0589Fq22 = C0589Fq2.a;
                Context context4 = (Context) this.R;
                if (canRequestPackageInstalls) {
                    c2360Wr2.e(context4);
                } else {
                    C6315oP0 c6315oP0 = (C6315oP0) this.S;
                    try {
                        c6315oP0.b(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context3.getPackageName())));
                        rk12 = c0589Fq22;
                    } catch (Throwable th3) {
                        rk12 = new RK1(th3);
                    }
                    Throwable a2 = SK1.a(rk12);
                    if (a2 != null) {
                        c2360Wr2.g("install-apps page did not open for a result: ".concat(a2.getClass().getSimpleName()));
                        try {
                            context4.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context3.getPackageName())).addFlags(268435456));
                        } catch (Throwable unused4) {
                        }
                    }
                }
                return c0589Fq22;
            case TYPE_SINT32_VALUE:
                InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) this.Q;
                if (!((Boolean) interfaceC1367Nd18.getValue()).booleanValue()) {
                    interfaceC1367Nd18.setValue(Boolean.TRUE);
                    KX2.d((InterfaceC7329sT) this.P, null, 0, new C3178bs2((C2360Wr2) this.R, (InterfaceC1367Nd1) this.S, interfaceC1367Nd18, null), 3);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                String str11 = (String) this.P;
                boolean b = TX2.b(str11, "everyone");
                InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) this.S;
                if (!b) {
                    C2172Uw2 c2172Uw2 = C2172Uw2.a;
                    if (!C2172Uw2.t()) {
                        interfaceC1367Nd19.setValue(((C6675pq2) this.Q).a(new Object[0], R.string.settings_voice_guardian_enroll_owner_first));
                        return C0589Fq2.a;
                    }
                }
                C2172Uw2 c2172Uw22 = C2172Uw2.a;
                C2172Uw2.V(str11);
                ((InterfaceC1367Nd1) this.R).setValue(str11);
                interfaceC1367Nd19.setValue("");
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                if (TX2.b((String) ((InterfaceC1367Nd1) this.R).getValue(), ((C3702dy2) this.P).a)) {
                    ((C6207ny2) this.Q).d();
                    ((InterfaceC1367Nd1) this.R).setValue(null);
                } else {
                    ((InterfaceC1367Nd1) this.R).setValue(((C3702dy2) this.P).a);
                    C6207ny2 c6207ny2 = (C6207ny2) this.Q;
                    EnumC0392Dt1 enumC0392Dt1 = (EnumC0392Dt1) ((InterfaceC1367Nd1) this.S).getValue();
                    String str12 = ((C3702dy2) this.P).a;
                    C2544Yl2 c2544Yl2 = new C2544Yl2((InterfaceC1367Nd1) this.R, 9);
                    c6207ny2.d();
                    c6207ny2.f++;
                    Thread thread = new Thread(new RunnableC8940yu2(c6207ny2, AbstractC2688Zv2.b(enumC0392Dt1, str12), enumC0392Dt1 == EnumC0392Dt1.S ? new C1640Pt2() : null, c6207ny2.f, c2544Yl2), "maya-voice-preview");
                    thread.start();
                    c6207ny2.d = thread;
                }
                return C0589Fq2.a;
            case 20:
                Context context5 = (Context) this.R;
                VC1 vc1 = (VC1) this.Q;
                KX2.d((InterfaceC7329sT) this.P, null, 0, new C3026bG2(context5, vc1, null), 3);
                List list3 = ZC1.a;
                InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) this.S;
                interfaceC1367Nd110.setValue(new UC1(CP0.i(vc1.a, ((UC1) interfaceC1367Nd110.getValue()).a)));
                return C0589Fq2.a;
            default:
                Context context6 = (Context) this.S;
                QO0 qo0 = (QO0) this.R;
                KX2.d((InterfaceC7329sT) this.P, null, 0, new C3527dG2(context6, qo0, null), 3);
                ((C6986r52) this.Q).remove(qo0);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6614pb1(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(0);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
        this.S = obj4;
    }
}
