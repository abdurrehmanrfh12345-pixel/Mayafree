package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class AS2 {
    public static final RW a(Context context) {
        float f = context.getResources().getConfiguration().fontScale;
        float f2 = context.getResources().getDisplayMetrics().density;
        InterfaceC2198Vd0 a = AbstractC2302Wd0.a(f);
        if (a == null) {
            a = new NI0(f);
        }
        return new RW(f2, f, a);
    }

    public static final void b(boolean z, C1461Ob c1461Ob, C6453ox2 c6453ox2, C1727Qp1 c1727Qp1, TO to, int i) {
        int i2;
        String str;
        String str2;
        to.d0(1250012949);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(c1461Ob) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c6453ox2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.g(c1727Qp1) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            C6675pq2 g = AbstractC4817iP2.g(to);
            List list = c1727Qp1 != null ? AbstractC8898yk0.b : AbstractC8898yk0.a;
            ArrayList arrayList = new ArrayList(UK.t(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C7898uk0) it.next()).a);
            }
            to.b0(-1727809389);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q2 == c0767Hj0) {
                if (c1727Qp1 == null || (str2 = (String) c1727Qp1.N) == null) {
                    str2 = z ? "Owner" : "";
                }
                Q2 = AbstractC6217o03.g(str2, c7562tO2);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
            Object k = AbstractC2628Zg2.k(-1727806407, to, false);
            if (k == c0767Hj0) {
                if (c1727Qp1 == null || (str = (String) c1727Qp1.O) == null) {
                    str = z ? "boss" : "family";
                }
                k = AbstractC6217o03.g(str, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-1727800463, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6454oy.c(c1727Qp1 != null, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(-1727798587, to, false);
            if (k3 == c0767Hj0) {
                k3 = IB0.f(0, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(-1727796919, to, false);
            if (k4 == c0767Hj0) {
                k4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(-1727795223, to, false);
            if (k5 == c0767Hj0) {
                k5 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
            Object k6 = AbstractC2628Zg2.k(-1727793466, to, false);
            if (k6 == c0767Hj0) {
                k6 = AbstractC6217o03.g("", c7562tO2);
                to.l0(k6);
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k6;
            Object k7 = AbstractC2628Zg2.k(-1727791884, to, false);
            if (k7 == c0767Hj0) {
                k7 = AbstractC5894mj.f(to);
            }
            C6986r52 c6986r52 = (C6986r52) k7;
            Object k8 = AbstractC2628Zg2.k(-1727789900, to, false);
            if (k8 == c0767Hj0) {
                k8 = AbstractC5894mj.f(to);
            }
            C6986r52 c6986r522 = (C6986r52) k8;
            to.r(false);
            boolean z2 = ((Boolean) interfaceC1367Nd13.getValue()).booleanValue() && c(interfaceC1367Nd14) >= arrayList.size();
            to.b0(-1727751727);
            boolean z3 = (i2 & 112) == 32;
            Object Q3 = to.Q();
            if (z3 || Q3 == c0767Hj0) {
                Q3 = new C90(c1461Ob, interfaceC1367Nd15, interfaceC1367Nd16, 3);
                to.l0(Q3);
            }
            to.r(false);
            AbstractC7578tS2.a((InterfaceC0439Ef0) Q3, AbstractC1416Np2.o(1079663053, to, new C2484Xw2(z2, c6986r52, interfaceC1367Nd13, interfaceC1367Nd1, interfaceC1367Nd16, (AS) interfaceC7329sT, c6453ox2, c1727Qp1, g, context, c6986r522, interfaceC1367Nd12, interfaceC1367Nd17, interfaceC1367Nd15, interfaceC1367Nd14, arrayList)), null, AbstractC1416Np2.o(-243515893, to, new L7(c1461Ob, interfaceC1367Nd15, interfaceC1367Nd16, 21)), null, AbstractC1416Np2.o(-1566694839, to, new ZX(c1727Qp1, c6986r52, arrayList, interfaceC1367Nd13, interfaceC1367Nd14)), AbstractC1416Np2.o(2066682984, to, new C2588Yw2(arrayList, z2, c6986r52, list, interfaceC1367Nd13, interfaceC1367Nd1, interfaceC1367Nd12, g, interfaceC1367Nd14, interfaceC1367Nd17)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772592, 0, 16276);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6746q8(z, c1461Ob, c6453ox2, c1727Qp1, i);
        }
    }

    public static final int c(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return ((Number) interfaceC1367Nd1.getValue()).intValue();
    }

    public static final void d(int i, TO to) {
        to.d0(1252087743);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            C6675pq2 g = AbstractC4817iP2.g(to);
            to.b0(1168228890);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q2 == c0767Hj0) {
                Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
            Object k = AbstractC2628Zg2.k(1168230618, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(1168232282, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(1168234130, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6217o03.g("everyone", c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(1168236666, to, false);
            if (k4 == c0767Hj0) {
                k4 = AbstractC6217o03.g(Float.valueOf(0.7f), c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(1168238458, to, false);
            if (k5 == c0767Hj0) {
                k5 = AbstractC6217o03.g(Float.valueOf(0.55f), c7562tO2);
                to.l0(k5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
            Object k6 = AbstractC2628Zg2.k(1168240346, to, false);
            if (k6 == c0767Hj0) {
                k6 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k6);
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k6;
            Object k7 = AbstractC2628Zg2.k(1168242041, to, false);
            if (k7 == c0767Hj0) {
                k7 = AbstractC5894mj.f(to);
            }
            C6986r52 c6986r52 = (C6986r52) k7;
            Object k8 = AbstractC2628Zg2.k(1168244858, to, false);
            if (k8 == c0767Hj0) {
                k8 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k8);
            }
            InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k8;
            Object k9 = AbstractC2628Zg2.k(1168249104, to, false);
            if (k9 == c0767Hj0) {
                k9 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k9);
            }
            InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k9;
            Object k10 = AbstractC2628Zg2.k(1168257626, to, false);
            if (k10 == c0767Hj0) {
                k10 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k10);
            }
            InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) k10;
            Object k11 = AbstractC2628Zg2.k(1168259319, to, false);
            if (k11 == c0767Hj0) {
                k11 = AbstractC6217o03.g("", c7562tO2);
                to.l0(k11);
            }
            InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) k11;
            Object k12 = AbstractC2628Zg2.k(1168261079, to, false);
            if (k12 == c0767Hj0) {
                k12 = AbstractC6217o03.g("", c7562tO2);
                to.l0(k12);
            }
            InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) k12;
            Object k13 = AbstractC2628Zg2.k(1168262714, to, false);
            if (k13 == c0767Hj0) {
                k13 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k13);
            }
            InterfaceC1367Nd1 interfaceC1367Nd113 = (InterfaceC1367Nd1) k13;
            Object k14 = AbstractC2628Zg2.k(1168264355, to, false);
            if (k14 == c0767Hj0) {
                k14 = AbstractC5894mj.f(to);
            }
            C6986r52 c6986r522 = (C6986r52) k14;
            to.r(false);
            List singletonList = Collections.singletonList("owner");
            Boolean bool = (Boolean) interfaceC1367Nd12.getValue();
            bool.getClass();
            AbstractC6793qJ2.e(to, new C2947ax2(g, interfaceC1367Nd12, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC1367Nd112, null), bool);
            AbstractC6793qJ2.e(to, new C3448cx2(g, context, interfaceC1367Nd17, interfaceC1367Nd111, interfaceC1367Nd1, c6986r52, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd16, null), C0589Fq2.a);
            AbstractC5106jZ2.e(p13.g(R.string.settings_voice_guardian_title, to), "page.guardian", AbstractC1416Np2.o(-1642090847, to, new C6203nx2(c6986r52, c6986r522, interfaceC1367Nd17, context, g, interfaceC1367Nd111, interfaceC1367Nd12, interfaceC1367Nd110, interfaceC1367Nd18, interfaceC1367Nd13, interfaceC1367Nd14, interfaceC1367Nd112, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC1367Nd113, interfaceC1367Nd19, singletonList, (AS) interfaceC7329sT)), to, 432);
            if (((Boolean) interfaceC1367Nd18.getValue()).booleanValue()) {
                boolean z = true;
                if (!(c6986r52 instanceof Collection) || !c6986r52.isEmpty()) {
                    ListIterator listIterator = c6986r52.listIterator();
                    while (true) {
                        C7910un0 c7910un0 = (C7910un0) listIterator;
                        if (!c7910un0.hasNext()) {
                            break;
                        } else if (TX2.b(((C7420sp2) c7910un0.next()).O, "boss")) {
                            z = false;
                            break;
                        }
                    }
                }
                boolean z2 = z;
                b(z2, new C1461Ob(g, interfaceC1367Nd18, interfaceC1367Nd19, interfaceC1367Nd110, interfaceC1367Nd111, 23), new C6453ox2(g, interfaceC1367Nd18, interfaceC1367Nd19, interfaceC1367Nd111, interfaceC1367Nd110, c6986r52, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd16), (C1727Qp1) interfaceC1367Nd19.getValue(), to, 0);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8993z71(i, 22);
        }
    }

    public static final float e(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return ((Number) interfaceC1367Nd1.getValue()).floatValue();
    }

    public static final void f(C6986r52 c6986r52, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15) {
        C2172Uw2 c2172Uw2 = C2172Uw2.a;
        if (C2172Uw2.z() && !C2172Uw2.t()) {
            C2172Uw2.l();
            C2172Uw2.U(false);
        }
        interfaceC1367Nd1.setValue(Boolean.valueOf(C2172Uw2.z()));
        interfaceC1367Nd12.setValue(Boolean.valueOf(C2172Uw2.o));
        interfaceC1367Nd13.setValue(C2172Uw2.r);
        interfaceC1367Nd14.setValue(Float.valueOf(C2172Uw2.q));
        interfaceC1367Nd15.setValue(Float.valueOf(C2172Uw2.u()));
        c6986r52.clear();
        c6986r52.addAll(C2172Uw2.A());
    }

    public static final String g(String str, String str2, TO to) {
        Integer valueOf;
        to.b0(143578772);
        int hashCode = str.hashCode();
        if (hashCode == -1924109647) {
            if (str.equals("ecapa6s")) {
                valueOf = Integer.valueOf(R.string.settings_voice_guardian_model_label_light);
            }
            valueOf = null;
        } else if (hashCode != 104283181) {
            if (hashCode == 1062292457 && str.equals("rdn2b6s")) {
                valueOf = Integer.valueOf(R.string.settings_voice_guardian_model_label_powerful);
            }
            valueOf = null;
        } else {
            if (str.equals("mvid1")) {
                valueOf = Integer.valueOf(R.string.settings_voice_guardian_model_mvid1_label);
            }
            valueOf = null;
        }
        String g = valueOf != null ? p13.g(valueOf.intValue(), to) : null;
        if (g != null) {
            str2 = g;
        }
        to.r(false);
        return str2;
    }

    public static final String h(C6675pq2 c6675pq2, String str) {
        switch (str.hashCode()) {
            case -1281860764:
                return !str.equals("family") ? str : c6675pq2.a(new Object[0], R.string.settings_voice_guardian_role_family);
            case -1266283874:
                return !str.equals("friend") ? str : c6675pq2.a(new Object[0], R.string.settings_voice_guardian_role_friend);
            case -284840886:
                return !str.equals("unknown") ? str : c6675pq2.a(new Object[0], R.string.settings_voice_guardian_role_unknown);
            case -21437972:
                return !str.equals("blocked") ? str : c6675pq2.a(new Object[0], R.string.settings_voice_guardian_role_blocked);
            case 3029869:
                return !str.equals("boss") ? str : c6675pq2.a(new Object[0], R.string.settings_voice_guardian_role_boss);
            case 98708952:
                return !str.equals("guest") ? str : c6675pq2.a(new Object[0], R.string.settings_voice_guardian_role_guest);
            default:
                return str;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0043, code lost:
    
        if (r5.equals("bad_json") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00f5, code lost:
    
        r6 = new defpackage.C6448ow1(defpackage.EnumC5044jK0.Z, null, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004d, code lost:
    
        if (r5.equals("plan_none") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0106, code lost:
    
        r6 = new defpackage.C6448ow1(defpackage.EnumC5044jK0.c0, l(r5, r2, r7), r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0070, code lost:
    
        if (r5.equals("upstream") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b0, code lost:
    
        r6 = new defpackage.C6448ow1(defpackage.EnumC5044jK0.W, null, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008e, code lost:
    
        if (r5.equals("budget_weekly") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x011c, code lost:
    
        r6 = new defpackage.C6448ow1(defpackage.EnumC5044jK0.a0, l(r5, r2, r7), r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0098, code lost:
    
        if (r5.equals("bad_request") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a2, code lost:
    
        if (r5.equals("plan_not_configured") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0165, code lost:
    
        r6 = new defpackage.C6448ow1(defpackage.EnumC5044jK0.d0, l(r5, r2, r7), r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ac, code lost:
    
        if (r5.equals("internal") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e0, code lost:
    
        if (r5.equals("token_expired") != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return defpackage.C6198nw1.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e9, code lost:
    
        if (r5.equals("not_licensed") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f2, code lost:
    
        if (r5.equals("body_too_large") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0103, code lost:
    
        if (r5.equals("plan_expired") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0119, code lost:
    
        if (r5.equals("budget_daily") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x012f, code lost:
    
        if (r5.equals("banned") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0138, code lost:
    
        if (r5.equals("suspended") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0141, code lost:
    
        if (r5.equals("unauthenticated") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x014d, code lost:
    
        if (r5.equals("plan_testers_only") == false) goto L98;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x0038. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC8828yS2 i(String str, int i, boolean z) {
        Object rk1;
        if (!z) {
            return null;
        }
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        String optString = jSONObject != null ? jSONObject.optString("error") : null;
        if (optString == null) {
            optString = "";
        }
        String optString2 = jSONObject != null ? jSONObject.optString("reason") : null;
        if (optString2 == null) {
            optString2 = "";
        }
        switch (optString.hashCode()) {
            case -1968383283:
                break;
            case -1966938570:
                break;
            case -1661628965:
                break;
            case -1396343010:
                break;
            case -1363892065:
                break;
            case -1309302769:
                break;
            case -1138122189:
                break;
            case -934606801:
                break;
            case -102498593:
                break;
            case 0:
                if (optString.equals("")) {
                    return i == 429 ? new C6698pw1(2) : new C6448ow1(EnumC5044jK0.W, null, AbstractC4244g8.j("http_", i));
                }
                return new C6448ow1(i < 500 ? EnumC5044jK0.W : EnumC5044jK0.Z, null, AbstractC1564Pa2.p0(40, optString));
            case 570410685:
                break;
            case 614842112:
                break;
            case 1207582805:
                break;
            case 1216546491:
                break;
            case 1553671999:
                if (optString.equals("task_budget")) {
                    C6448ow1 c6448ow1 = new C6448ow1(EnumC5044jK0.b0, null, optString);
                    return c6448ow1;
                }
                return new C6448ow1(i < 500 ? EnumC5044jK0.W : EnumC5044jK0.Z, null, AbstractC1564Pa2.p0(40, optString));
            case 1769520603:
                break;
            case 2102006095:
                if (optString.equals("plan_busy")) {
                    return new C6698pw1(jSONObject != null ? jSONObject.optInt("retry_after_s", 2) : 2);
                }
                return new C6448ow1(i < 500 ? EnumC5044jK0.W : EnumC5044jK0.Z, null, AbstractC1564Pa2.p0(40, optString));
            case 2102357646:
                break;
            case 2139153634:
                break;
            default:
                return new C6448ow1(i < 500 ? EnumC5044jK0.W : EnumC5044jK0.Z, null, AbstractC1564Pa2.p0(40, optString));
        }
    }

    public static long j(long j, ZoneId zoneId) {
        return Instant.ofEpochMilli(j).atZone(zoneId).toLocalDate().toEpochDay();
    }

    public static AbstractC6829qS2 k(C4195fw1 c4195fw1, long j) {
        double d = c4195fw1.b;
        boolean z = false;
        long j2 = c4195fw1.d;
        boolean z2 = d >= 100.0d && j2 > j;
        double d2 = c4195fw1.c;
        long j3 = c4195fw1.e;
        if (d2 >= 100.0d && j3 > j) {
            z = true;
        }
        if (z2 && z) {
            return j3 >= j2 ? new C2271Vv1(j3) : new C2167Uv1(j2);
        }
        if (z) {
            return new C2271Vv1(j3);
        }
        if (z2) {
            return new C2167Uv1(j2);
        }
        long j4 = c4195fw1.a;
        return (1 > j4 || j4 > j) ? C1855Rv1.b : new C2063Tv1(j4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0089, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x008c, code lost:
    
        if (r6 == null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x008e, code lost:
    
        r4 = r6.optInt("retry_after_s", 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return new defpackage.C1959Sv1(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (r4.equals("upstream") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return new defpackage.C2687Zv1(3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0073, code lost:
    
        if (r4.equals("internal") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0085, code lost:
    
        if (r4.equals("busy") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e2, code lost:
    
        if (r4.equals("banned") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:?, code lost:
    
        return new defpackage.C2583Yv1(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00eb, code lost:
    
        if (r4.equals("suspended") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        if (r4.equals("plan_busy") == false) goto L70;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0009. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC6829qS2 l(String str, String str2, JSONObject jSONObject) {
        int hashCode = str.hashCode();
        C1855Rv1 c1855Rv1 = C1855Rv1.f;
        switch (hashCode) {
            case -1968383283:
                if (str.equals("plan_testers_only")) {
                    return C1855Rv1.g;
                }
                return new C2479Xv1(AbstractC1564Pa2.p0(40, str));
            case -1661628965:
                break;
            case -1396343010:
                break;
            case -1363892065:
                if (str.equals("budget_daily")) {
                    return new C2167Uv1(t(jSONObject != null ? jSONObject.opt("resets_at") : null));
                }
                return new C2479Xv1(AbstractC1564Pa2.p0(40, str));
            case -1309302769:
                if (str.equals("plan_expired")) {
                    return new C2063Tv1(t(jSONObject != null ? jSONObject.opt("until") : null));
                }
                return new C2479Xv1(AbstractC1564Pa2.p0(40, str));
            case -934606801:
                if (str.equals("not_licensed")) {
                    return new C2375Wv1(str2);
                }
                return new C2479Xv1(AbstractC1564Pa2.p0(40, str));
            case 3035641:
                break;
            case 570410685:
                break;
            case 614842112:
                if (str.equals("plan_not_configured")) {
                    return c1855Rv1;
                }
                return new C2479Xv1(AbstractC1564Pa2.p0(40, str));
            case 1090001563:
                if (str.equals("clock_skew")) {
                    return C1855Rv1.c;
                }
                return new C2479Xv1(AbstractC1564Pa2.p0(40, str));
            case 1216546491:
                if (str.equals("budget_weekly")) {
                    return new C2271Vv1(t(jSONObject != null ? jSONObject.opt("resets_at") : null));
                }
                return new C2479Xv1(AbstractC1564Pa2.p0(40, str));
            case 1615526678:
                if (str.equals("not_found")) {
                    return c1855Rv1;
                }
                return new C2479Xv1(AbstractC1564Pa2.p0(40, str));
            case 1769520603:
                break;
            case 2102006095:
                break;
            case 2102357646:
                if (str.equals("plan_none")) {
                    return C1855Rv1.d;
                }
                return new C2479Xv1(AbstractC1564Pa2.p0(40, str));
            default:
                return new C2479Xv1(AbstractC1564Pa2.p0(40, str));
        }
    }

    public static C5641li0 m(String str) {
        Object rk1;
        JSONObject optJSONObject;
        if (str == null || AbstractC2396Xa2.p(str)) {
            return C5641li0.b;
        }
        try {
            rk1 = new JSONObject(str).optJSONObject("days");
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null) {
            return C5641li0.b;
        }
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Long l = AbstractC2292Wa2.l(next);
            if (l != null && (optJSONObject = jSONObject.optJSONObject(next)) != null) {
                int optInt = optJSONObject.optInt("k", -1);
                int optInt2 = optJSONObject.optInt("t", -1);
                long optLong = optJSONObject.optLong("ms", -1L);
                if (optInt >= 0 && optInt2 >= 0 && optLong >= 0 && optInt <= optInt2) {
                    hashMap.put(l, new C5891mi0(optLong, optInt, optInt2));
                }
            }
        }
        return new C5641li0(hashMap);
    }

    public static AbstractC8078vS2 n(String str, int i, boolean z) {
        Object rk1;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (i != 200) {
            return q(i, z, jSONObject);
        }
        if (!z || jSONObject == null || !jSONObject.optBoolean("ok")) {
            return new C5698lw1(new C2687Zv1(1, "a 200 that is not the relay's"));
        }
        String optString = jSONObject.optString("token");
        return optString.length() == 0 ? new C5698lw1(new C2687Zv1(3, "no token")) : new C5448kw1(optString, jSONObject.optLong("expires_in", 0L), r(jSONObject.optJSONObject("plan")));
    }

    public static AbstractC8078vS2 o(String str, int i, boolean z) {
        Object rk1;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (i != 200) {
            return q(i, z, jSONObject);
        }
        if (!z || jSONObject == null || !jSONObject.optBoolean("ok")) {
            return new C5698lw1(new C2687Zv1(1, "a 200 that is not the relay's"));
        }
        C4195fw1 r = r(jSONObject.optJSONObject("plan"));
        return r == null ? new C5698lw1(new C2687Zv1(3, "no plan in the reply")) : new C5948mw1(r);
    }

    public static Double p(Object obj) {
        Double valueOf = obj instanceof Number ? Double.valueOf(((Number) obj).doubleValue()) : obj instanceof String ? AbstractC2188Va2.j(AbstractC1564Pa2.s0((String) obj).toString()) : null;
        if (valueOf == null) {
            return null;
        }
        double doubleValue = valueOf.doubleValue();
        if (Double.isNaN(doubleValue)) {
            return null;
        }
        return Double.valueOf(BU2.j(doubleValue, 0.0d, 100.0d));
    }

    public static C5698lw1 q(int i, boolean z, JSONObject jSONObject) {
        AbstractC6829qS2 c2687Zv1;
        if (!z) {
            if (i == 429) {
                c2687Zv1 = new C1959Sv1(0);
            } else {
                c2687Zv1 = i >= 500 ? new C2687Zv1(3, AbstractC4244g8.j("http ", i)) : new C2687Zv1(1, AbstractC5894mj.i("http ", i, ", not the relay"));
            }
            return new C5698lw1(c2687Zv1);
        }
        String optString = jSONObject != null ? jSONObject.optString("error") : null;
        if (optString == null) {
            optString = "";
        }
        String optString2 = jSONObject != null ? jSONObject.optString("reason") : null;
        if (optString2 == null) {
            optString2 = "";
        }
        if (optString.equals("clock_skew")) {
            return new C5698lw1(C1855Rv1.c, jSONObject != null ? jSONObject.optLong("server_time", 0L) : 0L);
        }
        if (optString.equals("")) {
            return new C5698lw1(i == 429 ? new C1959Sv1(0) : new C2687Zv1(3, AbstractC4244g8.j("http ", i)));
        }
        return new C5698lw1(l(optString, optString2, jSONObject));
    }

    public static C4195fw1 r(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        if (!jSONObject.has("daily_pct") && !jSONObject.has("weekly_pct")) {
            return null;
        }
        long t = t(jSONObject.opt("until"));
        Double p = p(jSONObject.opt("daily_pct"));
        double doubleValue = p != null ? p.doubleValue() : 0.0d;
        Double p2 = p(jSONObject.opt("weekly_pct"));
        double doubleValue2 = p2 != null ? p2.doubleValue() : 0.0d;
        long t2 = t(jSONObject.opt("daily_resets_at"));
        long t3 = t(jSONObject.opt("weekly_resets_at"));
        boolean b = TX2.b(jSONObject.optString("kind"), "gift");
        long t4 = t(jSONObject.opt("since"));
        long t5 = t(jSONObject.opt("paid_until"));
        JSONObject optJSONObject = jSONObject.optJSONObject("ultra");
        boolean z = optJSONObject != null && optJSONObject.optBoolean("on");
        JSONObject optJSONObject2 = jSONObject.optJSONObject("ultra");
        return new C4195fw1(t, doubleValue, doubleValue2, t2, t3, b, t4, t5, z, optJSONObject2 != null ? optJSONObject2.optInt("chars_left", -1) : -1);
    }

    public static String s(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (('a' <= charAt && charAt < '{') || (('A' <= charAt && charAt < '[') || (('0' <= charAt && charAt < ':') || charAt == '.' || charAt == '_' || charAt == ':' || charAt == '-'))) {
                sb.append(charAt);
            }
        }
        String p0 = AbstractC1564Pa2.p0(64, sb.toString());
        if (p0.length() == 0) {
            return null;
        }
        return p0;
    }

    public static long t(Object obj) {
        Object rk1;
        long longValue;
        if (obj instanceof Number) {
            return BU2.f(((Number) obj).longValue(), 0L);
        }
        if (!(obj instanceof String)) {
            return 0L;
        }
        String obj2 = AbstractC1564Pa2.s0((String) obj).toString();
        Long l = AbstractC2292Wa2.l(obj2);
        if (l != null) {
            longValue = BU2.f(l.longValue(), 0L);
        } else {
            try {
                rk1 = Long.valueOf(Instant.parse(obj2).toEpochMilli());
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = 0L;
            }
            longValue = ((Number) rk1).longValue();
        }
        return longValue;
    }
}
