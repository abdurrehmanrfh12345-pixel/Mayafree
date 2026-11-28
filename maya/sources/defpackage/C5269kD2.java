package defpackage;

import android.content.Context;
import android.net.Uri;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.automation.MayaNotificationListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: kD2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5269kD2 implements InterfaceC6659pm2 {
    public static final C3208c00 n = new C3208c00();
    public static final AS o = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public final Context a;
    public final C9014zC2 b;
    public final C9014zC2 c;
    public final LC2 d;
    public final LC2 e;
    public final C4493h71 f;
    public final CP g;
    public final CJ1 h;
    public final C4039fJ1 i;
    public final C5534lH1 j;
    public final HashMap k;
    public final List l;
    public final C4039fJ1 m;

    public C5269kD2(Context context, C9114zb2 c9114zb2) {
        this.a = context;
        C9014zC2 c9014zC2 = new C9014zC2(context);
        this.b = c9014zC2;
        C9014zC2 c9014zC22 = new C9014zC2(context);
        c9014zC22.b = true;
        this.c = c9014zC22;
        this.d = new LC2(context, c9014zC2);
        this.e = new LC2(context, c9014zC22);
        this.f = new C4493h71(context);
        this.g = new CP(c9114zb2, 24);
        this.h = CJ1.f.p(context);
        this.i = new C4039fJ1(0);
        this.j = new C5534lH1(2);
        this.k = new HashMap();
        this.l = TK.m("whatsapp_send_message", "whatsapp_write_message", "whatsapp_read_messages", "whatsapp_call", "whatsapp_send_file", "send_screenshot", "whatsapp_delete_message");
        this.m = new C4039fJ1(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(C5269kD2 c5269kD2, String str, String str2, String str3, boolean z, boolean z2, boolean z3, CS cs) {
        PC2 pc2;
        int i;
        String str4;
        C5269kD2 c5269kD22;
        boolean z4;
        String str5;
        String str6;
        boolean z5;
        Uri b;
        boolean z6;
        Uri uri;
        boolean z7;
        boolean z8;
        String str7;
        String str8;
        String str9;
        boolean z9;
        boolean z10;
        String str10;
        CharSequence charSequence;
        Object h;
        String str11;
        String str12;
        C5269kD2 c5269kD23;
        AP1 ap1;
        C4242g71 c4242g71;
        String str13;
        C5269kD2 c5269kD24;
        C5269kD2 c5269kD25;
        String str14;
        JSONObject m;
        boolean z11 = z;
        c5269kD2.getClass();
        if (cs instanceof PC2) {
            pc2 = (PC2) cs;
            int i2 = pc2.a0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pc2.a0 = i2 - Integer.MIN_VALUE;
                Object obj = pc2.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = pc2.a0;
                String str15 = "needs_permission";
                if (i != 0) {
                    LX2.c(obj);
                    pc2.Q = c5269kD2;
                    pc2.R = str;
                    pc2.S = str2;
                    str4 = str3;
                    pc2.T = str4;
                    pc2.U = z11;
                    pc2.V = z2;
                    pc2.W = z3;
                    pc2.a0 = 1;
                    Object o2 = c5269kD2.o(pc2, str2, z11);
                    if (o2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5269kD22 = c5269kD2;
                    z4 = z3;
                    str5 = str;
                    obj = o2;
                    str6 = str2;
                    z5 = z2;
                } else if (i == 1) {
                    z4 = pc2.W;
                    z5 = pc2.V;
                    z11 = pc2.U;
                    str4 = (String) pc2.T;
                    str6 = pc2.S;
                    str5 = pc2.R;
                    c5269kD22 = (C5269kD2) pc2.Q;
                    LX2.c(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                m = (JSONObject) pc2.Q;
                                LX2.c(obj);
                                return m;
                            }
                            c5269kD24 = (C5269kD2) pc2.T;
                            str13 = pc2.S;
                            str14 = pc2.R;
                            c5269kD25 = (C5269kD2) pc2.Q;
                            LX2.c(obj);
                            c5269kD24.getClass();
                            m = p((PB2) obj);
                            if (m.optBoolean("success")) {
                                c5269kD25.i.b(str14);
                            } else {
                                pc2.Q = m;
                                pc2.R = null;
                                pc2.S = null;
                                pc2.T = null;
                                pc2.a0 = 5;
                                if (c5269kD25.n(str13, pc2) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                            }
                            return m;
                        }
                        z6 = pc2.X;
                        z8 = pc2.W;
                        boolean z12 = pc2.V;
                        boolean z13 = pc2.U;
                        str11 = (String) pc2.T;
                        String str16 = pc2.S;
                        str12 = pc2.R;
                        c5269kD23 = (C5269kD2) pc2.Q;
                        LX2.c(obj);
                        str10 = "_reason";
                        charSequence = "needs_permission";
                        str6 = str16;
                        h = obj;
                        z7 = z12;
                        z11 = z13;
                        c4242g71 = (C4242g71) h;
                        if (c4242g71 != null) {
                            c5269kD23.i.b(str12);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("success", false);
                            jSONObject.put("message", "Screenshot le liya par usko bhejne ke liye access nahi mila.");
                            if (AbstractC2396Xa2.p(charSequence)) {
                                return jSONObject;
                            }
                            jSONObject.put(str10, charSequence);
                            return jSONObject;
                        }
                        if (z6) {
                            Uri uri2 = c4242g71.b;
                            String lastPathSegment = uri2.getLastPathSegment();
                            if (lastPathSegment != null) {
                                uri2 = lastPathSegment;
                            }
                            m = c5269kD23.m(str6, "screenshot: " + uri2 + (AbstractC2396Xa2.p(str11) ? "" : "\ncaption: ".concat(str11)), "Ye screenshot jayega", z7);
                            if (m != null) {
                                c5269kD23.i.b(str12);
                                return m;
                            }
                        }
                        c5269kD23.getClass();
                        String l = l();
                        C9014zC2 f = c5269kD23.f(z8);
                        pc2.Q = c5269kD23;
                        pc2.R = str12;
                        pc2.S = l;
                        pc2.T = c5269kD23;
                        pc2.a0 = 4;
                        obj = f.O(str6, c4242g71.b, c4242g71.d, str11, z11, pc2);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str13 = l;
                        c5269kD24 = c5269kD23;
                        c5269kD25 = c5269kD24;
                        str14 = str12;
                        c5269kD24.getClass();
                        m = p((PB2) obj);
                        if (m.optBoolean("success")) {
                        }
                        return m;
                    }
                    z6 = pc2.X;
                    z8 = pc2.W;
                    z10 = pc2.V;
                    z9 = pc2.U;
                    str9 = (String) pc2.T;
                    str7 = pc2.S;
                    str8 = pc2.R;
                    c5269kD22 = (C5269kD2) pc2.Q;
                    LX2.c(obj);
                    ap1 = (AP1) obj;
                    if (ap1 instanceof C9065zP1) {
                        if (!(ap1 instanceof C8815yP1)) {
                            throw new RuntimeException();
                        }
                        c5269kD22.i.b(str8);
                        C8815yP1 c8815yP1 = (C8815yP1) ap1;
                        int C = AbstractC8195vw.C(c8815yP1.a);
                        String f2 = C != 0 ? C != 1 ? C != 3 ? "Screenshot le nahi paayi — dobara try karo." : "Gallery/photos permission OFF hai — allow kar do phir bhej dungi." : "Is phone pe screenshot support nahi (Android version purana hai)." : C3707e.f();
                        int C2 = AbstractC8195vw.C(c8815yP1.a);
                        if (C2 != 0) {
                            if (C2 == 1) {
                                str15 = "blocked_by_os";
                            } else if (C2 != 3) {
                                str15 = "error";
                            }
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", f2, false);
                        if (AbstractC2396Xa2.p(str15)) {
                            return s;
                        }
                        s.put("_reason", str15);
                        return s;
                    }
                    uri = ((C9065zP1) ap1).a;
                    z7 = z10;
                    z11 = z9;
                    str4 = str9;
                    str5 = str8;
                    str6 = str7;
                    LV lv = AbstractC7349sY.b;
                    str10 = "_reason";
                    charSequence = "needs_permission";
                    QC2 qc2 = new QC2(c5269kD22, uri, null);
                    pc2.Q = c5269kD22;
                    pc2.R = str5;
                    pc2.S = str6;
                    pc2.T = str4;
                    pc2.U = z11;
                    pc2.V = z7;
                    pc2.W = z8;
                    pc2.X = z6;
                    pc2.a0 = 3;
                    h = KX2.h(lv, qc2, pc2);
                    if (h != enumC7579tT) {
                        return enumC7579tT;
                    }
                    str11 = str4;
                    C5269kD2 c5269kD26 = c5269kD22;
                    str12 = str5;
                    c5269kD23 = c5269kD26;
                    c4242g71 = (C4242g71) h;
                    if (c4242g71 != null) {
                    }
                }
                boolean booleanValue = ((Boolean) obj).booleanValue();
                CP1 cp1 = CP1.a;
                b = (booleanValue || !z5) ? null : CP1.b();
                if (b != null) {
                    Context context = c5269kD22.a;
                    pc2.Q = c5269kD22;
                    pc2.R = str5;
                    pc2.S = str6;
                    pc2.T = str4;
                    pc2.U = z11;
                    pc2.V = z5;
                    pc2.W = z4;
                    pc2.X = booleanValue;
                    boolean z14 = z4;
                    pc2.a0 = 2;
                    Object a = cp1.a(context, pc2);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str7 = str6;
                    str8 = str5;
                    str9 = str4;
                    z9 = z11;
                    z10 = z5;
                    z8 = z14;
                    obj = a;
                    z6 = booleanValue;
                    ap1 = (AP1) obj;
                    if (ap1 instanceof C9065zP1) {
                    }
                } else {
                    boolean z15 = z4;
                    z6 = booleanValue;
                    uri = b;
                    z7 = z5;
                    z8 = z15;
                    LV lv2 = AbstractC7349sY.b;
                    str10 = "_reason";
                    charSequence = "needs_permission";
                    QC2 qc22 = new QC2(c5269kD22, uri, null);
                    pc2.Q = c5269kD22;
                    pc2.R = str5;
                    pc2.S = str6;
                    pc2.T = str4;
                    pc2.U = z11;
                    pc2.V = z7;
                    pc2.W = z8;
                    pc2.X = z6;
                    pc2.a0 = 3;
                    h = KX2.h(lv2, qc22, pc2);
                    if (h != enumC7579tT) {
                    }
                }
            }
        }
        pc2 = new PC2(c5269kD2, cs);
        Object obj2 = pc2.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = pc2.a0;
        String str152 = "needs_permission";
        if (i != 0) {
        }
        boolean booleanValue2 = ((Boolean) obj2).booleanValue();
        CP1 cp12 = CP1.a;
        if (booleanValue2) {
        }
        if (b != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(C5269kD2 c5269kD2, String str, String str2, boolean z, C7041rJ1 c7041rJ1, boolean z2, boolean z3, CS cs) {
        C3264cD2 c3264cD2;
        int i;
        boolean z4;
        boolean z5;
        String str3;
        String str4;
        boolean z6;
        C5269kD2 c5269kD22;
        boolean z7;
        C5269kD2 c5269kD23;
        boolean z8;
        String str5;
        Object obj;
        String str6;
        boolean z9;
        String l;
        C5269kD2 c5269kD24;
        C5269kD2 c5269kD25;
        JSONObject p;
        C7041rJ1 c7041rJ12 = c7041rJ1;
        if (cs instanceof C3264cD2) {
            c3264cD2 = (C3264cD2) cs;
            int i2 = c3264cD2.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3264cD2.Z = i2 - Integer.MIN_VALUE;
                Object obj2 = c3264cD2.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3264cD2.Z;
                if (i != 0) {
                    LX2.c(obj2);
                    if (c7041rJ12 != null) {
                        ConcurrentHashMap concurrentHashMap = NT1.a;
                        c3264cD2.Q = c5269kD2;
                        c3264cD2.R = str;
                        c3264cD2.S = str2;
                        c3264cD2.T = c7041rJ12;
                        z7 = z;
                        c3264cD2.U = z7;
                        c3264cD2.V = z2;
                        c3264cD2.W = z3;
                        c3264cD2.Z = 1;
                        Boolean e = NT1.e(c3264cD2);
                        if (e == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5269kD23 = c5269kD2;
                        z8 = z2;
                        str5 = str2;
                        obj = e;
                        str6 = str;
                        z9 = z3;
                    } else {
                        z4 = z2;
                        z5 = z3;
                        str3 = str;
                        str4 = str2;
                        z6 = z;
                        c5269kD22 = c5269kD2;
                        if (!WZ2.a(c5269kD22.a)) {
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                p = (JSONObject) c3264cD2.Q;
                                LX2.c(obj2);
                                return p;
                            }
                            c5269kD24 = (C5269kD2) c3264cD2.S;
                            l = c3264cD2.R;
                            c5269kD25 = (C5269kD2) c3264cD2.Q;
                            LX2.c(obj2);
                            c5269kD24.getClass();
                            p = p((PB2) obj2);
                            if (p.optBoolean("success")) {
                                c3264cD2.Q = p;
                                c3264cD2.R = null;
                                c3264cD2.S = null;
                                c3264cD2.Z = 4;
                                if (c5269kD25.n(l, c3264cD2) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                            }
                            return p;
                        }
                        boolean z10 = c3264cD2.W;
                        boolean z11 = c3264cD2.V;
                        z6 = c3264cD2.U;
                        str4 = (String) c3264cD2.S;
                        str3 = c3264cD2.R;
                        c5269kD22 = (C5269kD2) c3264cD2.Q;
                        LX2.c(obj2);
                        z9 = z10;
                        z8 = z11;
                        z4 = z8;
                        z5 = z9;
                        if (!WZ2.a(c5269kD22.a)) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Phone lock hai aur is chat ka koi notification bhi nahi mila, isliye message nahi bhej payi — bheja NAHI hai. Phone unlock karke bolo, ya us chat ka message aane do to main seedhe notification se reply kar dungi.", false);
                            if (AbstractC2396Xa2.p("needs_input")) {
                                return s;
                            }
                            s.put("_reason", "needs_input");
                            return s;
                        }
                        l = l();
                        C9014zC2 f = c5269kD22.f(z4);
                        c3264cD2.Q = c5269kD22;
                        c3264cD2.R = l;
                        c3264cD2.S = c5269kD22;
                        c3264cD2.Z = 3;
                        obj2 = f.Q(str3, str4, z6, z5, c3264cD2);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5269kD24 = c5269kD22;
                        c5269kD25 = c5269kD24;
                        c5269kD24.getClass();
                        p = p((PB2) obj2);
                        if (p.optBoolean("success")) {
                        }
                        return p;
                    }
                    boolean z12 = c3264cD2.W;
                    boolean z13 = c3264cD2.V;
                    boolean z14 = c3264cD2.U;
                    C7041rJ1 c7041rJ13 = c3264cD2.T;
                    str5 = (String) c3264cD2.S;
                    str6 = c3264cD2.R;
                    c5269kD23 = (C5269kD2) c3264cD2.Q;
                    LX2.c(obj2);
                    z9 = z12;
                    z8 = z13;
                    c7041rJ12 = c7041rJ13;
                    z7 = z14;
                    obj = obj2;
                }
                if (((Boolean) obj).booleanValue()) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "User ke kehne pe rok diya — reply bheja NAHI gaya.", false);
                    if (AbstractC2396Xa2.p("nothing_to_do")) {
                        return s2;
                    }
                    s2.put("_reason", "nothing_to_do");
                    return s2;
                }
                InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
                if (C1310Mp0.J(c5269kD23.a, c7041rJ12.a, str5) != null) {
                    return AbstractC8195vw.s("success", "message", AT0.i("'", c7041rJ12.b, "' ", c7041rJ12.c ? "GROUP" : "ki chat", " me bhej diya — notification reply se, WhatsApp khola nahi. User ko yahi naam batao."), true);
                }
                ConcurrentHashMap concurrentHashMap2 = NT1.a;
                c3264cD2.Q = c5269kD23;
                c3264cD2.R = str6;
                c3264cD2.S = str5;
                c3264cD2.T = null;
                c3264cD2.U = z7;
                c3264cD2.V = z8;
                c3264cD2.W = z9;
                c3264cD2.Z = 2;
                MT1 mt1 = (MT1) c3264cD2.O.P(MT1.X);
                if (mt1 != null) {
                    synchronized (mt1) {
                        if (!mt1.T) {
                            mt1.R = 0L;
                        }
                    }
                }
                if (C0589Fq2.a == enumC7579tT) {
                    return enumC7579tT;
                }
                z6 = z7;
                str4 = str5;
                str3 = str6;
                c5269kD22 = c5269kD23;
                z4 = z8;
                z5 = z9;
                if (!WZ2.a(c5269kD22.a)) {
                }
            }
        }
        c3264cD2 = new C3264cD2(c5269kD2, cs);
        Object obj22 = c3264cD2.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3264cD2.Z;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    public static JSONObject i(String str, TZ tz, boolean z, Boolean bool) {
        String i;
        if (tz instanceof RZ) {
            ((RZ) tz).getClass();
            return j(str, false, false);
        }
        if (!(tz instanceof SZ)) {
            throw new RuntimeException();
        }
        if (bool == null) {
            i = AbstractC1815Rl1.g("DRAFT_READY (bheja NAHI hai) — '", str, "' ke liye ye message likha hai:");
        } else {
            i = AT0.i("DRAFT_READY (bheja NAHI hai) — ye wahi ek draft hai jo '", str, "' ke liye isi request ki pehli call ne likha; dobara NAHI likha gaya", bool.booleanValue() ? "" : " (is call ke naye shabdon se bhi nahi)", ". Ise ek hi baar sunao:");
        }
        StringBuilder h = AbstractC8232w42.h(i, "\n\n", ((SZ) tz).a, "\n\nYe user ko sunao aur unke jawab ka intezaar karo. ", "'haan/bhej do' ke baad `whatsapp_send_message` call karo isi text ke saath".concat(z ? " (group hai — is_group=true aur confirmed=true)." : "."));
        h.append(" Ye tool dobara sirf tab chalao jab user khud message me badlav maange.");
        return AbstractC8195vw.s("success", "message", h.toString(), true);
    }

    public static JSONObject j(String str, boolean z, boolean z2) {
        JSONObject s = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(z2 ? AbstractC1815Rl1.g("Helper model abhi-abhi '", str, "' ka draft nahi likh paaya tha, isliye dobara try NAHI kiya. ") : z ? "Helper model 30 second me draft nahi de paaya. " : "Helper model se draft nahi aaya (rate-limit ya key nahi hai). ", "Ye tool dobara mat chalao. Tum khud 2-4 line ka saaf, professional message likho, user ko sunao, aur unki 'haan' ke baad `whatsapp_send_message` me wahi text bhejo."), false);
        if (!AbstractC2396Xa2.p("unreachable")) {
            s.put("_reason", "unreachable");
        }
        return s;
    }

    public static JSONObject k(int i) {
        String str;
        String str2;
        String str3;
        File file = W5.a;
        if (i == 1) {
            str = "ACCESS_OFF";
        } else if (i == 2) {
            str = "NOT_CONNECTED";
        } else {
            if (i != 3) {
                throw null;
            }
            str = "PREVIEW_HIDDEN";
        }
        W5.c("WA read empty why=".concat(str.toLowerCase(Locale.ROOT)));
        int C = AbstractC8195vw.C(i);
        if (C == 0) {
            str2 = "Notification access OFF hai, isliye WhatsApp ke naye message padh nahi sakti — kuch padha NAHI. User se kaho app ki Permissions screen se Notification access ON kar dein.";
        } else if (C == 1) {
            str2 = "Notification access ON hai par Android ne Maya ka listener joda nahi (Xiaomi/Oppo/Vivo/Realme ke battery saver me aksar) — naye message padh NAHI paayi. User se kaho Permissions > Notification access > Repair karein, Maya ko battery optimisation se bahar rakhein, autostart allow karein, phir phone ek baar restart karein.";
        } else {
            if (C != 2) {
                throw new RuntimeException();
            }
            str2 = "WhatsApp ke notification bina text ke aa rahe hain (message preview chhupa hai) — message padh NAHI paayi. User se kaho WhatsApp > Settings > Notifications me 'Show preview' ON karein (aur Android me 'Show sensitive content').";
        }
        JSONObject s = AbstractC8195vw.s("success", "message", str2, false);
        if (i == 1) {
            str3 = "needs_permission";
        } else if (i == 2) {
            str3 = "blocked_by_os";
        } else {
            if (i != 3) {
                throw null;
            }
            str3 = "blocked_by_policy";
        }
        if (!AbstractC2396Xa2.p(str3)) {
            s.put("_reason", str3);
        }
        return s;
    }

    public static String l() {
        Object rk1;
        try {
            C3707e c3707e = C3707e.a;
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
            MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
            rk1 = mayaAccessibilityService2 != null ? mayaAccessibilityService2.k() : null;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (String) (rk1 instanceof RK1 ? null : rk1);
    }

    public static JSONObject p(PB2 pb2) {
        String str;
        if (pb2 instanceof OB2) {
            return AbstractC8195vw.s("success", "message", ((OB2) pb2).a, true);
        }
        if (!(pb2 instanceof NB2)) {
            throw new RuntimeException();
        }
        NB2 nb2 = (NB2) pb2;
        String str2 = nb2.a;
        if (nb2.d) {
            str = "ambiguous";
        } else if (nb2.b) {
            str = "needs_input";
        } else {
            String str3 = nb2.e;
            str = (str3 == null || AbstractC2396Xa2.p(str3)) ? nb2.c ? "not_found" : "error" : str3;
        }
        JSONObject s = AbstractC8195vw.s("success", "message", str2, false);
        if (!AbstractC2396Xa2.p(str)) {
            s.put("_reason", str);
        }
        return s;
    }

    public static String r(FC2 fc2, String str) {
        int C = AbstractC8195vw.C(fc2.a);
        String str2 = fc2.b;
        switch (C) {
            case 0:
                return str2;
            case 1:
                return "WhatsApp install nahi hai.";
            case 2:
                return "Phone lock hai — message delete karne ke liye screen chhoona padta hai. Phone unlock kar do, phir bolo.";
            case 3:
                return AbstractC3830eU.k("'", str, "' ki chat khul nahi payi: ", str2);
            case 4:
                return "Chat to khul gayi par koi message padh nahi payi — screen pe shayad kuch aur aa gaya. Ek baar dobara bolo.";
            case 5:
                return "Aisa koi message nahi mila — thoda upar tak dekh liya. Message ke exact shabd batao, ya bolo \"last message delete karo\".";
            case 6:
                return "Wo message tumne nahi, saamne wale ne bheja tha — use sabke liye delete karne ki ijazat WhatsApp deta hi nahi. Sirf tumhare phone se hata sakti hoon, bolo to kar dun?";
            case 7:
                return "Pakka nahi kar payi ki wo message tumne bheja tha ya unhone — aur pakka kiye bina main delete nahi karti. Message ke shabd batao, ya khud us message pe der tak daba ke dekh lo.";
            case 8:
                return "Itne saare ek saath nahi — 20 tak hi.";
            case 9:
                return AbstractC1815Rl1.g("Message select nahi ho paya (", str2, ") — kuch delete nahi hua, chat waisi hi hai. Dobara try karun?");
            case 10:
                return "WhatsApp ka delete wala box nahi aaya — kuch delete nahi hua. Dobara try karun?";
            case 11:
                return "Ab WhatsApp 'delete for everyone' de hi nahi raha — wo message purana ho gaya, us ka time nikal gaya. Isliye maine kuch nahi kiya: sirf tumhare phone se hataane ka matlab hai unke phone pe wo abhi bhi padha ja sakta hai. Bolo to sirf tumhare phone se hata dun (scope='me')?";
            case 12:
                return "Delete pe tap to kiya par confirm nahi kar payi ki message sach me gaya — WhatsApp khol ke ek baar dekh lo. Jhooth nahi bolungi ki ho gaya.";
            default:
                throw new RuntimeException();
        }
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.l;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("whatsapp_send_message"), C0573Fm2.a("whatsapp_write_message"), C0573Fm2.a("whatsapp_read_messages"), C0573Fm2.a("whatsapp_call"), C0573Fm2.a("whatsapp_send_file"), C0573Fm2.a("send_screenshot"), C0573Fm2.a("whatsapp_delete_message"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0036. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:92:0x0083. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0239 A[PHI: r2
      0x0239: PHI (r2v32 java.lang.Object) = (r2v31 java.lang.Object), (r2v1 java.lang.Object) binds: [B:87:0x0236, B:24:0x0060] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0238 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0072  */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20, types: [org.json.JSONObject, kD2] */
    /* JADX WARN: Type inference failed for: r4v28 */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        TC2 tc2;
        int i;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        C5269kD2 c5269kD2;
        String i2;
        String str2;
        Object obj;
        C5269kD2 c5269kD22;
        boolean z;
        JSONObject jSONObject4;
        C5269kD2 c5269kD23;
        String str3;
        ?? r4;
        boolean z2;
        if (cs instanceof TC2) {
            tc2 = (TC2) cs;
            int i3 = tc2.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tc2.W = i3 - Integer.MIN_VALUE;
                Object obj2 = tc2.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (tc2.W) {
                    case 0:
                        LX2.c(obj2);
                        boolean optBoolean = jSONObject.optBoolean("business", false);
                        switch (str.hashCode()) {
                            case -1637235782:
                                if (str.equals("whatsapp_write_message")) {
                                    tc2.W = 3;
                                    Object w = w(jSONObject, tc2);
                                    return w == enumC7579tT ? enumC7579tT : w;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -78383893:
                                if (str.equals("whatsapp_call")) {
                                    String string = jSONObject.getString("name");
                                    String c = C8266wD0.c(3, 0L);
                                    Map map = AbstractC5749m82.a;
                                    String obj3 = c != null ? AbstractC1564Pa2.s0(c).toString() : null;
                                    if (obj3 == null) {
                                        obj3 = "";
                                    }
                                    if (obj3.length() == 0) {
                                        i = 5;
                                    } else {
                                        String h = AbstractC5749m82.h(AbstractC5749m82.e(obj3));
                                        List d0 = AbstractC1564Pa2.d0(h, new char[]{' '}, 0, 6);
                                        ArrayList arrayList = new ArrayList();
                                        for (Object obj4 : d0) {
                                            if (((String) obj4).length() > 0) {
                                                arrayList.add(obj4);
                                            }
                                        }
                                        if (AbstractC5749m82.d(string, arrayList)) {
                                            i = 1;
                                        } else {
                                            String g = AbstractC1815Rl1.g(" ", h, " ");
                                            if (!arrayList.isEmpty()) {
                                                Iterator it = arrayList.iterator();
                                                while (it.hasNext()) {
                                                    String str4 = (String) it.next();
                                                    List list = AbstractC5749m82.y;
                                                    Iterator it2 = it;
                                                    if (!(list instanceof Collection) || !list.isEmpty()) {
                                                        Iterator it3 = list.iterator();
                                                        while (it3.hasNext()) {
                                                            Iterator it4 = it3;
                                                            if (AbstractC2396Xa2.u(str4, (String) it3.next(), false)) {
                                                                i = 2;
                                                            } else {
                                                                it3 = it4;
                                                            }
                                                        }
                                                    }
                                                    it = it2;
                                                }
                                            }
                                            if (!arrayList.isEmpty()) {
                                                Iterator it5 = arrayList.iterator();
                                                while (it5.hasNext()) {
                                                    if (AbstractC5749m82.z.contains((String) it5.next())) {
                                                        i = 3;
                                                    }
                                                }
                                            }
                                            List list2 = AbstractC5749m82.A;
                                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                                Iterator it6 = list2.iterator();
                                                while (it6.hasNext()) {
                                                    if (AbstractC1564Pa2.x(g, (String) it6.next(), false)) {
                                                        i = 3;
                                                    }
                                                }
                                            }
                                            if (!arrayList.isEmpty()) {
                                                Iterator it7 = arrayList.iterator();
                                                while (it7.hasNext()) {
                                                    String str5 = (String) it7.next();
                                                    if (!AbstractC5749m82.B.contains(str5)) {
                                                        List list3 = AbstractC5749m82.C;
                                                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                                            Iterator it8 = list3.iterator();
                                                            while (it8.hasNext()) {
                                                                Iterator it9 = it7;
                                                                if (!AbstractC2396Xa2.u(str5, (String) it8.next(), false)) {
                                                                    it7 = it9;
                                                                }
                                                            }
                                                        }
                                                        it7 = it7;
                                                    }
                                                    i = 2;
                                                }
                                            }
                                            List list4 = AbstractC5749m82.D;
                                            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                                Iterator it10 = list4.iterator();
                                                while (it10.hasNext()) {
                                                    if (AbstractC1564Pa2.x(g, (String) it10.next(), false)) {
                                                        i = 2;
                                                    }
                                                }
                                            }
                                            i = 4;
                                        }
                                    }
                                    if (c == null) {
                                        c = "";
                                    }
                                    String p0 = AbstractC1564Pa2.p0(60, c);
                                    int C = AbstractC8195vw.C(i);
                                    if (C != 0 && C != 1) {
                                        if (C == 2) {
                                            i2 = AT0.i("Call NAHI kiya — Boss ne '", string, "' ka naam nahi liya, wo PC / dusri Maya ki baat kar rahe hain (suna: \"", p0, "\"). PC wali Maya se Boss ki baat = call_my_pc; dono Maya aapas me baat karein (duet) = duet_call_pc. Pakka na ho to Boss se poochho kya karna hai.");
                                        } else if (C == 3) {
                                            i2 = AT0.i("Call NAHI kiya — Boss ne '", string, "' ka naam nahi liya, na call ki koi baat ki (suna: \"", p0, "\"). Pehle unse poochho kisko call karna hai.");
                                        } else if (C != 4) {
                                            throw new RuntimeException();
                                        }
                                        File file = W5.a;
                                        if (i == 1) {
                                            str2 = "NAMED";
                                        } else if (i == 2) {
                                            str2 = "CALL_WORDS";
                                        } else if (i == 3) {
                                            str2 = "OTHER_DEVICE";
                                        } else if (i == 4) {
                                            str2 = "NOT_ASKED";
                                        } else {
                                            if (i != 5) {
                                                throw null;
                                            }
                                            str2 = "UNKNOWN";
                                        }
                                        W5.c("WHATSAPP call refused why=".concat(str2.toLowerCase(Locale.ROOT)));
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("success", false);
                                        jSONObject2.put("message", i2);
                                        if (!AbstractC2396Xa2.p("needs_input")) {
                                            jSONObject2.put("_reason", "needs_input");
                                        }
                                        jSONObject3 = jSONObject2;
                                        if (jSONObject3 == null) {
                                            return jSONObject3;
                                        }
                                        C9014zC2 f = f(optBoolean);
                                        boolean optBoolean2 = jSONObject.optBoolean("video", false);
                                        tc2.Q = this;
                                        tc2.W = 5;
                                        Object e = f.e(tc2, string, optBoolean2);
                                        if (e == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        obj2 = e;
                                        c5269kD2 = this;
                                        c5269kD2.getClass();
                                        return p((PB2) obj2);
                                    }
                                    jSONObject2 = null;
                                    jSONObject3 = jSONObject2;
                                    if (jSONObject3 == null) {
                                    }
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 533628541:
                                if (str.equals("send_screenshot")) {
                                    String string2 = jSONObject.getString("name");
                                    String optString = jSONObject.optString("caption");
                                    boolean optBoolean3 = jSONObject.optBoolean("is_group", false);
                                    boolean optBoolean4 = jSONObject.optBoolean("confirmed", false);
                                    tc2.W = 8;
                                    if (this.f.d()) {
                                        String k = AbstractC3830eU.k("shot\u0001", AbstractC1564Pa2.s0(string2).toString().toLowerCase(Locale.ROOT), "\u0001", AbstractC1564Pa2.s0(optString).toString());
                                        obj = u(this.j, k + "\u0001confirmed=" + optBoolean4, "screenshot", new C3765eD2(this, k, string2, optString, optBoolean3, optBoolean4, optBoolean, null), tc2);
                                    } else {
                                        JSONObject s = AbstractC8195vw.s("success", "message", "Gallery/files ki permission OFF hai — Settings > Permissions me 'Gallery & files' allow kar do, phir screenshot bhej dungi 🥺.", false);
                                        obj = s;
                                        if (!AbstractC2396Xa2.p("needs_permission")) {
                                            s.put("_reason", "needs_permission");
                                            obj = s;
                                        }
                                    }
                                    obj2 = obj;
                                    return obj2 == enumC7579tT ? enumC7579tT : obj2;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 663292893:
                                if (str.equals("whatsapp_send_message")) {
                                    tc2.Q = this;
                                    tc2.R = jSONObject;
                                    tc2.S = this;
                                    tc2.T = optBoolean;
                                    tc2.W = 1;
                                    obj2 = g(jSONObject, optBoolean, tc2);
                                    if (obj2 == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c5269kD22 = this;
                                    z = optBoolean;
                                    jSONObject4 = jSONObject;
                                    c5269kD23 = c5269kD22;
                                    str3 = (String) obj2;
                                    if (str3 != null) {
                                        c5269kD22.getClass();
                                        JSONObject jSONObject5 = new JSONObject();
                                        jSONObject5.put("success", false);
                                        jSONObject5.put("message", "Abhi screen pe koi WhatsApp chat khuli nahi hai — kis ko bhejna hai, naam batao (ya pehle wo chat kholo).");
                                        if (!AbstractC2396Xa2.p("needs_input")) {
                                            jSONObject5.put("_reason", "needs_input");
                                        }
                                        return jSONObject5;
                                    }
                                    String string3 = jSONObject4.getString("message");
                                    boolean optBoolean5 = jSONObject4.optBoolean("is_group", false);
                                    boolean optBoolean6 = jSONObject4.optBoolean("confirmed", false);
                                    if (!jSONObject4.optBoolean("open_app", false)) {
                                        Set set = KT1.a;
                                        String c2 = C8266wD0.c(3, 0L);
                                        String obj5 = c2 != null ? AbstractC1564Pa2.s0(c2.toLowerCase(Locale.ROOT)).toString() : null;
                                        if (obj5 == null) {
                                            obj5 = "";
                                        }
                                        if (obj5.length() != 0) {
                                            if (!AbstractC1564Pa2.x(obj5, "खोल", false) && !AbstractC1564Pa2.x(obj5, "ओपन", false)) {
                                                List d02 = AbstractC1564Pa2.d0(obj5, new char[]{' ', ',', '.', '!', '?', '\n', '\t'}, 0, 6);
                                                ArrayList arrayList2 = new ArrayList();
                                                for (Object obj6 : d02) {
                                                    if (((String) obj6).length() > 0) {
                                                        arrayList2.add(obj6);
                                                    }
                                                }
                                                Iterator it11 = arrayList2.iterator();
                                                int i4 = 0;
                                                while (true) {
                                                    if (it11.hasNext()) {
                                                        i4++;
                                                        String str6 = (String) it11.next();
                                                        if (!AbstractC2396Xa2.u(str6, "khol", false) && (!str6.equals("open") || !SK.D(KT1.a, SK.N(i4, arrayList2)))) {
                                                        }
                                                    } else {
                                                        String R = SK.R(arrayList2, " ", null, null, null, 62);
                                                        List list5 = KT1.b;
                                                        if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                                                            Iterator it12 = list5.iterator();
                                                            while (it12.hasNext()) {
                                                                if (AbstractC1564Pa2.x(R, (String) it12.next(), false)) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        r4 = 0;
                                        z2 = false;
                                        tc2.Q = r4;
                                        tc2.R = r4;
                                        tc2.S = r4;
                                        tc2.W = 2;
                                        obj2 = c5269kD23.t(str3, string3, optBoolean5, optBoolean6, z2, z, tc2);
                                        return obj2 != enumC7579tT ? enumC7579tT : obj2;
                                    }
                                    r4 = 0;
                                    z2 = true;
                                    tc2.Q = r4;
                                    tc2.R = r4;
                                    tc2.S = r4;
                                    tc2.W = 2;
                                    obj2 = c5269kD23.t(str3, string3, optBoolean5, optBoolean6, z2, z, tc2);
                                    if (obj2 != enumC7579tT) {
                                    }
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 1266177512:
                                if (str.equals("whatsapp_read_messages")) {
                                    String optString2 = jSONObject.optString("name");
                                    tc2.W = 4;
                                    obj2 = q(tc2, optString2, optBoolean);
                                    return obj2 == enumC7579tT ? enumC7579tT : obj2;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 1432578406:
                                if (str.equals("whatsapp_send_file")) {
                                    String string4 = jSONObject.getString("name");
                                    String optString3 = jSONObject.optString("path");
                                    String optString4 = jSONObject.optString("query");
                                    String optString5 = jSONObject.optString("type");
                                    String optString6 = jSONObject.optString("caption");
                                    boolean optBoolean7 = jSONObject.optBoolean("is_group", false);
                                    boolean optBoolean8 = jSONObject.optBoolean("confirmed", false);
                                    tc2.W = 7;
                                    obj2 = s(string4, optString3, optString4, optString5, optString6, optBoolean7, optBoolean8, optBoolean, tc2);
                                    return obj2 == enumC7579tT ? enumC7579tT : obj2;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 1464713152:
                                if (str.equals("whatsapp_delete_message")) {
                                    tc2.W = 6;
                                    obj2 = h(jSONObject, optBoolean, tc2);
                                    return obj2 == enumC7579tT ? enumC7579tT : obj2;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            default:
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                        }
                    case 1:
                        z = tc2.T;
                        c5269kD23 = tc2.S;
                        jSONObject4 = tc2.R;
                        c5269kD22 = tc2.Q;
                        LX2.c(obj2);
                        str3 = (String) obj2;
                        if (str3 != null) {
                        }
                        break;
                    case 2:
                        LX2.c(obj2);
                    case 3:
                        LX2.c(obj2);
                        return obj2;
                    case 4:
                        LX2.c(obj2);
                    case 5:
                        c5269kD2 = tc2.Q;
                        LX2.c(obj2);
                        c5269kD2.getClass();
                        return p((PB2) obj2);
                    case 6:
                        LX2.c(obj2);
                    case 7:
                        LX2.c(obj2);
                    case 8:
                        LX2.c(obj2);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        tc2 = new TC2(this, cs);
        Object obj22 = tc2.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (tc2.W) {
        }
    }

    public final C9014zC2 f(boolean z) {
        return z ? this.c : this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(JSONObject jSONObject, boolean z, CS cs) {
        RC2 rc2;
        int i;
        String str;
        String str2;
        if (cs instanceof RC2) {
            rc2 = (RC2) cs;
            int i2 = rc2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rc2.T = i2 - Integer.MIN_VALUE;
                Object obj = rc2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = rc2.T;
                if (i != 0) {
                    String h = AT0.h(obj, jSONObject, "name");
                    if (!jSONObject.optBoolean("current_chat", false) && h.length() > 0) {
                        return h;
                    }
                    if (!jSONObject.optBoolean("current_chat", false)) {
                        if (h.length() == 0) {
                            return null;
                        }
                        return h;
                    }
                    C9014zC2 f = f(z);
                    rc2.Q = h;
                    rc2.T = 1;
                    Object f2 = f.f(rc2);
                    if (f2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    obj = f2;
                    str = h;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = rc2.Q;
                    LX2.c(obj);
                }
                str2 = (String) obj;
                if (str2 != null) {
                    return str.length() != 0 ? str : null;
                }
                return str2;
            }
        }
        rc2 = new RC2(this, cs);
        Object obj2 = rc2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = rc2.T;
        if (i != 0) {
        }
        str2 = (String) obj2;
        if (str2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(JSONObject jSONObject, boolean z, CS cs) {
        SC2 sc2;
        int i;
        List list;
        String str;
        C5269kD2 c5269kD2;
        String str2;
        int i2;
        String str3;
        String str4;
        C5269kD2 c5269kD22;
        String str5;
        String str6;
        GC2 gc2;
        GC2 gc22;
        if (cs instanceof SC2) {
            sc2 = (SC2) cs;
            int i3 = sc2.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sc2.X = i3 - Integer.MIN_VALUE;
                SC2 sc22 = sc2;
                Object obj = sc22.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = sc22.X;
                if (i == 0) {
                    if (i == 1) {
                        String str7 = sc22.T;
                        String str8 = sc22.S;
                        String str9 = sc22.R;
                        c5269kD22 = sc22.Q;
                        LX2.c(obj);
                        str4 = str7;
                        str6 = str8;
                        str5 = str9;
                        gc2 = (GC2) obj;
                        if (!(gc2 instanceof EC2)) {
                            return c5269kD22.v(str6, (ArrayList) ((EC2) gc2).a, str5, str4, "");
                        }
                        if (gc2 instanceof FC2) {
                            c5269kD22.getClass();
                            return AbstractC8195vw.s("success", "message", r((FC2) gc2, str5), false);
                        }
                        if (gc2 instanceof DC2) {
                            return AbstractC8195vw.s("success", "message", "Delete ho gaya.", true);
                        }
                        throw new RuntimeException();
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = sc22.U;
                    String str10 = sc22.T;
                    str3 = sc22.S;
                    String str11 = sc22.R;
                    C5269kD2 c5269kD23 = sc22.Q;
                    LX2.c(obj);
                    str = str10;
                    c5269kD2 = c5269kD23;
                    str2 = str11;
                    gc22 = (GC2) obj;
                    if (!(gc22 instanceof DC2)) {
                        synchronized (c5269kD2.k) {
                            c5269kD2.k.remove(str3);
                        }
                        return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC5894mj.q("Delete kar diya — '", ((DC2) gc22).a.size(), str2, "' ki chat se ", " message "), i2 != 0 ? "sabke liye hata diye" : "tumhare phone se hata diye", ". Check bhi kar liya hai ki wo ab chat me nahi hai."), true);
                    }
                    if (gc22 instanceof EC2) {
                        return c5269kD2.v(str3, (ArrayList) ((EC2) gc22).a, str2, str, "Beech me chat me kuch naya aa gaya, isliye maine kuch delete NAHI kiya. ");
                    }
                    if (!(gc22 instanceof FC2)) {
                        throw new RuntimeException();
                    }
                    synchronized (c5269kD2.k) {
                        c5269kD2.k.remove(str3);
                    }
                    return AbstractC8195vw.s("success", "message", r((FC2) gc22, str2), false);
                }
                LX2.c(obj);
                LC2 lc2 = z ? this.e : this.d;
                String k = AbstractC8195vw.k("name", jSONObject);
                if (k.length() == 0) {
                    return AbstractC8195vw.s("success", "message", "Kis chat me se delete karna hai — naam batao?", false);
                }
                int optInt = jSONObject.optInt("count", 1);
                int i4 = optInt < 1 ? 1 : optInt;
                String k2 = AbstractC8195vw.k("contains", jSONObject);
                boolean optBoolean = jSONObject.optBoolean("is_group", false);
                boolean z2 = !AbstractC2396Xa2.o(AbstractC1564Pa2.s0(jSONObject.optString("scope")).toString(), "me");
                boolean optBoolean2 = jSONObject.optBoolean("confirmed", false);
                String concat = "delete:".concat(k);
                if (i4 > 20) {
                    return AbstractC8195vw.s("success", "message", "Ek baar me 20 se zyada message delete nahi karti — itne taps me galat message ja sakta hai. Thode-thode karke bolo.", false);
                }
                String str12 = z2 ? "sabke liye (dono taraf se)" : "sirf tumhare phone se";
                if (optBoolean2) {
                    synchronized (this.k) {
                        list = (List) this.k.get(concat);
                    }
                    if (list == null) {
                        return AbstractC8195vw.s("success", "message", "CONFIRM_REQUIRED — maine pehle kuch dikhaya hi nahi tha, isliye kuch delete nahi kiya. Bina confirmed ke ye tool dobara call karo: main exact message padh ke sunaungi, phir 'haan' ke baad delete karungi.", true);
                    }
                    JT1 jt1 = JT1.a;
                    if (!JT1.b(concat, SK.R(list, "\n", null, null, null, 62))) {
                        return AbstractC8195vw.s("success", "message", "CONFIRM_REQUIRED — confirmation purani ho gayi, isliye kuch delete nahi kiya. Bina confirmed ke dobara call karo, main abhi ka message padh ke sunaungi.", true);
                    }
                    sc22.Q = this;
                    sc22.R = k;
                    sc22.S = concat;
                    sc22.T = str12;
                    sc22.U = z2 ? 1 : 0;
                    sc22.X = 2;
                    Object d = lc2.d(k, optBoolean, i4, k2, z2, list, sc22);
                    if (d == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str = str12;
                    c5269kD2 = this;
                    str2 = k;
                    obj = d;
                    i2 = z2 ? 1 : 0;
                    str3 = concat;
                    gc22 = (GC2) obj;
                    if (!(gc22 instanceof DC2)) {
                    }
                } else {
                    sc22.Q = this;
                    sc22.R = k;
                    sc22.S = concat;
                    sc22.T = str12;
                    sc22.X = 1;
                    Object k3 = lc2.k(k, optBoolean, i4, k2, z2, sc22);
                    if (k3 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str4 = str12;
                    c5269kD22 = this;
                    str5 = k;
                    obj = k3;
                    str6 = concat;
                    gc2 = (GC2) obj;
                    if (!(gc2 instanceof EC2)) {
                    }
                }
            }
        }
        sc2 = new SC2(this, cs);
        SC2 sc222 = sc2;
        Object obj2 = sc222.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = sc222.X;
        if (i == 0) {
        }
    }

    public final JSONObject m(String str, String str2, String str3, boolean z) {
        int intValue;
        if (z) {
            JT1 jt1 = JT1.a;
            if (JT1.b(str, str2)) {
                W5.c("WA gate confirm opened");
                return null;
            }
            if (JT1.a(str, str2)) {
                C4039fJ1 c4039fJ1 = this.m;
                String c = JT1.c(str, str2);
                long j = AbstractC0389Ds2.a.get();
                synchronized (c4039fJ1) {
                    try {
                        if (j != c4039fJ1.a) {
                            c4039fJ1.b.clear();
                            c4039fJ1.a = j;
                        }
                        Integer num = (Integer) c4039fJ1.b.get(c);
                        if (num == null) {
                            num = 0;
                        }
                        intValue = num.intValue() + 1;
                        c4039fJ1.b.put(c, Integer.valueOf(intValue));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                File file = W5.a;
                W5.c("WA gate confirm early n=" + intValue);
                return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("CONFIRM_REQUIRED — '", str, "' GROUP me abhi kuch bheja NAHI: preview ke baad user ki koi nayi baat abhi tak mere paas nahi pahunchi. Preview dobara mat padho. ", intValue <= 1 ? "Agar user ne saaf 'haan' bol diya hai to isi text ke saath ek hi baar aur confirmed=true call karo; nahi bola to unke jawab ka intezaar karo." : "Ab dobara call mat karo: user ke jawab ka intezaar karo, unke 'haan' ke baad hi confirmed=true."), true);
            }
            W5.c("WA gate confirm not-staged");
        }
        JT1.e(JT1.a, str, str2);
        return AbstractC8195vw.s("success", "message", AbstractC5894mj.k(str2, "\n\nYe user ko sunao aur poochho \"bhej dun?\". Saaf 'haan' ke baad wahi tool dobara call karo — same text ke saath aur confirmed=true. ", z ? "(confirmed=true aaya tha, par user ne ye exact text pehle suna hi nahi — ya to pehli call thi, ya text badal gaya, ya preview purana ho gaya — isliye rok diya.)" : "", AbstractC8195vw.o("CONFIRM_REQUIRED — '", str, "' ek GROUP hai, isliye maine abhi kuch bheja NAHI hai. ", str3, ":\n\n")), true);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|(1:(1:9)(2:18|19))(2:20|(2:25|(1:27))(1:24))|10|11|(1:13)|15))|28|6|(0)(0)|10|11|(0)|15) */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056 A[Catch: all -> 0x005a, TRY_LEAVE, TryCatch #0 {all -> 0x005a, blocks: (B:11:0x004e, B:13:0x0056), top: B:10:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(String str, CS cs) {
        UC2 uc2;
        int i;
        MayaAccessibilityService mayaAccessibilityService;
        if (cs instanceof UC2) {
            uc2 = (UC2) cs;
            int i2 = uc2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uc2.S = i2 - Integer.MIN_VALUE;
                Object obj = uc2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = uc2.S;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    if (str != null && AbstractC2396Xa2.u(str, "com.whatsapp", false)) {
                        return c0589Fq2;
                    }
                    uc2.getClass();
                    uc2.S = 1;
                    if (AbstractC4040fJ2.d(1500L, uc2) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                C3707e c3707e = C3707e.a;
                MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                mayaAccessibilityService = MayaAccessibilityService.U;
                if (mayaAccessibilityService != null) {
                    mayaAccessibilityService.performGlobalAction(2);
                }
                return c0589Fq2;
            }
        }
        uc2 = new UC2(this, cs);
        Object obj2 = uc2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = uc2.S;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        C3707e c3707e2 = C3707e.a;
        MayaAccessibilityService mayaAccessibilityService22 = MayaAccessibilityService.U;
        mayaAccessibilityService = MayaAccessibilityService.U;
        if (mayaAccessibilityService != null) {
        }
        return c0589Fq22;
    }

    public final Object o(CS cs, String str, boolean z) {
        return !z ? KX2.h(AbstractC7349sY.b, new VC2(this, str, null), cs) : Boolean.TRUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(CS cs, String str, boolean z) {
        WC2 wc2;
        int i;
        C5269kD2 c5269kD2;
        List m0;
        if (cs instanceof WC2) {
            wc2 = (WC2) cs;
            int i2 = wc2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wc2.T = i2 - Integer.MIN_VALUE;
                Object obj = wc2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = wc2.T;
                if (i != 0) {
                    LX2.c(obj);
                    InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
                    C1310Mp0.r(this.a);
                    int i3 = 0;
                    if (AbstractC2396Xa2.p(str)) {
                        if (!C1310Mp0.z(this.a)) {
                            return k(1);
                        }
                        C3886ei c3886ei = MayaNotificationListener.T;
                        synchronized (c3886ei) {
                            m0 = SK.m0(10, c3886ei);
                        }
                        if (m0.isEmpty()) {
                            boolean A = C1310Mp0.A(this.a);
                            boolean z2 = MayaNotificationListener.Z && MayaNotificationListener.Y != null;
                            boolean z3 = MayaNotificationListener.a0 > 0 && System.currentTimeMillis() - MayaNotificationListener.a0 <= 21600000;
                            if (!A) {
                                i3 = 1;
                            } else if (!z2) {
                                i3 = 2;
                            } else if (z3) {
                                i3 = 3;
                            }
                            if (i3 != 0) {
                                return k(i3);
                            }
                        }
                        return AbstractC8195vw.s("success", "message", C1310Mp0.s(m0), true);
                    }
                    List D = C1310Mp0.D(10, str);
                    if (!D.isEmpty()) {
                        return AbstractC8195vw.s("success", "message", C1310Mp0.s(D), true);
                    }
                    if (!WZ2.a(this.a)) {
                        W5.c("WA read locked cached=0");
                        JSONObject s = AbstractC8195vw.s("success", "message", "Phone lock hai aur notification me '" + str + "' ka koi naya message nahi hai, isliye chat khol ke padh nahi payi — kuch padha NAHI. User se kaho phone unlock karke bolein.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    C9014zC2 f = f(z);
                    wc2.Q = this;
                    wc2.T = 1;
                    obj = f.H(str, wc2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5269kD2 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5269kD2 = wc2.Q;
                    LX2.c(obj);
                }
                c5269kD2.getClass();
                return p((PB2) obj);
            }
        }
        wc2 = new WC2(this, cs);
        Object obj2 = wc2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = wc2.T;
        if (i != 0) {
        }
        c5269kD2.getClass();
        return p((PB2) obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0261 A[PHI: r7
      0x0261: PHI (r7v23 java.lang.Object) = (r7v22 java.lang.Object), (r7v1 java.lang.Object) binds: [B:36:0x025e, B:16:0x0048] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0260 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, boolean z3, CS cs) {
        XC2 xc2;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        String obj2;
        String str6;
        C5269kD2 c5269kD2;
        String str7;
        boolean z4;
        Object obj3;
        boolean z5;
        C4242g71 c4242g71;
        String str8;
        boolean z6;
        C4242g71 c4242g712;
        C4242g71 c4242g713;
        String str9 = str3;
        String str10 = str5;
        boolean z7 = z;
        boolean z8 = z2;
        if (cs instanceof XC2) {
            xc2 = (XC2) cs;
            int i2 = xc2.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xc2.Z = i2 - Integer.MIN_VALUE;
                obj = xc2.X;
                enumC7579tT = EnumC7579tT.N;
                i = xc2.Z;
                if (i != 0) {
                    LX2.c(obj);
                    if (!this.f.d()) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Gallery/files ki permission OFF hai — Settings > Permissions me 'Gallery & files' allow kar do, phir bhej dungi 🥺.", false);
                        if (!AbstractC2396Xa2.p("needs_permission")) {
                            s.put("_reason", "needs_permission");
                        }
                        return s;
                    }
                    obj2 = AbstractC1564Pa2.s0(str2).toString();
                    if (obj2.length() == 0) {
                        obj2 = AbstractC1564Pa2.s0(str3).toString();
                        if (!V61.c(obj2)) {
                            obj2 = null;
                        }
                        if (obj2 == null) {
                            obj2 = "";
                        }
                    }
                    if (obj2.length() <= 0) {
                        LV lv = AbstractC7349sY.b;
                        str6 = "_reason";
                        C2763aD2 c2763aD2 = new C2763aD2(this, str9, str4, null);
                        xc2.Q = this;
                        xc2.R = str;
                        xc2.S = str9;
                        xc2.T = str10;
                        xc2.U = z7;
                        xc2.V = z8;
                        xc2.W = z3;
                        xc2.Z = 2;
                        obj = KX2.h(lv, c2763aD2, xc2);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5269kD2 = this;
                        str7 = str;
                        z4 = z3;
                        c4242g713 = (C4242g71) obj;
                        if (c4242g713 != null) {
                        }
                    } else {
                        if (V61.b(obj2)) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ye file Termux ke private folder me hai (", obj2, ") — wahan se na main utha sakti hoon na WhatsApp. Pehle termux_run se use phone ki storage me copy karo (jaise: cp <file> /sdcard/Maya/), phir us naye path ke saath ye tool dobara call karo. Abhi kuch bheja NAHI."), false);
                            if (!AbstractC2396Xa2.p("blocked_by_os")) {
                                s2.put("_reason", "blocked_by_os");
                            }
                            return s2;
                        }
                        LV lv2 = AbstractC7349sY.b;
                        ZC2 zc2 = new ZC2(this, obj2, null);
                        xc2.Q = this;
                        xc2.R = str;
                        xc2.S = str10;
                        xc2.T = obj2;
                        xc2.U = z7;
                        xc2.V = z8;
                        xc2.W = z3;
                        xc2.Z = 1;
                        Object h = KX2.h(lv2, zc2, xc2);
                        if (h == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5269kD2 = this;
                        str7 = str;
                        z4 = z3;
                        obj3 = h;
                        z5 = z8;
                        c4242g71 = (C4242g71) obj3;
                        if (c4242g71 != null) {
                        }
                    }
                } else if (i == 1) {
                    z4 = xc2.W;
                    z5 = xc2.V;
                    boolean z9 = xc2.U;
                    String str11 = (String) xc2.T;
                    String str12 = xc2.S;
                    str7 = xc2.R;
                    c5269kD2 = xc2.Q;
                    LX2.c(obj);
                    z7 = z9;
                    str10 = str12;
                    obj3 = obj;
                    obj2 = str11;
                    c4242g71 = (C4242g71) obj3;
                    if (c4242g71 != null) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Is path pe koi file nahi mili: ", obj2, " — kuch bheja NAHI. Path ek baar check karo (find_files se, ya Termux me ls se), ya file ka naam query me do."), false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                            s3.put("_reason", "not_found");
                        }
                        return s3;
                    }
                    str8 = str10;
                    z6 = z7;
                    c4242g712 = c4242g71;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                LX2.c(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z4 = xc2.W;
                        z5 = xc2.V;
                        z6 = xc2.U;
                        c4242g712 = (C4242g71) xc2.T;
                        str8 = xc2.S;
                        str7 = xc2.R;
                        c5269kD2 = xc2.Q;
                        LX2.c(obj);
                        boolean z10 = z4;
                        boolean z11 = z6;
                        if (((Boolean) obj).booleanValue()) {
                            String lastPathSegment = c4242g712.b.getLastPathSegment();
                            if (lastPathSegment == null) {
                                lastPathSegment = c4242g712.d;
                            }
                            JSONObject m = c5269kD2.m(str7, AbstractC1815Rl1.g("file: ", lastPathSegment, AbstractC2396Xa2.p(str8) ? "" : "\ncaption: ".concat(str8)), "Ye file jayegi", z5);
                            if (m != null) {
                                return m;
                            }
                        }
                        String k = AbstractC3830eU.k("file\u0001", AbstractC1564Pa2.s0(str7).toString().toLowerCase(Locale.ROOT), "\u0001", AbstractC1564Pa2.s0(c4242g712.b.toString()).toString());
                        C5534lH1 c5534lH1 = c5269kD2.j;
                        YC2 yc2 = new YC2(c5269kD2, k, str7, z10, c4242g712, str8, z11, null);
                        xc2.Q = null;
                        xc2.R = null;
                        xc2.S = null;
                        xc2.T = null;
                        xc2.Z = 4;
                        obj = c5269kD2.u(c5534lH1, k, "file", yc2, xc2);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    }
                    z4 = xc2.W;
                    boolean z12 = xc2.V;
                    boolean z13 = xc2.U;
                    String str13 = (String) xc2.T;
                    String str14 = xc2.S;
                    str7 = xc2.R;
                    c5269kD2 = xc2.Q;
                    LX2.c(obj);
                    str6 = "_reason";
                    z8 = z12;
                    str9 = str14;
                    z7 = z13;
                    str10 = str13;
                    c4242g713 = (C4242g71) obj;
                    if (c4242g713 != null) {
                        if (AbstractC2396Xa2.p(str9)) {
                            str9 = "recent";
                        }
                        JSONObject s4 = AbstractC8195vw.s("success", "message", "Bhejne ke liye '" + ((Object) str9) + "' jaisa kuch nahi mila — kuch bheja NAHI.", false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                            s4.put(str6, "not_found");
                        }
                        return s4;
                    }
                    z5 = z8;
                    str8 = str10;
                    z6 = z7;
                    c4242g712 = c4242g713;
                }
                xc2.Q = c5269kD2;
                xc2.R = str7;
                xc2.S = str8;
                xc2.T = c4242g712;
                xc2.U = z6;
                xc2.V = z5;
                xc2.W = z4;
                xc2.Z = 3;
                obj = c5269kD2.o(xc2, str7, z6);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                boolean z102 = z4;
                boolean z112 = z6;
                if (((Boolean) obj).booleanValue()) {
                }
                String k2 = AbstractC3830eU.k("file\u0001", AbstractC1564Pa2.s0(str7).toString().toLowerCase(Locale.ROOT), "\u0001", AbstractC1564Pa2.s0(c4242g712.b.toString()).toString());
                C5534lH1 c5534lH12 = c5269kD2.j;
                YC2 yc22 = new YC2(c5269kD2, k2, str7, z102, c4242g712, str8, z112, null);
                xc2.Q = null;
                xc2.R = null;
                xc2.S = null;
                xc2.T = null;
                xc2.Z = 4;
                obj = c5269kD2.u(c5534lH12, k2, "file", yc22, xc2);
                if (obj == enumC7579tT) {
                }
            }
        }
        xc2 = new XC2(this, cs);
        obj = xc2.X;
        enumC7579tT = EnumC7579tT.N;
        i = xc2.Z;
        if (i != 0) {
        }
        xc2.Q = c5269kD2;
        xc2.R = str7;
        xc2.S = str8;
        xc2.T = c4242g712;
        xc2.U = z6;
        xc2.V = z5;
        xc2.W = z4;
        xc2.Z = 3;
        obj = c5269kD2.o(xc2, str7, z6);
        if (obj == enumC7579tT) {
        }
        boolean z1022 = z4;
        boolean z1122 = z6;
        if (((Boolean) obj).booleanValue()) {
        }
        String k22 = AbstractC3830eU.k("file\u0001", AbstractC1564Pa2.s0(str7).toString().toLowerCase(Locale.ROOT), "\u0001", AbstractC1564Pa2.s0(c4242g712.b.toString()).toString());
        C5534lH1 c5534lH122 = c5269kD2.j;
        YC2 yc222 = new YC2(c5269kD2, k22, str7, z1022, c4242g712, str8, z1122, null);
        xc2.Q = null;
        xc2.R = null;
        xc2.S = null;
        xc2.T = null;
        xc2.Z = 4;
        obj = c5269kD2.u(c5534lH122, k22, "file", yc222, xc2);
        if (obj == enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, CS cs) {
        C3014bD2 c3014bD2;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        int i2;
        C7041rJ1 p;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        String str3;
        String str4;
        C5269kD2 c5269kD2;
        int i3;
        String str5;
        String str6;
        JSONObject m;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (cs instanceof C3014bD2) {
            c3014bD2 = (C3014bD2) cs;
            int i4 = c3014bD2.b0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3014bD2.b0 = i4 - Integer.MIN_VALUE;
                obj = c3014bD2.Z;
                enumC7579tT = EnumC7579tT.N;
                i = c3014bD2.b0;
                i2 = 1;
                if (i != 0) {
                    LX2.c(obj);
                    if (z3) {
                        p = null;
                    } else {
                        InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
                        p = C1310Mp0.p(str);
                    }
                    c3014bD2.Q = this;
                    c3014bD2.R = str;
                    c3014bD2.S = str2;
                    c3014bD2.T = p;
                    c3014bD2.U = z;
                    c3014bD2.V = z2;
                    c3014bD2.W = z3;
                    c3014bD2.X = z4;
                    c3014bD2.b0 = 1;
                    Object o2 = o(c3014bD2, str, z);
                    if (o2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    z5 = z;
                    z6 = z3;
                    z7 = z2;
                    z8 = z4;
                    str3 = str2;
                    obj = o2;
                    str4 = str;
                    c5269kD2 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            jSONObject2 = (JSONObject) c3014bD2.S;
                            str5 = c3014bD2.R;
                            str6 = (String) c3014bD2.Q;
                            LX2.c(obj);
                            if (!((Boolean) obj).booleanValue()) {
                                JT1.e(JT1.a, str6, str5);
                            }
                            return jSONObject2;
                        }
                        i3 = c3014bD2.Y;
                        str5 = c3014bD2.R;
                        str6 = (String) c3014bD2.Q;
                        LX2.c(obj);
                        jSONObject = (JSONObject) obj;
                        if (i3 == 0 && !jSONObject.optBoolean("success")) {
                            ConcurrentHashMap concurrentHashMap = NT1.a;
                            c3014bD2.Q = str6;
                            c3014bD2.R = str5;
                            c3014bD2.S = jSONObject;
                            c3014bD2.b0 = 3;
                            Boolean f = NT1.f(c3014bD2);
                            if (f == enumC7579tT) {
                                return enumC7579tT;
                            }
                            obj = f;
                            jSONObject2 = jSONObject;
                            if (!((Boolean) obj).booleanValue()) {
                            }
                            return jSONObject2;
                        }
                    }
                    boolean z9 = c3014bD2.X;
                    boolean z10 = c3014bD2.W;
                    z7 = c3014bD2.V;
                    boolean z11 = c3014bD2.U;
                    p = c3014bD2.T;
                    str3 = (String) c3014bD2.S;
                    str4 = c3014bD2.R;
                    C5269kD2 c5269kD22 = (C5269kD2) c3014bD2.Q;
                    LX2.c(obj);
                    z8 = z9;
                    z6 = z10;
                    z5 = z11;
                    c5269kD2 = c5269kD22;
                }
                if (!((Boolean) obj).booleanValue() && (p == null || !p.c)) {
                    i2 = 0;
                }
                if (i2 == 0 && (m = c5269kD2.m(str4, str3, "Ye message jayega", z7)) != null) {
                    return m;
                }
                c3014bD2.Q = str4;
                c3014bD2.R = str3;
                c3014bD2.S = null;
                c3014bD2.T = null;
                c3014bD2.Y = i2;
                c3014bD2.b0 = 2;
                c5269kD2.getClass();
                String d = BX2.d(str4, str3);
                if (z6) {
                    d = AbstractC5894mj.j(d, "\u0001app");
                }
                obj = c5269kD2.u(c5269kD2.j, d, "message", new C3515dD2(c5269kD2, d, str4, str3, z5, p, z8, z6, null), c3014bD2);
                if (obj != enumC7579tT) {
                    return enumC7579tT;
                }
                i3 = i2;
                str5 = str3;
                str6 = str4;
                jSONObject = (JSONObject) obj;
                return i3 == 0 ? jSONObject : jSONObject;
            }
        }
        c3014bD2 = new C3014bD2(this, cs);
        obj = c3014bD2.Z;
        enumC7579tT = EnumC7579tT.N;
        i = c3014bD2.b0;
        i2 = 1;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
            i2 = 0;
        }
        if (i2 == 0) {
        }
        c3014bD2.Q = str4;
        c3014bD2.R = str3;
        c3014bD2.S = null;
        c3014bD2.T = null;
        c3014bD2.Y = i2;
        c3014bD2.b0 = 2;
        c5269kD2.getClass();
        String d2 = BX2.d(str4, str3);
        if (z6) {
        }
        obj = c5269kD2.u(c5269kD2.j, d2, "message", new C3515dD2(c5269kD2, d2, str4, str3, z5, p, z8, z6, null), c3014bD2);
        if (obj != enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(C5534lH1 c5534lH1, String str, String str2, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        C4016fD2 c4016fD2;
        int i;
        int i2;
        Object b;
        if (cs instanceof C4016fD2) {
            c4016fD2 = (C4016fD2) cs;
            int i3 = c4016fD2.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c4016fD2.V = i3 - Integer.MIN_VALUE;
                Object obj = c4016fD2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4016fD2.V;
                if (i != 0) {
                    LX2.c(obj);
                    i2 = c5534lH1.d;
                    c4016fD2.Q = c5534lH1;
                    c4016fD2.R = str2;
                    c4016fD2.S = i2;
                    c4016fD2.V = 1;
                    b = c5534lH1.b(str, interfaceC0543Ff0, c4016fD2);
                    if (b == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = c4016fD2.S;
                    str2 = c4016fD2.R;
                    C5534lH1 c5534lH12 = c4016fD2.Q;
                    LX2.c(obj);
                    i2 = i4;
                    c5534lH1 = c5534lH12;
                    b = obj;
                }
                JSONObject jSONObject = (JSONObject) b;
                if (c5534lH1.d != i2) {
                    File file = W5.a;
                    W5.c("WHATSAPP " + str2 + " repeat answered by the call in flight ok=" + jSONObject.optBoolean("success"));
                }
                return jSONObject;
            }
        }
        c4016fD2 = new C4016fD2(this, cs);
        Object obj2 = c4016fD2.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4016fD2.V;
        if (i != 0) {
        }
        JSONObject jSONObject2 = (JSONObject) b;
        if (c5534lH1.d != i2) {
        }
        return jSONObject2;
    }

    public final JSONObject v(String str, ArrayList arrayList, String str2, String str3, String str4) {
        synchronized (this.k) {
            this.k.put(str, arrayList);
        }
        JT1.e(JT1.a, str, SK.R(arrayList, "\n", null, null, null, 62));
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                TK.s();
                throw null;
            }
            arrayList2.add(i2 + ". \"" + ((String) next) + "\"");
            i = i2;
        }
        String R = SK.R(arrayList2, "\n", null, null, null, 62);
        int size = arrayList.size();
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        sb.append("CONFIRM_REQUIRED — abhi kuch delete NAHI kiya. '");
        sb.append(str2);
        sb.append("' ki chat me se ye ");
        sb.append(size);
        AbstractC3637di0.o(sb, " message delete honge (", str3, "):\n\n", R);
        sb.append("\n\nYe user ko padh ke sunao aur poochho \"ye delete kar dun?\". Saaf 'haan' ke baad wahi tool same arguments ke saath dobara call karo, confirmed=true daal ke. Delete wapas nahi aata, isliye bina poochhe kabhi mat karna.");
        return AbstractC8195vw.s("success", "message", sb.toString(), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x022d -> B:40:0x0230). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0296 -> B:34:0x02c5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x02b6 -> B:33:0x02bc). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(JSONObject jSONObject, CS cs) {
        C4518hD2 c4518hD2;
        C5269kD2 c5269kD2;
        int i;
        boolean optBoolean;
        UZ uz;
        String str;
        C4518hD2 c4518hD22;
        C5269kD2 c5269kD22;
        String str2;
        C5269kD2 c5269kD23;
        TZ tz;
        C5269kD2 c5269kD24;
        boolean z;
        List list;
        C3208c00 c3208c00;
        C3208c00 c3208c002;
        AbstractC2707a00 abstractC2707a00;
        String str3;
        XZ xz;
        TZ tz2;
        String str4;
        C5269kD2 c5269kD25;
        AbstractC2707a00 abstractC2707a002;
        String s;
        if (cs instanceof C4518hD2) {
            c4518hD2 = (C4518hD2) cs;
            int i2 = c4518hD2.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4518hD2.X = i2 - Integer.MIN_VALUE;
                c5269kD2 = this;
                Object obj = c4518hD2.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4518hD2.X;
                boolean z2 = false;
                z2 = false;
                if (i != 0) {
                    String h = AT0.h(obj, jSONObject, "name");
                    String k = AbstractC8195vw.k("about", jSONObject);
                    if (h.length() == 0 || k.length() == 0) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Kisko bhejna hai aur kya kehna hai — dono chahiye.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s2.put("_reason", "needs_input");
                        }
                        return s2;
                    }
                    UZ uz2 = new UZ(h, k, jSONObject.optString("tone"), jSONObject.optString("length"), jSONObject.optString("language"));
                    optBoolean = jSONObject.optBoolean("is_group", false);
                    uz = uz2;
                    str = h;
                    c4518hD22 = c4518hD2;
                    c5269kD22 = c5269kD2;
                    c5269kD22.getClass();
                    c3208c00 = n;
                    long j = AbstractC0389Ds2.a.get();
                    synchronized (c3208c00) {
                    }
                } else if (i == 1) {
                    optBoolean = c4518hD2.U;
                    UZ uz3 = (UZ) c4518hD2.S;
                    String str5 = (String) c4518hD2.R;
                    c5269kD24 = (C5269kD2) c4518hD2.Q;
                    LX2.c(obj);
                    uz = uz3;
                    z = true;
                    str = str5;
                    list = (List) obj;
                    if (list == null) {
                    }
                } else {
                    if (i == 2) {
                        tz = (TZ) c4518hD2.S;
                        str2 = (String) c4518hD2.R;
                        c5269kD23 = (C5269kD2) c4518hD2.Q;
                        LX2.c(obj);
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        c5269kD23.getClass();
                        return i(str2, tz, booleanValue, null);
                    }
                    if (i != 3) {
                        if (i == 4) {
                            tz2 = (TZ) c4518hD2.T;
                            str4 = (String) c4518hD2.S;
                            c5269kD25 = (C5269kD2) c4518hD2.R;
                            abstractC2707a002 = (AbstractC2707a00) c4518hD2.Q;
                            LX2.c(obj);
                            boolean booleanValue2 = ((Boolean) obj).booleanValue();
                            Boolean valueOf = Boolean.valueOf(((WZ) abstractC2707a002).b);
                            c5269kD25.getClass();
                            return i(str4, tz2, booleanValue2, valueOf);
                        }
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        xz = (XZ) c4518hD2.S;
                        str3 = (String) c4518hD2.R;
                        c5269kD22 = (C5269kD2) c4518hD2.Q;
                        LX2.c(obj);
                        boolean booleanValue3 = ((Boolean) obj).booleanValue();
                        c5269kD22.getClass();
                        String str6 = xz.a;
                        if (xz.b) {
                            s = AbstractC5894mj.s("User ne iske baad abhi tak kuch nahi kaha. Agar ye draft unhe suna chuki ho to chup-chaap unke jawab ka intezaar karo; nahi sunaya to ab sunao. Is request ke liye ye tool dobara mat chalao. ", "'haan/bhej do' ke baad `whatsapp_send_message` call karo isi text ke saath".concat(booleanValue3 ? " (group hai — is_group=true aur confirmed=true)." : "."));
                        } else {
                            s = AbstractC1815Rl1.g("User ne iske baad kuch kaha hai: agar 'haan/bhej do' kaha to ", "'haan/bhej do' ke baad `whatsapp_send_message` call karo isi text ke saath".concat(booleanValue3 ? " (group hai — is_group=true aur confirmed=true)." : "."), " Agar badlav maanga hai to wo badlav `about` / `tone` me likh ke ye tool chalao.");
                        }
                        StringBuilder o2 = AbstractC8195vw.o("DRAFT_READY, pehle se (naya draft NAHI likha, bheja bhi NAHI) — '", str3, "' ka draft pehle hi taiyaar hai:\n\n", str6, "\n\n");
                        o2.append(s);
                        return AbstractC8195vw.s("success", "message", o2.toString(), true);
                    }
                    optBoolean = c4518hD2.U;
                    AbstractC2707a00 abstractC2707a003 = (AbstractC2707a00) c4518hD2.T;
                    UZ uz4 = (UZ) c4518hD2.S;
                    String str7 = (String) c4518hD2.R;
                    C5269kD2 c5269kD26 = (C5269kD2) c4518hD2.Q;
                    LX2.c(obj);
                    char c = 3;
                    UZ uz5 = uz4;
                    List list2 = (List) obj;
                    c4518hD22 = c4518hD2;
                    c5269kD22 = c5269kD26;
                    uz = uz5;
                    if (list2 == null) {
                        TZ tz3 = (TZ) SK.K(list2);
                        if (tz3 != null) {
                            c4518hD22.Q = abstractC2707a003;
                            c4518hD22.R = c5269kD22;
                            c4518hD22.S = str7;
                            c4518hD22.T = tz3;
                            c4518hD22.X = 4;
                            obj = c5269kD22.o(c4518hD22, str7, optBoolean);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            tz2 = tz3;
                            str4 = str7;
                            AbstractC2707a00 abstractC2707a004 = abstractC2707a003;
                            c5269kD25 = c5269kD22;
                            abstractC2707a002 = abstractC2707a004;
                            boolean booleanValue22 = ((Boolean) obj).booleanValue();
                            Boolean valueOf2 = Boolean.valueOf(((WZ) abstractC2707a002).b);
                            c5269kD25.getClass();
                            return i(str4, tz2, booleanValue22, valueOf2);
                        }
                        z2 = false;
                        str = str7;
                        c5269kD22.getClass();
                        c3208c00 = n;
                        long j2 = AbstractC0389Ds2.a.get();
                        synchronized (c3208c00) {
                            try {
                            } catch (Throwable th) {
                                th = th;
                                c3208c002 = c3208c00;
                            }
                        }
                        c3208c00.b();
                        String a = uz.a();
                        String R = SK.R(TK.m(uz.a, uz.b, uz.c, uz.d, uz.e), "|", null, null, BR.r0, 30);
                        VZ vz = (VZ) c3208c00.d.get(a);
                        if (vz == null) {
                            try {
                                QZ qz = (QZ) c3208c00.e.get(a);
                                if (qz != null) {
                                    boolean z3 = j2 > qz.d ? true : z2 ? 1 : 0;
                                    TZ tz4 = qz.b;
                                    if (tz4 instanceof SZ) {
                                        if (!z3 || TX2.b(qz.a, R)) {
                                            abstractC2707a00 = new XZ(((SZ) tz4).a, z3);
                                        }
                                    } else if ((tz4 instanceof RZ) && !z3 && ((Number) c3208c00.a.a()).longValue() - qz.c <= c3208c00.c) {
                                        ((RZ) tz4).getClass();
                                        abstractC2707a00 = new YZ(z2);
                                    }
                                    c5269kD22.getClass();
                                    c3208c00 = n;
                                    long j22 = AbstractC0389Ds2.a.get();
                                    synchronized (c3208c00) {
                                    }
                                }
                                NL a2 = AbstractC6717q03.a();
                                c3208c00.d.put(a, new VZ(R, a2, ((Number) c3208c00.a.a()).longValue()));
                                ZZ zz = new ZZ(a, R, a2);
                                abstractC2707a00 = zz;
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                            c3208c002 = c3208c00;
                        } else {
                            abstractC2707a00 = new WZ((NL) vz.b, TX2.b(vz.a, R), ((Number) c3208c00.a.a()).longValue() - vz.c);
                        }
                        if (abstractC2707a00 instanceof ZZ) {
                            UZ uz6 = uz;
                            KX2.d(o, null, z2 ? 1 : 0, new C4267gD2(c5269kD22, uz, (ZZ) abstractC2707a00, optBoolean, null), 3);
                            C4769iD2 c4769iD2 = new C4769iD2(c5269kD22, abstractC2707a00, null);
                            c4518hD22.Q = c5269kD22;
                            c4518hD22.R = str;
                            c4518hD22.S = uz6;
                            c4518hD22.T = null;
                            c4518hD22.U = optBoolean;
                            z = true;
                            c4518hD22.X = 1;
                            Object e = AbstractC6067nP2.e(30000L, c4769iD2, c4518hD22);
                            if (e == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c5269kD24 = c5269kD22;
                            uz = uz6;
                            c4518hD2 = c4518hD22;
                            obj = e;
                            list = (List) obj;
                            if (list == null) {
                                c5269kD24.getClass();
                                W5.c("WHATSAPP draft deadline passed joined=false");
                                return j(str, z, z2);
                            }
                            TZ tz5 = (TZ) SK.K(list);
                            if (tz5 != null) {
                                c4518hD2.Q = c5269kD24;
                                c4518hD2.R = str;
                                c4518hD2.S = tz5;
                                c4518hD2.X = 2;
                                Object o3 = c5269kD24.o(c4518hD2, str, optBoolean);
                                if (o3 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                str2 = str;
                                c5269kD23 = c5269kD24;
                                obj = o3;
                                tz = tz5;
                                boolean booleanValue4 = ((Boolean) obj).booleanValue();
                                c5269kD23.getClass();
                                return i(str2, tz, booleanValue4, null);
                            }
                            c4518hD22 = c4518hD2;
                            c5269kD22 = c5269kD24;
                            c5269kD22.getClass();
                            c3208c00 = n;
                            long j222 = AbstractC0389Ds2.a.get();
                            synchronized (c3208c00) {
                            }
                        } else {
                            UZ uz7 = uz;
                            if (!(abstractC2707a00 instanceof WZ)) {
                                if (!(abstractC2707a00 instanceof XZ)) {
                                    if (!(abstractC2707a00 instanceof YZ)) {
                                        throw new RuntimeException();
                                    }
                                    W5.c("WHATSAPP draft still failing — not tried again");
                                    return j(str, ((YZ) abstractC2707a00).a, true);
                                }
                                File file = W5.a;
                                XZ xz2 = (XZ) abstractC2707a00;
                                AT0.l("WHATSAPP draft reuse spoke=", xz2.b);
                                c4518hD22.Q = c5269kD22;
                                c4518hD22.R = str;
                                c4518hD22.S = xz2;
                                c4518hD22.T = null;
                                c4518hD22.X = 5;
                                obj = c5269kD22.o(c4518hD22, str, optBoolean);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                str3 = str;
                                xz = xz2;
                                boolean booleanValue32 = ((Boolean) obj).booleanValue();
                                c5269kD22.getClass();
                                String str62 = xz.a;
                                if (xz.b) {
                                }
                                StringBuilder o22 = AbstractC8195vw.o("DRAFT_READY, pehle se (naya draft NAHI likha, bheja bhi NAHI) — '", str3, "' ka draft pehle hi taiyaar hai:\n\n", str62, "\n\n");
                                o22.append(s);
                                return AbstractC8195vw.s("success", "message", o22.toString(), true);
                            }
                            File file2 = W5.a;
                            WZ wz = (WZ) abstractC2707a00;
                            W5.c("WHATSAPP draft join — one already being written same=" + wz.b + " age_ms=" + wz.c);
                            long m = BU2.m(30000 - wz.c, 0L, 30000L);
                            if (m <= 0) {
                                str7 = str;
                                abstractC2707a003 = abstractC2707a00;
                                uz = uz7;
                                c = 3;
                                list2 = null;
                                if (list2 == null) {
                                    c5269kD22.getClass();
                                    W5.c("WHATSAPP draft deadline passed joined=true");
                                    return j(str7, true, false);
                                }
                            } else {
                                C5018jD2 c5018jD2 = new C5018jD2(c5269kD22, abstractC2707a00, null);
                                c4518hD22.Q = c5269kD22;
                                c4518hD22.R = str;
                                c4518hD22.S = uz7;
                                c4518hD22.T = abstractC2707a00;
                                c4518hD22.U = optBoolean;
                                c = 3;
                                c4518hD22.X = 3;
                                Object e2 = AbstractC6067nP2.e(m, c5018jD2, c4518hD22);
                                if (e2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c5269kD26 = c5269kD22;
                                str7 = str;
                                abstractC2707a003 = abstractC2707a00;
                                uz4 = uz7;
                                c4518hD2 = c4518hD22;
                                obj = e2;
                                UZ uz52 = uz4;
                                List list22 = (List) obj;
                                c4518hD22 = c4518hD2;
                                c5269kD22 = c5269kD26;
                                uz = uz52;
                                if (list22 == null) {
                                }
                            }
                        }
                    }
                }
            }
        }
        c5269kD2 = this;
        c4518hD2 = new C4518hD2(c5269kD2, cs);
        Object obj2 = c4518hD2.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4518hD2.X;
        boolean z22 = false;
        z22 = false;
        if (i != 0) {
        }
    }
}
