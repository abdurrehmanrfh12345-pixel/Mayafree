package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: Ob, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1461Ob extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1461Ob(C2909ao0 c2909ao0, String str, String str2, String str3, JSONObject jSONObject) {
        super(0);
        this.O = 8;
        this.P = c2909ao0;
        this.S = str;
        this.Q = str2;
        this.R = str3;
        this.T = jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Integer] */
    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        String str;
        String jSONObject;
        String str2;
        String str3;
        String str4;
        str = "";
        CS cs = null;
        r5 = null;
        String str5 = null;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj = this.S;
        Object obj2 = this.T;
        Object obj3 = this.Q;
        Object obj4 = this.P;
        Object obj5 = this.R;
        switch (this.O) {
            case 0:
                ((YA1) obj4).k((InterfaceC0439Ef0) obj3, (C3005bB1) obj5, (String) obj, (HD0) obj2);
                return c0589Fq2;
            case 1:
                KX2.d((InterfaceC7329sT) obj4, null, 0, new C3656dn((Context) obj3, (C6675pq2) obj5, (C2663Zp1) obj, (InterfaceC1367Nd1) obj2, null), 3);
                return c0589Fq2;
            case 2:
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj3;
                String obj6 = AbstractC1564Pa2.s0((String) interfaceC1367Nd1.getValue()).toString();
                InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) obj5;
                Uri uri = (Uri) interfaceC1367Nd12.getValue();
                Context context = (Context) obj4;
                if (uri != null) {
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    C3160bo0.E(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.SEND_FILE").putExtra("extra_file_uri", uri.toString()).putExtra("extra_text", obj6));
                } else if (((Boolean) ((InterfaceC1367Nd1) obj).getValue()).booleanValue() && obj6.length() > 0) {
                    C3160bo0 c3160bo02 = MayaForegroundService.p5;
                    C3160bo0.E(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.VOICE_REPLY_PREPARE").putExtra("extra_text", obj6));
                } else if (obj6.length() > 0) {
                    C3160bo0 c3160bo03 = MayaForegroundService.p5;
                    C3160bo0.E(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.CHAT_TEXT").putExtra("extra_text", obj6));
                }
                interfaceC1367Nd1.setValue("");
                interfaceC1367Nd12.setValue(null);
                ((InterfaceC1367Nd1) obj2).setValue("");
                return c0589Fq2;
            case 3:
                int h = ((C2663Zp1) obj3).h();
                if (h == 0) {
                    cs = 0;
                } else if (h == 1) {
                    cs = 1;
                }
                Boolean bool = (Boolean) ((InterfaceC1367Nd1) obj5).getValue();
                bool.booleanValue();
                List list = F40.k;
                Integer valueOf = Integer.valueOf(PO2.a((int) ((Number) ((InterfaceC1367Nd1) obj).getValue()).floatValue()));
                Boolean bool2 = (Boolean) ((InterfaceC1367Nd1) obj2).getValue();
                bool2.booleanValue();
                ((InterfaceC1167Lf0) obj4).q(cs, bool, valueOf, bool2);
                return c0589Fq2;
            case 4:
                KX2.d((InterfaceC7329sT) obj4, null, 0, new JI((C5540lJ) obj3, (FI) obj5, (Context) obj, (C2663Zp1) obj2, null), 3);
                return c0589Fq2;
            case 5:
                ((Context) obj4).getSharedPreferences("maya_faces", 0).edit().putLong("consent_v1", System.currentTimeMillis()).apply();
                List list2 = I90.b;
                ((InterfaceC1367Nd1) obj).setValue(Boolean.TRUE);
                ((InterfaceC1367Nd1) obj2).setValue(null);
                AbstractC2988b70.a.i((C2737a70) obj5);
                ((InterfaceC0439Ef0) obj3).a();
                return c0589Fq2;
            case 6:
                C0623Fz0 c0623Fz0 = (C0623Fz0) obj4;
                AbstractC7574tR2.d((InterfaceC7329sT) obj, (InterfaceC1367Nd1) obj2, AbstractC5894mj.s("inv:", c0623Fz0.a), new C8229w4((C0204By1) obj5, c0623Fz0, (GU0) ((InterfaceC0439Ef0) obj3), null, 2));
                return c0589Fq2;
            case 7:
                ((InterfaceC1367Nd1) obj4).setValue(Boolean.FALSE);
                AbstractC7574tR2.d((InterfaceC7329sT) obj, (InterfaceC1367Nd1) obj2, "name", new Z6((C0204By1) obj5, (String) ((InterfaceC1367Nd1) obj3).getValue(), cs, 7));
                return c0589Fq2;
            case 8:
                OJ1 oj1 = new OJ1();
                oj1.f(((String) obj) + ((String) obj3));
                ((C2909ao0) obj4).getClass();
                String str6 = (String) obj5;
                if (!AbstractC2396Xa2.p(str6)) {
                    oj1.c.p("X-Maya-Key", str6);
                }
                JSONObject jSONObject2 = (JSONObject) obj2;
                if (jSONObject2 != null && (jSONObject = jSONObject2.toString()) != null) {
                    str = jSONObject;
                }
                C5744m71 c5744m71 = C2909ao0.d;
                Charset charset = GC.a;
                if (c5744m71 != null) {
                    Charset a = c5744m71.a(null);
                    if (a == null) {
                        Pattern pattern = C5744m71.d;
                        c5744m71 = AbstractC8195vw.c(c5744m71, "; charset=utf-8");
                    } else {
                        charset = a;
                    }
                }
                byte[] bytes = str.getBytes(charset);
                int length = bytes.length;
                AbstractC1013Js2.c(bytes.length, 0, length);
                oj1.d("POST", new RJ1(c5744m71, length, bytes, 0));
                return oj1.a();
            case 9:
                ((InterfaceC1367Nd1) obj5).setValue(Boolean.FALSE);
                ((InterfaceC1367Nd1) obj).setValue(null);
                C0767Hj0.w((Context) obj4, true, null, 8);
                ((InterfaceC1367Nd1) obj2).setValue(Boolean.TRUE);
                return c0589Fq2;
            case 10:
                C1080Kj1 c1080Kj1 = C1080Kj1.a;
                C1080Kj1.b((Context) obj4, "");
                ((InterfaceC1367Nd1) obj5).setValue(null);
                ((InterfaceC1367Nd1) obj).setValue(Boolean.FALSE);
                InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) obj2;
                interfaceC1367Nd13.setValue(Integer.valueOf(FU2.d(interfaceC1367Nd13) + 1));
                ((InterfaceC0439Ef0) obj3).a();
                return c0589Fq2;
            case 11:
                C9119zd a2 = ((L9) ((TG) obj4)).a();
                if (a2 != null && (str3 = a2.N) != null) {
                    str5 = AbstractC1564Pa2.s0(str3).toString();
                }
                str = str5 != null ? str5 : "";
                AS as = AbstractC2102Uf0.a;
                if (AbstractC2396Xa2.p(str)) {
                    str2 = "empty";
                } else {
                    IW1.g.getClass();
                    str2 = UU1.b(str) == null ? "key" : "not_a_key";
                }
                StringBuilder g = AbstractC8232w42.g("KEYGUIDE pasted via=button shape=", str2, " from=");
                g.append((String) obj);
                AbstractC2102Uf0.b((Context) obj3, g.toString());
                InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) obj2;
                if (str.length() == 0) {
                    interfaceC1367Nd14.setValue(Boolean.TRUE);
                } else {
                    interfaceC1367Nd14.setValue(Boolean.FALSE);
                    ((C4006fB0) obj5).a.setValue(str);
                }
                return c0589Fq2;
            case 12:
                if (((AtomicBoolean) obj4).compareAndSet(false, true)) {
                    KX2.d((InterfaceC7329sT) obj5, null, 0, new C8508xB0((C1461Ob) ((InterfaceC0439Ef0) obj3), (Context) obj, (InterfaceC1367Nd1) obj2, null), 3);
                }
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) obj3;
                if (!((Boolean) interfaceC1367Nd15.getValue()).booleanValue()) {
                    interfaceC1367Nd15.setValue(Boolean.TRUE);
                    ((InterfaceC1367Nd1) obj5).setValue(null);
                    KX2.d((InterfaceC7329sT) obj4, null, 0, new KK0((C0204By1) obj, (C3299cM1) obj2, (InterfaceC1367Nd1) obj3, (InterfaceC1367Nd1) obj5, null), 3);
                }
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                KX2.d((InterfaceC7329sT) obj4, null, 0, new RR0((C3572dS) obj3, (C7571tR) obj5, (Context) obj, null), 3);
                ((InterfaceC1367Nd1) obj2).setValue(null);
                return c0589Fq2;
            case 15:
                RL1 rl1 = (RL1) obj4;
                if (rl1 != null && (str4 = rl1.a) != null) {
                    ((C7486t52) obj3).put(str4, Boolean.TRUE);
                    KX2.d((InterfaceC7329sT) obj5, null, 0, new SS0((C7486t52) obj, str4, (C0204By1) obj2, (C7486t52) obj3, null), 3);
                }
                return c0589Fq2;
            case 16:
                L7.k((InterfaceC7329sT) obj4, (String) obj, (C5129jf1) obj5, (C5218k10) obj2, "home");
                EnumC5732m41 enumC5732m41 = (EnumC5732m41) MayaForegroundService.G5.N.getValue();
                if (enumC5732m41 == EnumC5732m41.N || enumC5732m41 == EnumC5732m41.R) {
                    ((InterfaceC0439Ef0) obj3).a();
                }
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                KX2.d((InterfaceC7329sT) obj4, null, 0, new C0076As1((C3534dI1) obj3, (C3677ds1) obj5, (Context) obj, (InterfaceC1367Nd1) obj2, null), 3);
                return c0589Fq2;
            case TYPE_SINT64_VALUE:
                KX2.d((InterfaceC7329sT) obj4, null, 0, new C1963Sw1((C0204By1) obj3, (String) obj, (InterfaceC1367Nd1) obj5, (InterfaceC1367Nd1) obj2, null), 3);
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                IW1 iw1 = (IW1) obj4;
                iw1.m().edit().putString("tavily_api_key", AbstractC1564Pa2.s0((String) ((InterfaceC1367Nd1) obj3).getValue()).toString()).apply();
                iw1.m().edit().putString("brave_api_key", AbstractC1564Pa2.s0((String) ((InterfaceC1367Nd1) obj5).getValue()).toString()).apply();
                iw1.m().edit().putString("serpapi_api_key", AbstractC1564Pa2.s0((String) ((InterfaceC1367Nd1) obj).getValue()).toString()).apply();
                ((InterfaceC1367Nd1) obj2).setValue(Boolean.TRUE);
                return c0589Fq2;
            case 20:
                C4006fB0 c4006fB0 = (C4006fB0) obj4;
                C3419cq1 c3419cq1 = c4006fB0.f;
                if (!((Boolean) c3419cq1.getValue()).booleanValue() && c4006fB0.b()) {
                    c3419cq1.setValue(Boolean.TRUE);
                    KX2.d((InterfaceC7329sT) obj5, null, 0, new SX1((Context) obj, (IW1) obj2, (C4006fB0) obj4, (C6614pb1) ((InterfaceC0439Ef0) obj3), null), 3);
                }
                return c0589Fq2;
            case 21:
                DT dt = (DT) obj4;
                ((InterfaceC1367Nd1) obj5).setValue(dt.a);
                ((InterfaceC1367Nd1) obj).setValue(Boolean.FALSE);
                KX2.d((InterfaceC7329sT) obj3, null, 0, new C2739a72((IW1) obj2, dt, null), 3);
                return c0589Fq2;
            case 22:
                ((InterfaceC1367Nd1) obj3).setValue("");
                ((InterfaceC1367Nd1) obj5).setValue(new C1727Qp1((String) obj, (String) obj4));
                ((InterfaceC1367Nd1) obj2).setValue(Boolean.TRUE);
                return c0589Fq2;
            case 23:
                Boolean bool3 = Boolean.FALSE;
                ((InterfaceC1367Nd1) obj3).setValue(bool3);
                ((InterfaceC1367Nd1) obj5).setValue(null);
                InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) obj;
                if (((Boolean) interfaceC1367Nd16.getValue()).booleanValue()) {
                    interfaceC1367Nd16.setValue(bool3);
                    ((InterfaceC1367Nd1) obj2).setValue(((C6675pq2) obj4).a(new Object[0], R.string.settings_voice_guardian_stays_off));
                }
                return c0589Fq2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                List<String> list3 = (List) obj4;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    for (String str7 : list3) {
                        ((LC2) obj3).getClass();
                        int a3 = LC2.a((MayaAccessibilityService) obj5, (String) obj, str7);
                        Integer num = (Integer) ((Map) obj2).get(str7);
                        if (a3 >= (num != null ? num.intValue() : 1)) {
                            return null;
                        }
                    }
                }
                return Boolean.TRUE;
            case 25:
                ((InterfaceC0543Ff0) obj4).l(DJ1.a((DJ1) obj3, null, AbstractC1564Pa2.s0((String) ((InterfaceC1367Nd1) obj5).getValue()).toString(), AbstractC1564Pa2.s0((String) ((InterfaceC1367Nd1) obj).getValue()).toString(), AbstractC1564Pa2.s0((String) ((InterfaceC1367Nd1) obj2).getValue()).toString(), null, 0L, null, 233));
                return c0589Fq2;
            default:
                O71 o71 = (O71) obj5;
                KX2.d((InterfaceC7329sT) obj4, null, 0, new XF2((Context) obj, o71, (InterfaceC1367Nd1) obj2, null), 3);
                ((C6986r52) obj3).remove(o71);
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1461Ob(C7450sx0 c7450sx0, InterfaceC7329sT interfaceC7329sT, String str, C5129jf1 c5129jf1, C5218k10 c5218k10) {
        super(0);
        this.O = 16;
        this.Q = c7450sx0;
        this.P = interfaceC7329sT;
        this.S = str;
        this.R = c5129jf1;
        this.T = c5218k10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1461Ob(C4006fB0 c4006fB0, AS as, Context context, IW1 iw1, C6614pb1 c6614pb1) {
        super(0);
        this.O = 20;
        this.P = c4006fB0;
        this.R = as;
        this.S = context;
        this.T = iw1;
        this.Q = c6614pb1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1461Ob(Object obj, Object obj2, AbstractC5016jD0 abstractC5016jD0, Object obj3, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = obj;
        this.R = obj2;
        this.Q = abstractC5016jD0;
        this.S = obj3;
        this.T = interfaceC1367Nd1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1461Ob(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        super(0);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
        this.S = obj4;
        this.T = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1461Ob(Object obj, Object obj2, String str, Object obj3, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.S = str;
        this.R = obj3;
        this.T = interfaceC1367Nd1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1461Ob(String str, String str2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(0);
        this.O = 22;
        this.S = str;
        this.P = str2;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
    }
}
