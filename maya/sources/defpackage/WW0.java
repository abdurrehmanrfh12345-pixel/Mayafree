package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.SystemClock;
import com.getmaya.android.MainActivity;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class WW0 {
    public final /* synthetic */ MayaForegroundService a;

    public /* synthetic */ WW0(MayaForegroundService mayaForegroundService) {
        this.a = mayaForegroundService;
    }

    public static void m(String str) {
        M92 m92 = MayaForegroundService.r6;
        List list = (List) m92.getValue();
        int lastIndexOf = list.lastIndexOf(str);
        if (lastIndexOf >= 0) {
            ArrayList arrayList = new ArrayList(list);
            arrayList.remove(lastIndexOf);
            m92.getClass();
            m92.j(null, arrayList);
        }
    }

    public static boolean r() {
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        if (MayaForegroundService.c6) {
            C1310Mp0 c1310Mp0 = MainActivity.k0;
            if (MainActivity.l0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A(String str, CS cs) {
        VW0 vw0;
        int i;
        WW0 ww0;
        C3699dy c3699dy;
        if (cs instanceof VW0) {
            vw0 = (VW0) cs;
            int i2 = vw0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vw0.U = i2 - Integer.MIN_VALUE;
                Object obj = vw0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = vw0.U;
                if (i != 0) {
                    LX2.c(obj);
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    MayaForegroundService mayaForegroundService = this.a;
                    if (!mayaForegroundService.f2()) {
                        return new C7453sy("Camera ki permission band hai, isliye camera NAHI khula. User ko bolo: phone ki Settings > Apps > Maya > Permissions > Camera > Allow, phir dobara bolein.", "needs_permission", false);
                    }
                    C3699dy c3699dy2 = mayaForegroundService.S;
                    if (c3699dy2 != null && c3699dy2.g != null) {
                        vw0.U = 1;
                        obj = MayaForegroundService.y0(vw0, mayaForegroundService, str);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        return new C7453sy(!booleanValue ? "Scanner se photo le li 📸 — Pictures/Maya me save ho gayi." : "Photo fail 🥺", null, booleanValue);
                    }
                    vw0.Q = this;
                    vw0.R = str;
                    vw0.U = 2;
                    if (mayaForegroundService.R1(vw0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ww0 = this;
                    MayaForegroundService mayaForegroundService2 = ww0.a;
                    c3699dy = mayaForegroundService2.S;
                    if (c3699dy == null) {
                    }
                    vw0.Q = null;
                    vw0.R = null;
                    vw0.U = 3;
                    RV rv = AbstractC7349sY.a;
                    obj = KX2.h(AbstractC5315kP0.a, new C3449cy(c3699dy, str, null), vw0);
                    if (obj == enumC7579tT) {
                    }
                } else {
                    if (i == 1) {
                        LX2.c(obj);
                        boolean booleanValue2 = ((Boolean) obj).booleanValue();
                        return new C7453sy(!booleanValue2 ? "Scanner se photo le li 📸 — Pictures/Maya me save ho gayi." : "Photo fail 🥺", null, booleanValue2);
                    }
                    if (i == 2) {
                        str = vw0.R;
                        ww0 = vw0.Q;
                        LX2.c(obj);
                        MayaForegroundService mayaForegroundService22 = ww0.a;
                        c3699dy = mayaForegroundService22.S;
                        if (c3699dy == null) {
                            c3699dy = new C3699dy(mayaForegroundService22.getApplicationContext());
                            ww0.a.S = c3699dy;
                        }
                        vw0.Q = null;
                        vw0.R = null;
                        vw0.U = 3;
                        RV rv2 = AbstractC7349sY.a;
                        obj = KX2.h(AbstractC5315kP0.a, new C3449cy(c3699dy, str, null), vw0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                    }
                }
                C1134Kx c1134Kx = (C1134Kx) obj;
                return new C7453sy(c1134Kx.b, null, c1134Kx.a);
            }
        }
        vw0 = new VW0(this, cs);
        Object obj2 = vw0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = vw0.U;
        if (i != 0) {
        }
        C1134Kx c1134Kx2 = (C1134Kx) obj2;
        return new C7453sy(c1134Kx2.b, null, c1134Kx2.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object B(String str, CS cs) {
        C6969r11 c6969r11;
        int i;
        if (cs instanceof C6969r11) {
            c6969r11 = (C6969r11) cs;
            int i2 = c6969r11.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6969r11.S = i2 - Integer.MIN_VALUE;
                Object obj = c6969r11.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6969r11.S;
                if (i != 0) {
                    LX2.c(obj);
                    if (!(!AbstractC2396Xa2.p(C7562tO2.a0))) {
                        return AbstractC8195vw.s("success", "message", "Mere paas abhi koi likha hua script nahi hai. Naya banwana ho to bolo — ya purana Documents me pada hai, wahan se khol lo.", false);
                    }
                    this.a.G1 = str;
                    MayaForegroundService mayaForegroundService = this.a;
                    String str2 = C7562tO2.Z;
                    String str3 = C7562tO2.a0;
                    c6969r11.S = 1;
                    obj = MayaForegroundService.n1(mayaForegroundService, str2, str3, c6969r11);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                C2315Wg1 c2315Wg1 = (C2315Wg1) obj;
                return !c2315Wg1.a ? AbstractC8195vw.s("success", "message", c2315Wg1.d, true) : AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Notes me nahi likh paayi — ", c2315Wg1.d), false);
            }
        }
        c6969r11 = new C6969r11(this, cs);
        Object obj2 = c6969r11.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6969r11.S;
        if (i != 0) {
        }
        C2315Wg1 c2315Wg12 = (C2315Wg1) obj2;
        if (!c2315Wg12.a) {
        }
    }

    public boolean a() {
        DH dh = this.a.I1;
        if (dh == null || !dh.h()) {
            return false;
        }
        dh.d();
        MayaForegroundService mayaForegroundService = this.a;
        mayaForegroundService.Q4.post(new Q9(mayaForegroundService, 26));
        KX2.d(this.a.N, null, 0, new C2841aX0((T5) MayaForegroundService.p6.getValue(), null), 3);
        return true;
    }

    public C1727Qp1 b() {
        int size;
        List q0;
        MayaForegroundService mayaForegroundService = this.a;
        synchronized (mayaForegroundService.s1) {
            if (!mayaForegroundService.t1) {
                MayaForegroundService.o2("cancel with no active recording");
                return new C1727Qp1(Boolean.TRUE, "Koi training chal hi nahi rahi thi — kuch hataya nahi. Sab theek hai.");
            }
            synchronized (mayaForegroundService.x1) {
                size = mayaForegroundService.x1.size();
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (size > 0 && currentTimeMillis > mayaForegroundService.z1) {
                mayaForegroundService.z1 = currentTimeMillis + 60000;
                MayaForegroundService.o2("cancel armed for '" + mayaForegroundService.u1 + "' (" + size + " steps) — waiting for confirm");
                return new C1727Qp1(Boolean.FALSE, "Ruko — '" + mayaForegroundService.u1 + "' ke " + size + " step record ho chuke hain, cancel karne pe sab chale jayenge. User se PAKKA poochho; wo dobara saaf-saaf 'haan cancel karo' bole tabhi ye tool phir call karna. Save karna ho to `save_macro`.");
            }
            String str = mayaForegroundService.u1;
            String str2 = mayaForegroundService.v1;
            String str3 = (String) SK.M(mayaForegroundService.w1);
            List list = mayaForegroundService.w1;
            synchronized (mayaForegroundService.x1) {
                q0 = SK.q0(mayaForegroundService.x1);
            }
            mayaForegroundService.A1 = new RO0(str, str2, str3, q0, currentTimeMillis, list);
            mayaForegroundService.t1 = false;
            mayaForegroundService.z1 = 0L;
            synchronized (mayaForegroundService.x1) {
                mayaForegroundService.x1.clear();
            }
            TO0 to0 = mayaForegroundService.q1;
            if (to0 == null) {
                to0 = null;
            }
            to0.c();
            MayaForegroundService.G1();
            MayaForegroundService.o2("CANCELLED '" + mayaForegroundService.u1 + "' (" + size + " steps dropped, backup kept)");
            return new C1727Qp1(Boolean.TRUE, "Theek hai, ye nahi seekha — hata diya. (Galti se hua ho to usi naam se phir 'ye task seekho' bolo, " + size + " step wapas mil jayenge.)");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(CS cs) {
        NW0 nw0;
        EnumC7579tT enumC7579tT;
        int i;
        long elapsedRealtime;
        WW0 ww0;
        C3699dy c3699dy;
        boolean z;
        if (cs instanceof NW0) {
            nw0 = (NW0) cs;
            int i2 = nw0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nw0.U = i2 - Integer.MIN_VALUE;
                Object obj = nw0.S;
                enumC7579tT = EnumC7579tT.N;
                i = nw0.U;
                if (i != 0) {
                    LX2.c(obj);
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    if (!MayaForegroundService.c6 && !((Boolean) MayaForegroundService.X5.getValue()).booleanValue()) {
                        return new C7453sy("Scanner pehle se band hai.", null, true);
                    }
                    M92 m92 = MayaForegroundService.X5;
                    Boolean bool = Boolean.FALSE;
                    m92.getClass();
                    m92.j(null, bool);
                    M92 m922 = MayaForegroundService.a6;
                    m922.j(null, new Integer(((Number) m922.getValue()).intValue() + 1));
                    elapsedRealtime = SystemClock.elapsedRealtime() + 3500;
                    ww0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    elapsedRealtime = nw0.R;
                    ww0 = nw0.Q;
                    LX2.c(obj);
                }
                do {
                    C3160bo0 c3160bo02 = MayaForegroundService.p5;
                    if (MayaForegroundService.c6 || SystemClock.elapsedRealtime() >= elapsedRealtime) {
                        c3699dy = ww0.a.S;
                        z = false;
                        if (c3699dy != null && c3699dy.l != null) {
                            z = true;
                        }
                        if (MayaForegroundService.c6) {
                            HN1 hn1 = ww0.a.G4;
                            synchronized (hn1) {
                                hn1.a = Long.MIN_VALUE;
                                hn1.e = null;
                                hn1.i = null;
                            }
                            ww0.a.T2();
                        }
                        File file = W5.a;
                        W5.c("SCAN close pageGone=" + (!MayaForegroundService.c6) + " rec=" + z);
                        return new C7453sy(!z ? "Scanner band kar diya — par video recording abhi chal rahi hai, wo 'recording stop karo' bolne pe rukegi. Ab frames nahi aa rahe." : "Scanner aur camera band kar diya. Ab tumhe koi frame nahi dikh raha — dekhne ke liye dobara kholna padega.", null, true);
                    }
                    nw0.Q = ww0;
                    nw0.R = elapsedRealtime;
                    nw0.U = 1;
                } while (AbstractC4040fJ2.d(100L, nw0) != enumC7579tT);
                return enumC7579tT;
            }
        }
        nw0 = new NW0(this, cs);
        Object obj2 = nw0.S;
        enumC7579tT = EnumC7579tT.N;
        i = nw0.U;
        if (i != 0) {
        }
        do {
            C3160bo0 c3160bo022 = MayaForegroundService.p5;
            if (MayaForegroundService.c6) {
            }
            c3699dy = ww0.a.S;
            z = false;
            if (c3699dy != null) {
                z = true;
            }
            if (MayaForegroundService.c6) {
            }
            File file2 = W5.a;
            W5.c("SCAN close pageGone=" + (!MayaForegroundService.c6) + " rec=" + z);
            return new C7453sy(!z ? "Scanner band kar diya — par video recording abhi chal rahi hai, wo 'recording stop karo' bolne pe rukegi. Ab frames nahi aa rahe." : "Scanner aur camera band kar diya. Ab tumhe koi frame nahi dikh raha — dekhne ke liye dobara kholna padega.", null, true);
        } while (AbstractC4040fJ2.d(100L, nw0) != enumC7579tT);
        return enumC7579tT;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object d(Bitmap bitmap, CS cs) {
        C5601lY0 c5601lY0;
        int i;
        WW0 ww0;
        Bitmap bitmap2;
        Context context;
        WW0 ww02;
        List list;
        if (cs instanceof C5601lY0) {
            c5601lY0 = (C5601lY0) cs;
            int i2 = c5601lY0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5601lY0.V = i2 - Integer.MIN_VALUE;
                Object obj = c5601lY0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5601lY0.V;
                if (i != 0) {
                    LX2.c(obj);
                    Context applicationContext = this.a.getApplicationContext();
                    LV lv = AbstractC7349sY.b;
                    C5851mY0 c5851mY0 = new C5851mY0(applicationContext, null);
                    c5601lY0.Q = this;
                    c5601lY0.R = bitmap;
                    c5601lY0.S = applicationContext;
                    c5601lY0.V = 1;
                    if (KX2.h(lv, c5851mY0, c5601lY0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ww0 = this;
                    bitmap2 = bitmap;
                    context = applicationContext;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ww02 = c5601lY0.Q;
                        LX2.c(obj);
                        list = (List) obj;
                        if (list != null) {
                            return null;
                        }
                        MayaForegroundService mayaForegroundService = ww02.a;
                        C3160bo0 c3160bo0 = MayaForegroundService.p5;
                        mayaForegroundService.s2(list);
                        return PP2.e(list);
                    }
                    context = c5601lY0.S;
                    bitmap2 = c5601lY0.R;
                    ww0 = c5601lY0.Q;
                    LX2.c(obj);
                }
                C5751m90 c5751m90 = C5751m90.a;
                if (!C5751m90.f() || !Y80.g(context)) {
                    return null;
                }
                RV rv = AbstractC7349sY.a;
                C6101nY0 c6101nY0 = new C6101nY0(context, bitmap2, null);
                c5601lY0.Q = ww0;
                c5601lY0.R = null;
                c5601lY0.S = null;
                c5601lY0.V = 2;
                obj = KX2.h(rv, c6101nY0, c5601lY0);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                ww02 = ww0;
                list = (List) obj;
                if (list != null) {
                }
            }
        }
        c5601lY0 = new C5601lY0(this, cs);
        Object obj2 = c5601lY0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5601lY0.V;
        if (i != 0) {
        }
        C5751m90 c5751m902 = C5751m90.a;
        if (!C5751m90.f()) {
        }
        return null;
    }

    public boolean e() {
        if (this.a.R1) {
            return true;
        }
        S5 s5 = this.a.C1;
        if (s5 != null && s5.m()) {
            return true;
        }
        C9109za1 c9109za1 = this.a.D1;
        return c9109za1 != null && c9109za1.k();
    }

    public boolean f() {
        DH dh = this.a.I1;
        return dh != null && dh.h();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object g(CS cs, String str, boolean z) {
        OW0 ow0;
        EnumC7579tT enumC7579tT;
        int i;
        String c;
        WW0 ww0;
        String str2;
        String str3;
        List list;
        Iterator it;
        boolean z2;
        boolean z3;
        long elapsedRealtime;
        WW0 ww02;
        boolean z4;
        if (cs instanceof OW0) {
            ow0 = (OW0) cs;
            int i2 = ow0.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ow0.X = i2 - Integer.MIN_VALUE;
                Object obj = ow0.V;
                enumC7579tT = EnumC7579tT.N;
                i = ow0.X;
                if (i != 0) {
                    LX2.c(obj);
                    MayaForegroundService mayaForegroundService = this.a;
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    if (!mayaForegroundService.f2()) {
                        return new C7453sy("Camera ki permission band hai, isliye camera NAHI khula. User ko bolo: phone ki Settings > Apps > Maya > Permissions > Camera > Allow, phir dobara bolein.", "needs_permission", false);
                    }
                    c = C8266wD0.c(3, 0L);
                    if (c == null) {
                        c = "";
                    }
                    int b = AbstractC2396Xa2.p(c) ? 3 : W70.b(c);
                    if (this.a.t4) {
                        W5.c("FACE look_through_camera during face scan — not opened");
                        return new C7453sy("Face scan abhi chal raha hai — camera DOBARA mat kholo, kuch mat bolo. Uska jawab aate hi wahi batana.", null, true);
                    }
                    if (z) {
                        W5.c("FACE redirect look_through_camera(purpose=face) -> face scan");
                        C5100jY0 c5100jY0 = this.a.F4;
                        ow0.X = 1;
                        obj = c5100jY0.n(str, ow0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        C6251o90 c6251o90 = (C6251o90) obj;
                        return new C7453sy(c6251o90.b, c6251o90.c, c6251o90.a);
                    }
                    if (b == 1) {
                        LV lv = AbstractC7349sY.b;
                        PW0 pw0 = new PW0(this.a, null);
                        ow0.Q = this;
                        ow0.R = str;
                        ow0.S = c;
                        ow0.X = 2;
                        Object h = KX2.h(lv, pw0, ow0);
                        if (h == enumC7579tT) {
                            return enumC7579tT;
                        }
                        ww0 = this;
                        str2 = c;
                        obj = h;
                        str3 = str;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        W5.c("FACE redirect look_through_camera -> face scan");
                        C5100jY0 c5100jY02 = ww0.a.F4;
                        ow0.Q = null;
                        ow0.R = null;
                        ow0.S = null;
                        ow0.X = 3;
                        obj = c5100jY02.n(str3, ow0);
                        if (obj == enumC7579tT) {
                        }
                        C6251o90 c6251o902 = (C6251o90) obj;
                        return new C7453sy(c6251o902.b, c6251o902.c, c6251o902.a);
                    }
                    ww0 = this;
                    MayaForegroundService mayaForegroundService2 = ww0.a;
                    List list2 = GN1.a;
                    String g = AbstractC1815Rl1.g(" ", AbstractC1815Rl1.l("\\s+", AbstractC1815Rl1.l("[^a-z0-9\\s]", c.toLowerCase(Locale.ROOT), " "), " "), " ");
                    list = GN1.a;
                    if (list instanceof Collection) {
                    }
                    it = list.iterator();
                    while (it.hasNext()) {
                    }
                    z2 = false;
                    mayaForegroundService2.u4 = z2;
                    C3160bo0 c3160bo02 = MayaForegroundService.p5;
                    MayaForegroundService.Z5 = AbstractC2396Xa2.u(str, "front", false) ? "front" : "back";
                    if (!r()) {
                    }
                    M92 m92 = MayaForegroundService.X5;
                    Boolean bool = Boolean.TRUE;
                    m92.getClass();
                    m92.j(null, bool);
                    C1310Mp0 c1310Mp0 = MainActivity.k0;
                    z3 = MainActivity.l0;
                    if (!z3) {
                    }
                    elapsedRealtime = SystemClock.elapsedRealtime() + 3500;
                    ww02 = ww0;
                    z4 = z3;
                } else {
                    if (i == 1) {
                        LX2.c(obj);
                        C6251o90 c6251o903 = (C6251o90) obj;
                        return new C7453sy(c6251o903.b, c6251o903.c, c6251o903.a);
                    }
                    if (i == 2) {
                        str2 = ow0.S;
                        str3 = ow0.R;
                        ww0 = ow0.Q;
                        LX2.c(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            ArrayList g2 = W70.g(str2);
                            if (!g2.isEmpty()) {
                                Iterator it2 = g2.iterator();
                                while (it2.hasNext()) {
                                    if (W70.c((String) it2.next())) {
                                    }
                                }
                            }
                            c = str2;
                            str = str3;
                            MayaForegroundService mayaForegroundService22 = ww0.a;
                            List list22 = GN1.a;
                            String g3 = AbstractC1815Rl1.g(" ", AbstractC1815Rl1.l("\\s+", AbstractC1815Rl1.l("[^a-z0-9\\s]", c.toLowerCase(Locale.ROOT), " "), " "), " ");
                            list = GN1.a;
                            if ((list instanceof Collection) || !list.isEmpty()) {
                                it = list.iterator();
                                while (it.hasNext()) {
                                    if (AbstractC1564Pa2.x(g3, (String) it.next(), false)) {
                                        z2 = true;
                                        break;
                                    }
                                }
                            }
                            z2 = false;
                            mayaForegroundService22.u4 = z2;
                            C3160bo0 c3160bo022 = MayaForegroundService.p5;
                            MayaForegroundService.Z5 = AbstractC2396Xa2.u(str, "front", false) ? "front" : "back";
                            if (!r() && ww0.a.G4.a()) {
                                long elapsedRealtime2 = SystemClock.elapsedRealtime() - ww0.a.v4;
                                if (elapsedRealtime2 < 15000) {
                                    AtomicLong atomicLong = AbstractC0389Ds2.a;
                                    if (!AbstractC0389Ds2.a(ww0.a.w4)) {
                                        File file = W5.a;
                                        W5.c("SCAN repeat " + elapsedRealtime2 + "ms — kept quiet");
                                        return new C7453sy("Scanner abhi-abhi isi sawaal pe khula hai aur jawab ho raha hai — is call pe DOBARA kuch mat bolo.", null, true);
                                    }
                                }
                                ww0.a.getClass();
                                return new C7453sy("Scanner pehle se khula hai aur live frames aa rahe hain — abhi jo dikh raha hai usi se user ke sawaal ka jawab do. ".concat(MayaForegroundService.S2()), null, true);
                            }
                            M92 m922 = MayaForegroundService.X5;
                            Boolean bool2 = Boolean.TRUE;
                            m922.getClass();
                            m922.j(null, bool2);
                            C1310Mp0 c1310Mp02 = MainActivity.k0;
                            z3 = MainActivity.l0;
                            if (!z3) {
                                try {
                                    MayaForegroundService mayaForegroundService3 = ww0.a;
                                    Intent intent = new Intent(ww0.a, (Class<?>) MainActivity.class);
                                    intent.addFlags(805306368);
                                    intent.putExtra("open_route", "scanner");
                                    mayaForegroundService3.startActivity(intent);
                                } catch (Exception unused) {
                                }
                            }
                            elapsedRealtime = SystemClock.elapsedRealtime() + 3500;
                            ww02 = ww0;
                            z4 = z3;
                        }
                        W5.c("FACE redirect look_through_camera -> face scan");
                        C5100jY0 c5100jY022 = ww0.a.F4;
                        ow0.Q = null;
                        ow0.R = null;
                        ow0.S = null;
                        ow0.X = 3;
                        obj = c5100jY022.n(str3, ow0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        C6251o90 c6251o9022 = (C6251o90) obj;
                        return new C7453sy(c6251o9022.b, c6251o9022.c, c6251o9022.a);
                    }
                    if (i == 3) {
                        LX2.c(obj);
                        C6251o90 c6251o90222 = (C6251o90) obj;
                        return new C7453sy(c6251o90222.b, c6251o90222.c, c6251o90222.a);
                    }
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    elapsedRealtime = ow0.U;
                    z4 = ow0.T;
                    ww02 = ow0.Q;
                    LX2.c(obj);
                }
                do {
                    ww02.getClass();
                    if (!r() || SystemClock.elapsedRealtime() >= elapsedRealtime) {
                        File file2 = W5.a;
                        W5.c("SCAN open onScreen=" + r() + " wasForeground=" + z4 + " chatty=" + ww02.a.u4);
                        if (r()) {
                            ww02.a.v4 = SystemClock.elapsedRealtime();
                            ww02.a.w4 = AbstractC0389Ds2.a.get();
                        }
                        if (!r()) {
                            ww02.a.getClass();
                            return new C7453sy("Camera scanner screen pe khul gaya, par frames ABHI aane shuru ho rahe hain — abhi kuch describe mat karo. Bas ek chhoti line bolo (\"haan, dekh rahi hoon...\"). 2-3 second me system tumhe khud bolega ki ab batao kya dikh raha hai, aur view badalne par bhi bolega — user ke dobara poochhne ka intezaar nahi karna. User kabhi bhi beech me tok sakta hai; \"scanner/camera band karo\" bole to isi tool ko action='close' ke saath call karo. ".concat(MayaForegroundService.S2()), null, true);
                        }
                        C1310Mp0 c1310Mp03 = MainActivity.k0;
                        boolean z5 = !MainActivity.l0;
                        return new C7453sy(z5 ? "Scanner abhi khula NAHI hai — Maya app screen pe nahi hai aur phone ne mujhe khud saamne aane nahi diya. User ko bolo Maya app khole, scanner apne aap khul jayega. ('Display over other apps' permission on ho to main khud khol sakti hoon.) Jab tak frames na aayein, kuch dikhne ka dawa mat karo." : "Scanner abhi khula NAHI hai — screen nahi badli. User ko bolo neeche 'Scan' tab dabaye. Jab tak frames na aayein, kuch dikhne ka dawa mat karo.", z5 ? "blocked_by_os" : "error", false);
                    }
                    ow0.Q = ww02;
                    ow0.R = null;
                    ow0.S = null;
                    ow0.T = z4;
                    ow0.U = elapsedRealtime;
                    ow0.X = 4;
                } while (AbstractC4040fJ2.d(100L, ow0) != enumC7579tT);
                return enumC7579tT;
            }
        }
        ow0 = new OW0(this, cs);
        Object obj2 = ow0.V;
        enumC7579tT = EnumC7579tT.N;
        i = ow0.X;
        if (i != 0) {
        }
        do {
            ww02.getClass();
            if (r()) {
            }
            File file22 = W5.a;
            W5.c("SCAN open onScreen=" + r() + " wasForeground=" + z4 + " chatty=" + ww02.a.u4);
            if (r()) {
            }
            if (!r()) {
            }
        } while (AbstractC4040fJ2.d(100L, ow0) != enumC7579tT);
        return enumC7579tT;
    }

    public String h() {
        String concat;
        C1954Su0 c1954Su0;
        String str;
        String l = C0628Ga1.i.m(this.a.getApplicationContext()).l();
        C9109za1 c9109za1 = this.a.D1;
        String str2 = "";
        if (c9109za1 != null) {
            String str3 = null;
            if (c9109za1.k() && (c1954Su0 = c9109za1.q) != null) {
                Map map = AbstractC2650Zm0.a;
                String str4 = c1954Su0.a;
                String str5 = c1954Su0.b;
                long f = BU2.f((System.currentTimeMillis() - c1954Su0.c) / 1000, 0L);
                if (f >= 90) {
                    f /= 60;
                    str = " min";
                } else {
                    str = " sec";
                }
                String g = AbstractC5894mj.g(f, str);
                String p0 = AbstractC1564Pa2.p0(90, AbstractC1564Pa2.s0(str5).toString().replace('\n', ' '));
                StringBuilder o = AbstractC8195vw.o("Abhi chal raha hai: ", str4, p0.length() == 0 ? "" : AbstractC1815Rl1.g(" (", p0, ")"), ", ", g);
                o.append(" se.");
                str3 = o.toString();
            }
            if (str3 != null && (concat = "\n".concat(str3)) != null) {
                str2 = concat;
            }
        }
        return AbstractC5894mj.j(l, str2);
    }

    public void i(float f, boolean z) {
        EnumC5732m41 enumC5732m41 = (EnumC5732m41) MayaForegroundService.D5.getValue();
        U41 u41 = this.a.O;
        boolean z2 = false;
        if (u41 != null && u41.e0.R()) {
            z2 = true;
        }
        M92 m92 = MayaForegroundService.H5;
        Boolean valueOf = Boolean.valueOf(z2);
        m92.getClass();
        m92.j(null, valueOf);
        if (z && (enumC5732m41 == EnumC5732m41.Q || z2)) {
            M92 m922 = MayaForegroundService.w6;
            Float valueOf2 = Float.valueOf(f);
            m922.getClass();
            m922.j(null, valueOf2);
            return;
        }
        if (z || enumC5732m41 != EnumC5732m41.P || z2) {
            return;
        }
        M92 m923 = MayaForegroundService.w6;
        Float valueOf3 = Float.valueOf(f);
        m923.getClass();
        m923.j(null, valueOf3);
    }

    public void j(QC qc) {
        boolean z = false;
        if (qc.a) {
            MayaForegroundService mayaForegroundService = this.a;
            mayaForegroundService.X2 = null;
            synchronized (mayaForegroundService.H3) {
                C4843iW0 c4843iW0 = mayaForegroundService.I3;
                if (c4843iW0 != null) {
                    if (c4843iW0.d && !AbstractC2396Xa2.u(qc.b, "[", false)) {
                        c4843iW0.c = qc;
                        c4843iW0.d = false;
                    }
                }
            }
            this.a.q2 = 0;
            SJ0 sj0 = SJ0.j;
            YJ0 yj0 = this.a.S2;
            C3290cK0 c3290cK0 = AbstractC3541dK0.a;
            C3290cK0 c3290cK02 = AbstractC3541dK0.a;
            boolean z2 = this.a.A2 > 0;
            synchronized (sj0) {
                if (yj0 != null && z2) {
                    try {
                        YJ0 yj02 = c3290cK02.e;
                        if (yj02 == null) {
                            yj02 = YJ0.FAST;
                        }
                        if (yj0 == yj02 && !sj0.b()) {
                            sj0.d = 0;
                        }
                        if (yj0 == SJ0.a(c3290cK02)) {
                            sj0.f = 0;
                        }
                    } finally {
                    }
                }
            }
            MayaForegroundService.h0(this.a, true, qc.b);
            HN1 hn1 = this.a.G4;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            synchronized (hn1) {
                if (hn1.a() && hn1.b) {
                    hn1.c = elapsedRealtime;
                    int[] iArr = hn1.e;
                    if (iArr != null) {
                        hn1.i = iArr;
                    }
                }
            }
        } else {
            MayaForegroundService mayaForegroundService2 = this.a;
            mayaForegroundService2.Y2 = null;
            mayaForegroundService2.A2++;
            MayaForegroundService mayaForegroundService3 = this.a;
            mayaForegroundService3.w0 = 0;
            MayaForegroundService.h0(mayaForegroundService3, false, qc.b);
            MayaForegroundService mayaForegroundService4 = this.a;
            String str = qc.b;
            mayaForegroundService4.getClass();
            String obj = AbstractC1564Pa2.s0(str).toString();
            if (obj.length() != 0) {
                try {
                    mayaForegroundService4.m2(obj);
                    C5735m50 c5735m50 = (C5735m50) mayaForegroundService4.W0.getValue();
                    EnumC4233g50 enumC4233g50 = EnumC4233g50.N;
                    String p0 = AbstractC1564Pa2.p0(200, obj);
                    R2 r2 = R2.N;
                    Context applicationContext = mayaForegroundService4.getApplicationContext();
                    U41 u41 = mayaForegroundService4.O;
                    if (u41 != null && u41.e0.R()) {
                        z = true;
                    }
                    C5735m50.h(c5735m50, enumC4233g50, p0, r2, C7562tO2.E(8, applicationContext, z, mayaForegroundService4.t0), null, null, null, null, 240);
                } catch (Throwable unused) {
                }
            }
        }
        MayaForegroundService mayaForegroundService5 = this.a;
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        mayaForegroundService5.F2(qc);
    }

    public void k(String str, boolean z) {
        C4843iW0 c4843iW0;
        int i;
        QC qc = new QC(str, z, false);
        if (z) {
            MayaForegroundService mayaForegroundService = this.a;
            mayaForegroundService.X2 = qc;
            U41 u41 = mayaForegroundService.O;
            if (u41 != null) {
                C5482l41 Q = u41.Q();
                synchronized (mayaForegroundService.H3) {
                    c4843iW0 = mayaForegroundService.I3;
                    if (c4843iW0 != null && c4843iW0.a == Q.a) {
                        if (c4843iW0.d) {
                            c4843iW0.c = qc;
                        }
                        c4843iW0 = null;
                    }
                    C4843iW0 c4843iW02 = new C4843iW0(Q.a, new C7748u82(Q.g, mayaForegroundService.J3.a));
                    c4843iW02.c = qc;
                    mayaForegroundService.I3 = c4843iW02;
                }
                if (c4843iW0 != null && (i = c4843iW0.f) >= 0) {
                    try {
                        C6139nh2 c6139nh2 = C6139nh2.a;
                        C6139nh2.l(i, 1.0d);
                    } catch (Throwable unused) {
                    }
                }
                KX2.d(mayaForegroundService.N, null, 0, new C2713a11(mayaForegroundService, null), 3);
            }
        } else {
            this.a.Y2 = qc;
        }
        MayaForegroundService mayaForegroundService2 = this.a;
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        mayaForegroundService2.O1();
    }

    public void l(boolean z) {
        this.a.U0 = z;
        if (!z) {
            M92 m92 = MayaForegroundService.r6;
            H30 h30 = H30.N;
            m92.getClass();
            m92.j(null, h30);
        }
        if (z) {
            return;
        }
        MayaForegroundService mayaForegroundService = this.a;
        System.currentTimeMillis();
        mayaForegroundService.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0193 A[Catch: all -> 0x0245, TryCatch #1 {all -> 0x0245, blocks: (B:20:0x009b, B:21:0x00a6, B:23:0x00ac, B:25:0x00ba, B:27:0x00c8, B:30:0x00d3, B:33:0x00ea, B:35:0x00fc, B:37:0x0107, B:38:0x0110, B:40:0x0123, B:42:0x0154, B:47:0x0168, B:49:0x0171, B:54:0x0180, B:56:0x0193, B:58:0x0185, B:60:0x018d, B:63:0x0196, B:65:0x01ab, B:69:0x01b7, B:71:0x01bf, B:74:0x01cc, B:78:0x01d7, B:80:0x01df, B:83:0x01f2, B:85:0x01fe, B:87:0x0208, B:89:0x0217, B:91:0x021b, B:92:0x021e, B:101:0x00e1), top: B:19:0x009b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void n(String str, JSONObject jSONObject, boolean z, String str2, long j, boolean z2, String str3) {
        EnumC2447Xn1 enumC2447Xn1;
        String str4 = str3;
        C5343kW0 c5343kW0 = this.a.n3;
        if (c5343kW0 != null && c5343kW0.e > 0) {
            c5343kW0.h.add(new C7561tO1(str, str2, str4, z));
        }
        MayaForegroundService mayaForegroundService = this.a;
        synchronized (mayaForegroundService.s1) {
            try {
                if (!mayaForegroundService.t1 || !z || WO0.c.contains(str) || C3256cB2.d.contains(str)) {
                    MayaForegroundService.o2("tool " + str + " ok=" + z + " rec=" + mayaForegroundService.t1);
                } else {
                    mayaForegroundService.x1.add(new UO0(str, jSONObject));
                    MayaForegroundService.k0(mayaForegroundService);
                    mayaForegroundService.G2();
                    MayaForegroundService.o2("step " + mayaForegroundService.x1.size() + " captured: " + str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        MayaForegroundService mayaForegroundService2 = this.a;
        mayaForegroundService2.getClass();
        try {
            List list = AbstractC4484h50.a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                linkedHashMap.put(next, jSONObject.optString(next));
            }
            String a = AbstractC4484h50.a(str, linkedHashMap);
            Context applicationContext = mayaForegroundService2.getApplicationContext();
            U41 u41 = mayaForegroundService2.O;
            C3982f50 E = C7562tO2.E(8, applicationContext, u41 != null && u41.e0.R(), mayaForegroundService2.t0);
            List list2 = AbstractC2551Yn1.a;
            C1727Qp1 c1727Qp1 = z ? null : new C1727Qp1(EnumC2447Xn1.T, M90.Q);
            C5735m50 c5735m50 = (C5735m50) mayaForegroundService2.W0.getValue();
            EnumC4233g50 enumC4233g50 = EnumC4233g50.O;
            R2 r2 = R2.O;
            C1727Qp1 c1727Qp12 = c1727Qp1;
            Long h = C5735m50.h(c5735m50, enumC4233g50, a, r2, E, Collections.singletonList(str), c1727Qp1 != null ? (EnumC2447Xn1) c1727Qp1.N : null, c1727Qp1 != null ? (M90) c1727Qp1.O : null, null, 128);
            if (h != null) {
                long longValue = h.longValue();
                List singletonList = Collections.singletonList(str);
                C3731e50 c3731e50 = new C3731e50(longValue, longValue, enumC4233g50, a, r2, singletonList, E, (EnumC2447Xn1) null, (M90) null, (List) null, 1920);
                C3731e50 c3731e502 = mayaForegroundService2.e1;
                if (c3731e502 != null) {
                    boolean l2 = MayaForegroundService.l2(c3731e502, c3731e50);
                    long j2 = longValue - c3731e502.b;
                    if (j2 >= 0 && j2 <= 60000) {
                        List list3 = c3731e502.f;
                        boolean z3 = (list3.isEmpty() ^ true) && list3.equals(singletonList);
                        if (z3 && l2) {
                            enumC2447Xn1 = EnumC2447Xn1.R;
                        } else if (z3 && !TX2.b(c3731e502.d, a)) {
                            enumC2447Xn1 = EnumC2447Xn1.P;
                        }
                        if (enumC2447Xn1 != null) {
                            mayaForegroundService2.I1(enumC2447Xn1, c3731e502);
                        }
                    }
                    enumC2447Xn1 = null;
                    if (enumC2447Xn1 != null) {
                    }
                }
                mayaForegroundService2.e1 = c3731e50;
                C7314sP0 c7314sP0 = new C7314sP0();
                c7314sP0.put("tool", str);
                c7314sP0.put("summary", a);
                if (str2 != null) {
                    String str5 = AbstractC2396Xa2.p(str2) ^ true ? str2 : null;
                    if (str5 != null) {
                    }
                }
                c7314sP0.put("via_gateway", String.valueOf(z2));
                if (!z && str4 != null) {
                    if (!(!AbstractC2396Xa2.p(str3))) {
                        str4 = null;
                    }
                    if (str4 != null) {
                    }
                }
                mayaForegroundService2.y2("tool", str, c7314sP0.b(), Boolean.valueOf(z), j > 0 ? Long.valueOf(j) : null);
                if (!z && !SK.D(AbstractC0365Dm2.a, str2)) {
                    DC1.h.r(mayaForegroundService2.getApplicationContext()).f(str);
                }
                if (c1727Qp12 == null) {
                    F82 f82 = mayaForegroundService2.b1;
                    if (f82 != null) {
                        f82.g(null);
                    }
                    mayaForegroundService2.X0 = h;
                    mayaForegroundService2.Y0 = System.currentTimeMillis();
                    mayaForegroundService2.Z0 = false;
                    mayaForegroundService2.a1 = str;
                    mayaForegroundService2.b1 = KX2.d(mayaForegroundService2.N, null, 0, new C4463h01(mayaForegroundService2, longValue, str, null), 3);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void o() {
        U41 u41;
        this.a.M0 = System.currentTimeMillis();
        MayaForegroundService mayaForegroundService = this.a;
        mayaForegroundService.O0 = mayaForegroundService.M0;
        HN1 hn1 = this.a.G4;
        synchronized (hn1) {
            hn1.d = 0;
        }
        MayaForegroundService mayaForegroundService2 = this.a;
        mayaForegroundService2.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - mayaForegroundService2.E2 < 60000 || (u41 = mayaForegroundService2.O) == null || mayaForegroundService2.d0) {
            return;
        }
        mayaForegroundService2.E2 = currentTimeMillis;
        String i = AbstractC3830eU.i(currentTimeMillis, new SimpleDateFormat("EEEE, dd MMM yyyy, hh:mm a", Locale.ENGLISH));
        try {
            if (u41.Y != null) {
                return;
            }
            u41.W("[CLOCK] Abhi ka sahi time: " + i + ". Isi ko use karo; get_current_time sirf doosre timezone ke liye.");
        } catch (Throwable unused) {
        }
    }

    public C0469Em2 p(String str, Map map) {
        C9109za1 c9109za1;
        String str2;
        Object obj;
        String str3;
        String str4;
        F82 f82 = this.a.B1;
        if (f82 != null && f82.c()) {
            return new C0469Em2("Ek task already chal raha hai, ruko.", "nothing_to_do");
        }
        S5 s5 = this.a.C1;
        if ((s5 != null && s5.m()) || ((c9109za1 = this.a.D1) != null && c9109za1.k())) {
            return new C0469Em2("Abhi ek agent/mission task chal raha hai — pehle usse khatam hone do.", "nothing_to_do");
        }
        TO0 to0 = this.a.q1;
        if (to0 == null) {
            to0 = null;
        }
        QO0 e = to0.e(str);
        if (e == null) {
            TO0 to02 = this.a.q1;
            String R = SK.R((to02 != null ? to02 : null).a(), ", ", null, null, ZR0.m0, 30);
            return new C0469Em2(AbstractC3830eU.k("'", str, "' naam ka koi task mujhe sikhaya nahi gaya. ", AbstractC2396Xa2.p(R) ? "Abhi tak koi task sikhaya hi nahi hai — pehle sikhao na." : AbstractC1815Rl1.g("Ye aate hain mujhe: ", R, ".")), "not_found");
        }
        List<String> b = e.b();
        String str5 = (String) map.get("*");
        if (str5 == null || (str2 = AbstractC1564Pa2.s0(str5).toString()) == null || str2.length() == 0) {
            str2 = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str6 : b) {
            Iterator it = map.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (AbstractC2396Xa2.o((String) ((Map.Entry) obj).getKey(), str6)) {
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) obj;
            if (entry == null || (str4 = (String) entry.getValue()) == null || (str3 = AbstractC1564Pa2.s0(str4).toString()) == null) {
                str3 = b.size() == 1 ? str2 : null;
            }
            if (str3 != null && str3.length() != 0) {
                linkedHashMap.put(str6, str3);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : b) {
            if (!linkedHashMap.keySet().contains((String) obj2)) {
                arrayList.add(obj2);
            }
        }
        if (!(!arrayList.isEmpty())) {
            MayaForegroundService mayaForegroundService = this.a;
            String str7 = "play '" + e.b + "' with slots " + SK.R(linkedHashMap.keySet(), ",", null, null, null, 62);
            mayaForegroundService.getClass();
            MayaForegroundService.o2(str7);
            MayaForegroundService mayaForegroundService2 = this.a;
            F82 f822 = mayaForegroundService2.B1;
            if (f822 != null) {
                f822.g(null);
            }
            mayaForegroundService2.B1 = KX2.d(mayaForegroundService2.N, null, 0, new C2718a21(e, mayaForegroundService2, linkedHashMap, null), 3);
            return null;
        }
        MayaForegroundService mayaForegroundService3 = this.a;
        String str8 = "play '" + e.b + "' waiting for slots: " + SK.R(arrayList, ",", null, null, null, 62);
        mayaForegroundService3.getClass();
        MayaForegroundService.o2(str8);
        return new C0469Em2("Is task ke liye ye cheezein chahiye: " + SK.R(arrayList, ", ", null, null, null, 62) + ". Boss se poochho aur `play_macro` dobara call karo (param me '" + SK.K(arrayList) + "=<value>' bhej dena) — bina value ke chalane se purani hi cheez repeat ho jayegi.", "needs_input");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object q(int i, CS cs, String str) {
        QW0 qw0;
        int i2;
        WW0 ww0;
        C3699dy c3699dy;
        if (cs instanceof QW0) {
            qw0 = (QW0) cs;
            int i3 = qw0.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                qw0.V = i3 - Integer.MIN_VALUE;
                Object obj = qw0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = qw0.V;
                if (i2 != 0) {
                    LX2.c(obj);
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    MayaForegroundService mayaForegroundService = this.a;
                    if (!mayaForegroundService.f2()) {
                        return new C7453sy("Camera ki permission band hai, isliye camera NAHI khula. User ko bolo: phone ki Settings > Apps > Maya > Permissions > Camera > Allow, phir dobara bolein.", "needs_permission", false);
                    }
                    C3699dy c3699dy2 = mayaForegroundService.S;
                    if (c3699dy2 != null && c3699dy2.g != null) {
                        int l = BU2.l(i, 1, 60);
                        qw0.Q = i;
                        qw0.V = 1;
                        obj = MayaForegroundService.z0(mayaForegroundService, str, l, qw0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        return new C7453sy(!booleanValue ? AbstractC5894mj.i("Scanner me ", i, " second ka video record ho raha hai 🎥 — khud save ho jayega.") : "Video start nahi hua 🥺", null, booleanValue);
                    }
                    qw0.R = this;
                    qw0.S = str;
                    qw0.Q = i;
                    qw0.V = 2;
                    if (mayaForegroundService.R1(qw0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ww0 = this;
                    MayaForegroundService mayaForegroundService2 = ww0.a;
                    c3699dy = mayaForegroundService2.S;
                    if (c3699dy == null) {
                    }
                    qw0.R = null;
                    qw0.S = null;
                    qw0.V = 3;
                    RV rv = AbstractC7349sY.a;
                    obj = KX2.h(AbstractC5315kP0.a, new C1965Sx(i, c3699dy, str, null), qw0);
                    if (obj == enumC7579tT) {
                    }
                } else {
                    if (i2 == 1) {
                        i = qw0.Q;
                        LX2.c(obj);
                        boolean booleanValue2 = ((Boolean) obj).booleanValue();
                        return new C7453sy(!booleanValue2 ? AbstractC5894mj.i("Scanner me ", i, " second ka video record ho raha hai 🎥 — khud save ho jayega.") : "Video start nahi hua 🥺", null, booleanValue2);
                    }
                    if (i2 == 2) {
                        i = qw0.Q;
                        str = qw0.S;
                        ww0 = qw0.R;
                        LX2.c(obj);
                        MayaForegroundService mayaForegroundService22 = ww0.a;
                        c3699dy = mayaForegroundService22.S;
                        if (c3699dy == null) {
                            c3699dy = new C3699dy(mayaForegroundService22.getApplicationContext());
                            ww0.a.S = c3699dy;
                        }
                        qw0.R = null;
                        qw0.S = null;
                        qw0.V = 3;
                        RV rv2 = AbstractC7349sY.a;
                        obj = KX2.h(AbstractC5315kP0.a, new C1965Sx(i, c3699dy, str, null), qw0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                    }
                }
                C1134Kx c1134Kx = (C1134Kx) obj;
                return new C7453sy(c1134Kx.b, null, c1134Kx.a);
            }
        }
        qw0 = new QW0(this, cs);
        Object obj2 = qw0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = qw0.V;
        if (i2 != 0) {
        }
        C1134Kx c1134Kx2 = (C1134Kx) obj2;
        return new C7453sy(c1134Kx2.b, null, c1134Kx2.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object s(CS cs) {
        RW0 rw0;
        int i;
        C5081jT1 c5081jT1;
        if (cs instanceof RW0) {
            rw0 = (RW0) cs;
            int i2 = rw0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rw0.S = i2 - Integer.MIN_VALUE;
                Object obj = rw0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = rw0.S;
                if (i != 0) {
                    LX2.c(obj);
                    C5843mW0 c5843mW0 = this.a.n4;
                    rw0.S = 1;
                    obj = c5843mW0.e("", "", rw0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                c5081jT1 = (C5081jT1) obj;
                if (c5081jT1.a) {
                    W5.c("SELFIE redirect take_photo: coach not shown, plain shot");
                    return null;
                }
                W5.c("SELFIE redirect take_photo -> coach");
                return new C7453sy(c5081jT1.b, null, true);
            }
        }
        rw0 = new RW0(this, cs);
        Object obj2 = rw0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = rw0.S;
        if (i != 0) {
        }
        c5081jT1 = (C5081jT1) obj2;
        if (c5081jT1.a) {
        }
    }

    public void t(String str, boolean z) {
        String sb;
        String sb2;
        Object obj;
        Object value;
        Map map;
        boolean z2;
        C4109fb b;
        Object value2;
        Map map2;
        String str2;
        boolean z3;
        Object obj2;
        char charAt;
        String sb3;
        String sb4;
        C6534pH1 c6534pH1 = AbstractC5769mD2.a;
        ArrayList arrayList = new ArrayList();
        String replace = AbstractC2396Xa2.s(str, "\r\n", "\n", false).replace('\r', '\n');
        for (int i = 0; i < 3; i++) {
            C3577dT0 a = YV2.a(Pattern.compile("\\\\sqrt\\s*\\{([^{}]*)\\}").matcher(replace), 0, replace);
            if (a == null) {
                sb3 = replace.toString();
            } else {
                int length = replace.length();
                StringBuilder sb5 = new StringBuilder(length);
                int i2 = 0;
                do {
                    sb5.append((CharSequence) replace, i2, a.b().N);
                    sb5.append((CharSequence) ("√(" + a.a().get(1) + ")"));
                    i2 = a.b().O + 1;
                    a = a.c();
                    if (i2 >= length) {
                        break;
                    }
                } while (a != null);
                if (i2 < length) {
                    sb5.append((CharSequence) replace, i2, length);
                }
                sb3 = sb5.toString();
            }
            C3577dT0 a2 = YV2.a(Pattern.compile("\\\\(?:text|mathrm|mathbf|mathit|operatorname)\\s*\\{([^{}]*)\\}").matcher(sb3), 0, sb3);
            if (a2 == null) {
                sb4 = sb3.toString();
            } else {
                int length2 = sb3.length();
                StringBuilder sb6 = new StringBuilder(length2);
                int i3 = 0;
                do {
                    sb6.append((CharSequence) sb3, i3, a2.b().N);
                    sb6.append((CharSequence) a2.a().get(1));
                    i3 = a2.b().O + 1;
                    a2 = a2.c();
                    if (i3 >= length2) {
                        break;
                    }
                } while (a2 != null);
                if (i3 < length2) {
                    sb6.append((CharSequence) sb3, i3, length2);
                }
                sb4 = sb6.toString();
            }
            C3577dT0 a3 = YV2.a(Pattern.compile("\\\\[dt]?frac\\s*\\{([^{}]*)\\}\\s*\\{([^{}]*)\\}").matcher(sb4), 0, sb4);
            if (a3 == null) {
                replace = sb4.toString();
            } else {
                int length3 = sb4.length();
                StringBuilder sb7 = new StringBuilder(length3);
                int i4 = 0;
                do {
                    sb7.append((CharSequence) sb4, i4, a3.b().N);
                    sb7.append((CharSequence) ("(" + a3.a().get(1) + ")/(" + a3.a().get(2) + ")"));
                    i4 = a3.b().O + 1;
                    a3 = a3.c();
                    if (i4 >= length3) {
                        break;
                    }
                } while (a3 != null);
                if (i4 < length3) {
                    sb7.append((CharSequence) sb4, i4, length3);
                }
                replace = sb7.toString();
            }
        }
        C3577dT0 a4 = YV2.a(Pattern.compile("([_^])\\s*\\{([^{}]*)\\}").matcher(replace), 0, replace);
        if (a4 == null) {
            sb = replace.toString();
        } else {
            int length4 = replace.length();
            StringBuilder sb8 = new StringBuilder(length4);
            int i5 = 0;
            do {
                sb8.append((CharSequence) replace, i5, a4.b().N);
                Object obj3 = a4.a().get(1);
                Object obj4 = a4.a().get(2);
                StringBuilder sb9 = new StringBuilder();
                sb9.append(obj3);
                sb9.append(obj4);
                sb8.append((CharSequence) sb9.toString());
                i5 = a4.b().O + 1;
                a4 = a4.c();
                if (i5 >= length4) {
                    break;
                }
            } while (a4 != null);
            if (i5 < length4) {
                sb8.append((CharSequence) replace, i5, length4);
            }
            sb = sb8.toString();
        }
        for (C1727Qp1 c1727Qp1 : AbstractC5769mD2.e) {
            sb = AbstractC2396Xa2.s(sb, (String) c1727Qp1.N, (String) c1727Qp1.O, false);
        }
        String str3 = "";
        String s = AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(sb, "\\[", "", false), "\\]", "", false), "\\(", "", false), "\\)", "", false), "\\{", "{", false), "\\}", "}", false), "\\%", "%", false), "\\&", "&", false), "\\_", "_", false), "\\#", "#", false);
        StringBuilder sb10 = new StringBuilder(s.length());
        int i6 = 0;
        while (i6 < s.length()) {
            if (s.charAt(i6) != '\\') {
                i6 = AbstractC5894mj.c(s, i6, sb10, i6, 1);
            } else {
                int i7 = i6;
                while (i7 < s.length() && s.charAt(i7) == '\\') {
                    i7++;
                }
                char charAt2 = i7 < s.length() ? s.charAt(i7) : ' ';
                if (charAt2 == 'n' || charAt2 == 't') {
                    i6 = i7 + 1;
                    int i8 = i6;
                    while (i8 < s.length() && (('a' <= (charAt = s.charAt(i8)) && charAt < '{') || ('A' <= charAt && charAt < '['))) {
                        i8++;
                    }
                    String substring = s.substring(i7, i8);
                    if (substring.length() <= 1 || !AbstractC5769mD2.d.contains(substring)) {
                        sb10.append(charAt2 == 'n' ? '\n' : ' ');
                    } else {
                        sb10.append('\\');
                        sb10.append(substring);
                        i6 = i8;
                    }
                } else {
                    sb10.append((CharSequence) s, i6, i7);
                    i6 = i7;
                }
            }
        }
        String s2 = AbstractC2396Xa2.s(Pattern.compile("<br\\s*/?>", C0779Hm0.b(2)).matcher(sb10.toString()).replaceAll("\n"), "\\\\", "\n", false);
        C3577dT0 a5 = YV2.a(Pattern.compile("\\\\([a-zA-Z]+)").matcher(s2), 0, s2);
        if (a5 == null) {
            sb2 = s2.toString();
        } else {
            int length5 = s2.length();
            StringBuilder sb11 = new StringBuilder(length5);
            int i9 = 0;
            do {
                sb11.append((CharSequence) s2, i9, a5.b().N);
                sb11.append((CharSequence) a5.a().get(1));
                i9 = a5.b().O + 1;
                a5 = a5.c();
                if (i9 >= length5) {
                    break;
                }
            } while (a5 != null);
            if (i9 < length5) {
                sb11.append((CharSequence) s2, i9, length5);
            }
            sb2 = sb11.toString();
        }
        Iterator it = AbstractC1564Pa2.d0(sb2, new char[]{'\n'}, 0, 6).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String obj5 = AbstractC1564Pa2.s0((String) it.next()).toString();
            if (obj5.length() != 0) {
                if (obj5.equals("---") || obj5.equals("***") || obj5.equals("___")) {
                    z3 = false;
                    obj2 = C5672lq.a;
                } else {
                    if (AbstractC2396Xa2.u(obj5, "###", false)) {
                        obj2 = new C6172nq(AbstractC5769mD2.b(3, obj5), false);
                    } else if (AbstractC2396Xa2.u(obj5, "##", false)) {
                        obj2 = new C6172nq(AbstractC5769mD2.b(2, obj5), false);
                    } else if (AbstractC2396Xa2.u(obj5, "#", false)) {
                        obj2 = new C6172nq(AbstractC5769mD2.b(1, obj5), true);
                    } else if (AbstractC2396Xa2.u(obj5, "- ", false)) {
                        obj2 = new C5422kq(AbstractC5769mD2.a(AbstractC1564Pa2.X("- ", obj5)));
                    } else if (AbstractC2396Xa2.u(obj5, "* ", false)) {
                        obj2 = new C5422kq(AbstractC5769mD2.a(AbstractC1564Pa2.X("* ", obj5)));
                    } else {
                        if (AbstractC2396Xa2.u(obj5, "• ", false)) {
                            obj2 = new C5422kq(AbstractC5769mD2.a(AbstractC1564Pa2.X("• ", obj5)));
                        } else {
                            C6534pH1 c6534pH12 = AbstractC5769mD2.c;
                            if (c6534pH12.e(obj5)) {
                                obj2 = new C5422kq(AbstractC5769mD2.a((String) ((C3076bT0) YV2.a(c6534pH12.N.matcher(obj5), 0, obj5).a()).get(1)));
                            } else {
                                C6534pH1 c6534pH13 = AbstractC5769mD2.b;
                                if (c6534pH13.e(obj5)) {
                                    List d0 = AbstractC1564Pa2.d0((String) ((C3076bT0) YV2.a(c6534pH13.N.matcher(obj5), 0, obj5).a()).get(1), new char[]{'|'}, 2, 2);
                                    String t0 = AbstractC1564Pa2.t0(AbstractC1564Pa2.s0((String) d0.get(0)).toString(), '\"');
                                    String str4 = (String) SK.N(1, d0);
                                    String obj6 = str4 != null ? AbstractC1564Pa2.s0(str4).toString() : null;
                                    if (obj6 == null) {
                                        obj6 = "";
                                    }
                                    obj2 = new C6422oq(t0, AbstractC1815Rl1.l("\\s+", AbstractC1564Pa2.s0(t0).toString().toLowerCase(Locale.ROOT), " "), AbstractC5769mD2.a(obj6));
                                } else {
                                    C6534pH1 c6534pH14 = AbstractC5769mD2.a;
                                    if (c6534pH14.e(obj5)) {
                                        C3577dT0 a6 = YV2.a(c6534pH14.N.matcher(obj5), 0, obj5);
                                        z3 = false;
                                        obj2 = new C6672pq(((String) ((C3076bT0) a6.a()).get(1)).toLowerCase(Locale.ROOT), AbstractC5769mD2.a(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0((String) ((C3076bT0) a6.a()).get(2)).toString(), '\"')));
                                    } else {
                                        z3 = false;
                                        obj2 = AbstractC1564Pa2.f0(obj5, '$') ? new C5922mq(AbstractC5769mD2.a(AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(obj5, '$')).toString())) : new C6922qq(AbstractC5769mD2.a(obj5));
                                    }
                                }
                            }
                        }
                        z3 = false;
                    }
                    z3 = false;
                }
                if (!(obj2 instanceof C6922qq ? AbstractC2396Xa2.p(((C6922qq) obj2).a) : obj2 instanceof C5422kq ? AbstractC2396Xa2.p(((C5422kq) obj2).a) : obj2 instanceof C6172nq ? AbstractC2396Xa2.p(((C6172nq) obj2).a) : obj2 instanceof C5922mq ? AbstractC2396Xa2.p(((C5922mq) obj2).a) : obj2 instanceof C6422oq ? AbstractC2396Xa2.p(((C6422oq) obj2).a) : z3)) {
                    arrayList.add(obj2);
                }
            }
        }
        if (z) {
            arrayList = SK.d0(arrayList, ((C6769qD2) MayaForegroundService.C6.getValue()).b);
        }
        C6534pH1 c6534pH15 = AbstractC5769mD2.a;
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            AbstractC7171rq abstractC7171rq = (AbstractC7171rq) obj;
            if ((abstractC7171rq instanceof C6172nq) && ((C6172nq) abstractC7171rq).b) {
                break;
            }
        }
        C6172nq c6172nq = obj instanceof C6172nq ? (C6172nq) obj : null;
        if (c6172nq != null && (str2 = c6172nq.a) != null) {
            str3 = str2;
        }
        if (AbstractC2396Xa2.p(str3)) {
            str3 = ((C6769qD2) MayaForegroundService.C6.getValue()).a;
        }
        M92 m92 = MayaForegroundService.C6;
        C6769qD2 c6769qD2 = new C6769qD2(str3, arrayList);
        m92.getClass();
        m92.j(null, c6769qD2);
        C0066Aq v = C0066Aq.g.v(this.a.getApplicationContext());
        ArrayList arrayList2 = new ArrayList();
        for (Object obj7 : arrayList) {
            if (obj7 instanceof C6422oq) {
                arrayList2.add(obj7);
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            C6422oq c6422oq = (C6422oq) it3.next();
            String str5 = c6422oq.b;
            String str6 = c6422oq.a;
            if (!AbstractC2396Xa2.p(str5) && !AbstractC2396Xa2.p(str6)) {
                AbstractC8171vq abstractC8171vq = (AbstractC8171vq) ((Map) v.b.getValue()).get(str5);
                if (!(abstractC8171vq instanceof C7671tq) && !(abstractC8171vq instanceof C7921uq)) {
                    byte[] c = VA1.c(v.e, str6);
                    if (c == null || (b = C0066Aq.b(c)) == null) {
                        M92 m922 = v.b;
                        do {
                            value = m922.getValue();
                            map = (Map) value;
                            AbstractC8171vq abstractC8171vq2 = (AbstractC8171vq) map.get(str5);
                            z2 = ((abstractC8171vq2 instanceof C7671tq) || (abstractC8171vq2 instanceof C7921uq)) ? false : true;
                            if (z2) {
                                C7671tq c7671tq = C7671tq.a;
                                if (map.isEmpty()) {
                                    map = Collections.singletonMap(str5, c7671tq);
                                } else {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                                    linkedHashMap.put(str5, c7671tq);
                                    map = linkedHashMap;
                                }
                            }
                        } while (!m922.h(value, map));
                        if (z2) {
                            v.d.o(new C8671xq(str5, str6));
                        }
                    } else {
                        M92 m923 = v.b;
                        do {
                            value2 = m923.getValue();
                            Map map3 = (Map) value2;
                            C7921uq c7921uq = new C7921uq(b);
                            if (map3.isEmpty()) {
                                map2 = Collections.singletonMap(str5, c7921uq);
                            } else {
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap(map3);
                                linkedHashMap2.put(str5, c7921uq);
                                map2 = linkedHashMap2;
                            }
                        } while (!m923.h(value2, map2));
                    }
                }
            }
        }
        M92 m924 = MayaForegroundService.A6;
        Boolean bool = Boolean.TRUE;
        m924.getClass();
        m924.j(null, bool);
    }

    public boolean u(String str, byte[] bArr) {
        Object rk1;
        try {
            U41 u41 = this.a.O;
            if (u41 != null) {
                InterfaceC3945ew2 interfaceC3945ew2 = u41.W;
                if (interfaceC3945ew2 == null) {
                    interfaceC3945ew2 = null;
                }
                rk1 = Boolean.valueOf(interfaceC3945ew2.g(str, bArr));
            } else {
                rk1 = null;
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Boolean bool = (Boolean) (rk1 instanceof RK1 ? null : rk1);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public JSONObject v(EnumC2995b9 enumC2995b9, String str, boolean z, boolean z2) {
        String concat;
        C5166jo2 c5166jo2 = this.a.H1;
        if (c5166jo2 == null) {
            return AbstractC8195vw.s("success", "message", "Abhi session ready nahi hai — ek sec baad try karo.", false);
        }
        if (c5166jo2.f()) {
            return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Ek analysis pehle se chal rahi hai — dobara start nahi ki. ", C2344Wn2.i.o(this.a.getApplicationContext()).h()), false);
        }
        C4796iK1 c4796iK1 = this.a.E1;
        if (c4796iK1 != null && c4796iK1.e()) {
            return AbstractC8195vw.s("success", "message", "Abhi ek research chal rahi hai — pehle wo khatam hone do, phir analysis chalati hoon.", false);
        }
        C6323oR0 c6323oR0 = this.a.M1;
        if (c6323oR0 != null && c6323oR0.j()) {
            return AbstractC8195vw.s("success", "message", "Abhi marketing ka kaam chal raha hai — pehle wo khatam hone do, phir analysis chalati hoon.", false);
        }
        this.a.L1 = z2;
        M92 m92 = MayaForegroundService.p6;
        T5 t5 = new T5(1, 48, V21.a[enumC2995b9.ordinal()] == 1 ? "Analysis: ".concat(AbstractC1564Pa2.p0(40, str)) : enumC2995b9.O, "Market data le rahi hoon…", H30.N);
        m92.getClass();
        m92.j(null, t5);
        if (!c5166jo2.f()) {
            if (c5166jo2.b.l()) {
                c5166jo2.j = KX2.d(c5166jo2.a, null, 0, new C4415go2(enumC2995b9, c5166jo2, str, z, null), 3);
                int ordinal = enumC2995b9.ordinal();
                if (ordinal == 0) {
                    concat = str.concat(" ka analysis shuru kar diya — chart, khabrein, results aur risk sab alag-alag dekh rahi hoon. 2-5 minute lagenge, background me chalega. Tum baat karte raho, done hote hi main khud bata dungi.");
                } else if (ordinal == 1) {
                    concat = "Watchlist scan shuru — poori list ka data le kar batati hoon kis pe nazar rakhni hai. 1-3 minute lagenge, background me.";
                } else {
                    if (ordinal != 2) {
                        throw new RuntimeException();
                    }
                    concat = "Portfolio review shuru — P&L aur kaun kaisa chal raha hai, sab dekh ke batati hoon. 1-3 minute lagenge, background me.";
                }
                return AbstractC8195vw.s("success", "message", concat, true);
            }
            c5166jo2.i.i(Boolean.FALSE, str, "Analysis ke liye sub-agent brain chahiye — Settings → Sub-agents me Gemini/Groq key daal do.");
        }
        m92.i(null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", false);
        jSONObject.put("message", "Analysis shuru nahi ho paayi — sub-agent brain (Gemini key ya custom provider) check karo.");
        return jSONObject;
    }

    public JSONObject w(FI fi, String str, boolean z) {
        DH dh = this.a.I1;
        if (dh == null) {
            JSONObject s = AbstractC8195vw.s("success", "message", "Abhi session ready nahi hai - ek sec baad try karo. Kaam shuru NAHI hua.", false);
            if (!AbstractC2396Xa2.p("error")) {
                s.put("_reason", "error");
            }
            return s;
        }
        if (dh.h()) {
            JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Ek coding kaam pehle se chal raha hai - dobara start nahi kiya. ", C7539tJ.a.i()), false);
            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                s2.put("_reason", "nothing_to_do");
            }
            return s2;
        }
        M92 m92 = MayaForegroundService.p6;
        T5 t5 = new T5(1, 48, "Code: ".concat(AbstractC1564Pa2.p0(48, fi.b)), "Coding shuru...", H30.N);
        m92.getClass();
        m92.j(null, t5);
        synchronized (dh) {
            if (!dh.h()) {
                if (dh.b.l()) {
                    C7539tJ.a.a(fi, null);
                    InterfaceC7329sT interfaceC7329sT = dh.a;
                    String str2 = "code";
                    String s3 = AS2.s("code-" + Long.toString(System.currentTimeMillis(), 36) + "-" + ((int) (Math.random() * 46656)));
                    if (s3 != null) {
                        str2 = s3;
                    }
                    dh.j = KX2.d(interfaceC7329sT, new C4697hw1(str2), 0, new BH(dh, fi, str, z, null), 2);
                    MayaForegroundService mayaForegroundService = this.a;
                    mayaForegroundService.Q4.post(new RunnableC4731i40(11, mayaForegroundService, "Code: ".concat(AbstractC1564Pa2.p0(48, fi.b))));
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("success", true);
                    jSONObject.put("message", "started");
                    return jSONObject;
                }
            }
            JSONObject s4 = AbstractC8195vw.s("success", "message", "Coding shuru nahi ho paayi - sub-agent brain (Gemini key ya custom provider) check karo.", false);
            if (AbstractC2396Xa2.p("error")) {
                return s4;
            }
            s4.put("_reason", "error");
            return s4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object x(String str, CS cs) {
        SW0 sw0;
        int i;
        WW0 ww0;
        C3699dy c3699dy;
        WW0 ww02;
        C3699dy c3699dy2;
        C1134Kx c1134Kx;
        if (cs instanceof SW0) {
            sw0 = (SW0) cs;
            int i2 = sw0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sw0.U = i2 - Integer.MIN_VALUE;
                Object obj = sw0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = sw0.U;
                if (i != 0) {
                    LX2.c(obj);
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    MayaForegroundService mayaForegroundService = this.a;
                    if (!mayaForegroundService.f2()) {
                        return new C7453sy("Camera ki permission band hai, isliye camera NAHI khula. User ko bolo: phone ki Settings > Apps > Maya > Permissions > Camera > Allow, phir dobara bolein.", "needs_permission", false);
                    }
                    C3699dy c3699dy3 = mayaForegroundService.S;
                    if (c3699dy3 != null && c3699dy3.g != null) {
                        sw0.U = 1;
                        obj = MayaForegroundService.z0(mayaForegroundService, str, 0, sw0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        return new C7453sy(!booleanValue ? "Scanner me video recording START 🎥 — REC chal raha hai, tab chhodo tab bhi chalta rahega; 'stop' bologe tab save kar dungi." : "Video start nahi hua 🥺", null, booleanValue);
                    }
                    sw0.Q = this;
                    sw0.R = str;
                    sw0.U = 2;
                    if (mayaForegroundService.R1(sw0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ww0 = this;
                    MayaForegroundService mayaForegroundService2 = ww0.a;
                    c3699dy = mayaForegroundService2.S;
                    if (c3699dy == null) {
                    }
                    sw0.Q = ww0;
                    sw0.R = c3699dy;
                    sw0.U = 3;
                    RV rv = AbstractC7349sY.a;
                    obj = KX2.h(AbstractC5315kP0.a, new C2277Vx(c3699dy, str, null), sw0);
                    if (obj != enumC7579tT) {
                    }
                } else {
                    if (i == 1) {
                        LX2.c(obj);
                        boolean booleanValue2 = ((Boolean) obj).booleanValue();
                        return new C7453sy(!booleanValue2 ? "Scanner me video recording START 🎥 — REC chal raha hai, tab chhodo tab bhi chalta rahega; 'stop' bologe tab save kar dungi." : "Video start nahi hua 🥺", null, booleanValue2);
                    }
                    if (i == 2) {
                        str = (String) sw0.R;
                        ww0 = sw0.Q;
                        LX2.c(obj);
                        MayaForegroundService mayaForegroundService22 = ww0.a;
                        c3699dy = mayaForegroundService22.S;
                        if (c3699dy == null) {
                            c3699dy = new C3699dy(mayaForegroundService22.getApplicationContext());
                            ww0.a.S = c3699dy;
                        }
                        sw0.Q = ww0;
                        sw0.R = c3699dy;
                        sw0.U = 3;
                        RV rv2 = AbstractC7349sY.a;
                        obj = KX2.h(AbstractC5315kP0.a, new C2277Vx(c3699dy, str, null), sw0);
                        if (obj != enumC7579tT) {
                            return enumC7579tT;
                        }
                        ww02 = ww0;
                        c3699dy2 = c3699dy;
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c3699dy2 = (C3699dy) sw0.R;
                        ww02 = sw0.Q;
                        LX2.c(obj);
                    }
                }
                c1134Kx = (C1134Kx) obj;
                if (c1134Kx.a) {
                    InterfaceC1974Sz0 interfaceC1974Sz0 = ww02.a.T;
                    if (interfaceC1974Sz0 != null) {
                        interfaceC1974Sz0.g(null);
                    }
                    MayaForegroundService mayaForegroundService3 = ww02.a;
                    mayaForegroundService3.T = KX2.d(mayaForegroundService3.N, null, 0, new TW0(c3699dy2, mayaForegroundService3, null), 3);
                }
                return new C7453sy(c1134Kx.b, null, c1134Kx.a);
            }
        }
        sw0 = new SW0(this, cs);
        Object obj2 = sw0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = sw0.U;
        if (i != 0) {
        }
        c1134Kx = (C1134Kx) obj2;
        if (c1134Kx.a) {
        }
        return new C7453sy(c1134Kx.b, null, c1134Kx.a);
    }

    public String y(String str, String str2, ArrayList arrayList) {
        C9109za1 c9109za1;
        List list;
        List q0;
        MayaForegroundService mayaForegroundService = this.a;
        synchronized (mayaForegroundService.s1) {
            F82 f82 = mayaForegroundService.B1;
            if (f82 != null && f82.c()) {
                MayaForegroundService.o2("start REFUSED '" + str + "' — a macro replay is running");
                return "Pehle se ek task chal raha hai — pehle wo khatam hone do.";
            }
            S5 s5 = mayaForegroundService.C1;
            if ((s5 == null || !s5.m()) && ((c9109za1 = mayaForegroundService.D1) == null || !c9109za1.k())) {
                int i = 0;
                if (!mayaForegroundService.t1) {
                    RO0 ro0 = mayaForegroundService.A1;
                    if (ro0 == null || !AbstractC2396Xa2.o(ro0.a, AbstractC1564Pa2.s0(str).toString()) || System.currentTimeMillis() - ro0.e >= 300000) {
                        ro0 = null;
                    }
                    mayaForegroundService.u1 = str;
                    mayaForegroundService.v1 = str2;
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String obj = AbstractC1564Pa2.s0((String) it.next()).toString();
                        if (obj.length() == 0) {
                            obj = null;
                        }
                        if (obj != null) {
                            arrayList2.add(obj);
                        }
                    }
                    mayaForegroundService.w1 = arrayList2;
                    synchronized (mayaForegroundService.x1) {
                        mayaForegroundService.x1.clear();
                        if (ro0 != null) {
                            mayaForegroundService.x1.addAll(ro0.d);
                        }
                    }
                    mayaForegroundService.A1 = null;
                    mayaForegroundService.z1 = 0L;
                    mayaForegroundService.t1 = true;
                    MayaForegroundService.k0(mayaForegroundService);
                    mayaForegroundService.G2();
                    if (ro0 != null && (list = ro0.d) != null) {
                        i = list.size();
                    }
                    MayaForegroundService.o2("start '" + str + "' (restored=" + i + ")");
                    return null;
                }
                synchronized (mayaForegroundService.x1) {
                    q0 = SK.q0(mayaForegroundService.x1);
                }
                mayaForegroundService.G2();
                MayaForegroundService.o2("start ignored (already recording '" + mayaForegroundService.u1 + "', " + q0.size() + " steps)");
                String str3 = mayaForegroundService.u1;
                int size = q0.size();
                ArrayList arrayList3 = new ArrayList(UK.t(q0, 10));
                for (Object obj2 : q0) {
                    int i2 = i + 1;
                    if (i < 0) {
                        TK.s();
                        throw null;
                    }
                    arrayList3.add(i2 + ") " + MayaForegroundService.M1((UO0) obj2));
                    i = i2;
                }
                return "Pehle se '" + str3 + "' record kar rahi hoon — " + size + " step ho chuke: " + SK.R(arrayList3, "; ", null, null, null, 62) + ". Dobara shuru NAHI kiya, wahin se continue kar rahi hoon.";
            }
            S5 s52 = mayaForegroundService.C1;
            Boolean valueOf = s52 != null ? Boolean.valueOf(s52.m()) : null;
            C9109za1 c9109za12 = mayaForegroundService.D1;
            MayaForegroundService.o2("start REFUSED '" + str + "' — agent=" + valueOf + " mission=" + (c9109za12 != null ? Boolean.valueOf(c9109za12.k()) : null));
            return "Abhi ek agent/mission task chal raha hai — pehle usse khatam hone do.";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object z(CS cs) {
        UW0 uw0;
        int i;
        if (cs instanceof UW0) {
            uw0 = (UW0) cs;
            int i2 = uw0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uw0.S = i2 - Integer.MIN_VALUE;
                Object obj = uw0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = uw0.S;
                if (i == 0) {
                    if (i == 1) {
                        LX2.c(obj);
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        return new C7453sy(!booleanValue ? "Recording STOP karke Movies/Maya me save kar di 🎥 done!" : "Video save fail 🥺", null, booleanValue);
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    C1134Kx c1134Kx = (C1134Kx) obj;
                    return new C7453sy(c1134Kx.b, null, c1134Kx.a);
                }
                LX2.c(obj);
                MayaForegroundService mayaForegroundService = this.a;
                InterfaceC1974Sz0 interfaceC1974Sz0 = mayaForegroundService.T;
                if (interfaceC1974Sz0 != null) {
                    interfaceC1974Sz0.g(null);
                }
                mayaForegroundService.T = null;
                C3699dy c3699dy = mayaForegroundService.S;
                if (c3699dy != null && c3699dy.l != null) {
                    uw0.S = 1;
                    obj = MayaForegroundService.A0(mayaForegroundService, uw0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    boolean booleanValue2 = ((Boolean) obj).booleanValue();
                    return new C7453sy(!booleanValue2 ? "Recording STOP karke Movies/Maya me save kar di 🎥 done!" : "Video save fail 🥺", null, booleanValue2);
                }
                if (c3699dy == null) {
                    c3699dy = new C3699dy(mayaForegroundService.getApplicationContext());
                    mayaForegroundService.S = c3699dy;
                }
                uw0.S = 2;
                RV rv = AbstractC7349sY.a;
                obj = KX2.h(AbstractC5315kP0.a, new C2589Yx(c3699dy, null), uw0);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                C1134Kx c1134Kx2 = (C1134Kx) obj;
                return new C7453sy(c1134Kx2.b, null, c1134Kx2.a);
            }
        }
        uw0 = new UW0(this, cs);
        Object obj2 = uw0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = uw0.S;
        if (i == 0) {
        }
    }
}
