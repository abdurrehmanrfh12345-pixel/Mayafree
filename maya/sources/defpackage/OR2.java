package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class OR2 {
    public static volatile boolean a = true;
    public static C1854Rv0 b;

    public static final void a(GU0 gu0, GU0 gu02, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0439Ef0 interfaceC0439Ef03, InterfaceC0439Ef0 interfaceC0439Ef04, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC0439Ef0 interfaceC0439Ef05, TO to, int i) {
        int i2;
        int i3;
        CS cs;
        to.d0(-1275418129);
        int i4 = (i & 14) == 0 ? (to.i(gu0) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i4 |= to.i(gu02) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i4 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i4 |= to.i(interfaceC0439Ef02) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i4 |= to.i(interfaceC0439Ef03) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i4 |= to.i(interfaceC0439Ef04) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i4 |= to.i(interfaceC0543Ff0) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i4 |= to.i(interfaceC0543Ff02) ? 8388608 : 4194304;
        }
        if ((234881024 & i) == 0) {
            i4 |= to.i(interfaceC0439Ef05) ? 67108864 : 33554432;
        }
        if ((i4 & 191739611) == 38347922 && to.F()) {
            to.V();
        } else {
            C0204By1 k = YS2.k(to);
            C0767Hj0.V.o(6, to);
            AbstractC6793qJ2.e(to, new C0859Ig0(k, null), C0589Fq2.a);
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(k.c, to);
            InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(k.e, to);
            InterfaceC1367Nd1 d3 = AbstractC6571pQ2.d(k.g, to);
            List list = ((C0308Cy1) d2.getValue()).c;
            if ((list instanceof Collection) && list.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = list.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if ((!((C5879mf0) it.next()).c) && (i2 = i2 + 1) < 0) {
                        TK.r();
                        throw null;
                    }
                }
            }
            List<C0623Fz0> list2 = (List) d3.getValue();
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i3 = 0;
            } else {
                i3 = 0;
                for (C0623Fz0 c0623Fz0 : list2) {
                    if (!c0623Fz0.c && !c0623Fz0.f.O && (i3 = i3 + 1) < 0) {
                        TK.r();
                        throw null;
                    }
                }
            }
            int i5 = i2 + i3;
            Iterator it2 = ((C0308Cy1) d2.getValue()).e.values().iterator();
            int i6 = 0;
            while (it2.hasNext()) {
                i6 += ((MY) it2.next()).c;
            }
            int i7 = i5 + i6;
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C3309cP.s0, to, 3080, 6);
            to.b0(-147607909);
            Object Q = to.Q();
            if (Q == OO.a) {
                cs = null;
                Q = AbstractC6217o03.g(null, C7562tO2.d0);
                to.l0(Q);
            } else {
                cs = null;
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q;
            to.r(false);
            boolean z = ((C2379Ww1) d.getValue()).a == 6;
            AbstractC6793qJ2.e(to, new C0963Jg0(z, k, interfaceC1367Nd12, cs), Boolean.valueOf(z));
            AbstractC8082vT2.e(null, false, null, AbstractC1416Np2.o(801034417, to, new C1171Lg0(z, i7, gu02, interfaceC0439Ef05, interfaceC0439Ef04, TK.m("ludo", "chess", "snakes", "carrom"), interfaceC1367Nd1, interfaceC0543Ff0, gu0, interfaceC0439Ef0, interfaceC0439Ef02, interfaceC0439Ef03, interfaceC0543Ff02, d2, d, k, interfaceC1367Nd12)), to, 3072, 7);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0755Hg0(gu0, gu02, interfaceC0439Ef0, interfaceC0439Ef02, interfaceC0439Ef03, interfaceC0439Ef04, interfaceC0543Ff0, interfaceC0543Ff02, interfaceC0439Ef05, i);
        }
    }

    public static final void b(int i, TO to) {
        String str;
        String obj;
        to.d0(-1898680912);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context applicationContext = ((Context) to.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            M92 m92 = AbstractC1331Mu1.a;
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(m92, to);
            String str2 = (String) d.getValue();
            to.b0(1713119278);
            C0767Hj0 c0767Hj0 = OO.a;
            if (str2 == null) {
                to.b0(1713119681);
                Object Q = to.Q();
                if (Q == c0767Hj0) {
                    String str3 = (String) m92.getValue();
                    if (str3 == null) {
                        str3 = AbstractC8195vw.g(applicationContext, "maya_face_photos", 0, "person", null);
                    }
                    Q = str3;
                    to.l0(Q);
                }
                str2 = (String) Q;
                to.r(false);
            }
            String str4 = str2;
            to.r(false);
            M92 m922 = AbstractC1331Mu1.b;
            InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(m922, to);
            to.b0(1713127409);
            if (((String) d.getValue()) != null) {
                str = (String) d2.getValue();
            } else {
                to.b0(1713128742);
                Object Q2 = to.Q();
                if (Q2 == c0767Hj0) {
                    String str5 = (String) m922.getValue();
                    if (str5 == null) {
                        str5 = AbstractC8195vw.g(applicationContext, "maya_face_photos", 0, "album", null);
                    }
                    Q2 = str5;
                    to.l0(Q2);
                }
                to.r(false);
                str = (String) Q2;
            }
            to.r(false);
            InterfaceC1367Nd1 d3 = AbstractC6571pQ2.d(C6383og0.c, to);
            InterfaceC1367Nd1 d4 = AbstractC6571pQ2.d(C9120zd0.c, to);
            to.b0(1713135991);
            Object Q3 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q3 == c0767Hj0) {
                Q3 = AbstractC6217o03.g("", c7562tO2);
                to.l0(Q3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q3;
            Object k = AbstractC2628Zg2.k(1713137510, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(1713139609, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC5717m03.i(0);
                to.l0(k2);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) k2;
            Object k3 = AbstractC2628Zg2.k(1713141330, to, false);
            if (k3 == c0767Hj0) {
                int i2 = Build.VERSION.SDK_INT;
                boolean z = true;
                if (i2 < 34 ? i2 < 33 ? RQ2.b(applicationContext, "android.permission.READ_EXTERNAL_STORAGE") != 0 : RQ2.b(applicationContext, "android.permission.READ_MEDIA_IMAGES") != 0 : RQ2.b(applicationContext, "android.permission.READ_MEDIA_IMAGES") != 0 && RQ2.b(applicationContext, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0) {
                    z = false;
                }
                k3 = AbstractC6454oy.c(z, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k3;
            to.r(false);
            C6315oP0 r = AbstractC2819aR2.r(new H2(5), new I3(18, interfaceC1367Nd13, applicationContext), to, 8);
            String obj2 = ((InterfaceC5633lg0) d3.getValue()) instanceof C5383kg0 ? "running" : ((InterfaceC5633lg0) d3.getValue()).toString();
            InterfaceC8370wd0 interfaceC8370wd0 = (InterfaceC8370wd0) d4.getValue();
            C8120vd0 c8120vd0 = interfaceC8370wd0 instanceof C8120vd0 ? (C8120vd0) interfaceC8370wd0 : null;
            if (c8120vd0 == null || (obj = AbstractC4244g8.j("running/", c8120vd0.e / 25)) == null) {
                obj = ((InterfaceC8370wd0) d4.getValue()).toString();
            }
            Boolean bool = (Boolean) interfaceC1367Nd13.getValue();
            bool.getClass();
            AbstractC6793qJ2.h(new Object[]{str4, str, obj2, obj, bool}, new C1539Ou1(null, interfaceC1367Nd12, interfaceC1367Nd1, interfaceC1367Nd13, c2663Zp1, applicationContext, str4, str), to);
            List list = (List) interfaceC1367Nd12.getValue();
            C2326Wj0 c2326Wj0 = new C2326Wj0(3);
            FillElement fillElement = d.c;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            ZK zk = new ZK(C1589Ph.c().f);
            c1589Ph.a();
            InterfaceC0216Cb1 a2 = a.a(fillElement, UG.g0(TK.m(zk, new ZK(C1589Ph.c().s)), 0.0f, 0.0f, 14), null, 6);
            float f = 12;
            C9169zp1 c9169zp1 = new C9169zp1(f, f, f, f);
            float f2 = 6;
            UY2.a(c2326Wj0, a2, null, c9169zp1, false, AbstractC3385ci.g(f2), AbstractC3385ci.g(f2), null, false, new C5997n80(r, interfaceC1367Nd1, d4, interfaceC1367Nd13, d3, c2663Zp1, applicationContext, str4, str, list), to, 1772544);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8993z71(i, 6);
        }
    }

    public static final void c(long j, TO to, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        to.d0(584967702);
        if ((i & 14) == 0) {
            i2 = (to.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
            i3 = i;
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(-1766024374);
            boolean z3 = (i2 & 14) == 4;
            Object Q = to.Q();
            if (z3 || Q == OO.a) {
                Q = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j);
                to.l0(Q);
            }
            Uri uri = (Uri) Q;
            to.r(false);
            InterfaceC1367Nd1 j2 = AbstractC6217o03.j(null, Long.valueOf(j), new C1747Qu1(context, uri, j, null), to, ((i2 << 3) & 112) | 518);
            InterfaceC0216Cb1 f = LZ2.f(androidx.compose.foundation.layout.a.e(C9113zb1.b, 1.0f), AbstractC6304oM1.b(10));
            C1589Ph.a.a();
            InterfaceC0216Cb1 e = a.e(a.b(f, C1589Ph.c().i, PO2.a), false, null, null, new C5982n41(18, context, uri), 7);
            I61 e2 = AbstractC5426kr.e(C7363sb1.O, false);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, e);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, e2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C4109fb c4109fb = (C4109fb) j2.getValue();
            to.b0(-691259278);
            if (c4109fb == null) {
                z = false;
                i3 = i;
                z2 = true;
            } else {
                z = false;
                z2 = true;
                i3 = i;
                AbstractC4088fV2.b(c4109fb, null, d.c, JR.a, to, 25016, 232);
            }
            to.r(z);
            to.r(z2);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new KC(j, i3, 5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0089 A[Catch: Exception -> 0x00cc, TryCatch #0 {Exception -> 0x00cc, blocks: (B:7:0x0018, B:9:0x0025, B:10:0x002a, B:12:0x0032, B:13:0x0037, B:14:0x005c, B:16:0x0060, B:18:0x006a, B:22:0x007a, B:24:0x0089, B:31:0x008e, B:32:0x00a1, B:34:0x00a7, B:36:0x00ba), top: B:6:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0142Bj d(Context context) {
        C0038Aj c0038Aj;
        String str = null;
        String g = AbstractC8195vw.g(context, "maya_agentic", 0, "auto_free_pick", null);
        if (g == null) {
            g = "";
        }
        if (AbstractC2396Xa2.p(g)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(g);
            JSONArray optJSONArray = jSONObject.optJSONArray("candidates");
            if (optJSONArray == null) {
                optJSONArray = new JSONArray();
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("failed");
            if (optJSONObject == null) {
                optJSONObject = new JSONObject();
            }
            String optString = jSONObject.optString("model");
            long optLong = jSONObject.optLong("proved", 0L);
            boolean optBoolean = jSONObject.optBoolean("vision", false);
            C9204zy0 v = BU2.v(0, optJSONArray.length());
            ArrayList arrayList = new ArrayList();
            C8954yy0 it = v.iterator();
            while (it.P) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(it.a());
                if (optJSONObject2 != null) {
                    String optString2 = optJSONObject2.optString("id");
                    if (optString2.length() <= 0) {
                        optString2 = str;
                    }
                    if (optString2 != null) {
                        c0038Aj = new C0038Aj(optString2, optJSONObject2.optBoolean("v", false));
                        if (c0038Aj == null) {
                            arrayList.add(c0038Aj);
                        }
                        str = null;
                    }
                }
                c0038Aj = null;
                if (c0038Aj == null) {
                }
                str = null;
            }
            VT1 d = XT1.d(optJSONObject.keys());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = ((C8817yQ) d).iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                linkedHashMap.put(next, Long.valueOf(optJSONObject.optLong((String) next, 0L)));
            }
            return new C0142Bj(optString, optLong, optBoolean, arrayList, linkedHashMap, jSONObject.optLong("checked", 0L));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0075, code lost:
    
        if (r4 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x003e, code lost:
    
        if (r4 == null) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3233c6 e(Context context) {
        String str;
        int i;
        EnumC0135Bh0 enumC0135Bh0;
        int i2;
        EnumC7174rq2 enumC7174rq2;
        String str2;
        int length;
        int i3;
        int i4;
        int i5;
        String obj;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_agentic", 0);
        C3233c6 c3233c6 = new C3233c6();
        EnumC8867yc1 enumC8867yc1 = AbstractC9117zc1.a;
        C2566Yr0 c2566Yr0 = EnumC8867yc1.Q;
        String string = sharedPreferences.getString("live_voice_model", null);
        c2566Yr0.getClass();
        AbstractC9117zc1.a = C2566Yr0.x(string);
        a = true;
        boolean z = sharedPreferences.getBoolean("enabled", false);
        String string2 = sharedPreferences.getString("llm_base_url", null);
        if (string2 != null) {
            if (!(!AbstractC2396Xa2.p(string2))) {
                string2 = null;
            }
        }
        string2 = "maya-plan://agentic";
        String str3 = string2;
        if (sharedPreferences.contains("llm_model")) {
            String string3 = sharedPreferences.getString("llm_model", null);
            if (string3 == null) {
                string3 = "";
            }
            str = AbstractC1564Pa2.s0(string3).toString();
        } else {
            str = "deepseek-flash";
        }
        String str4 = str;
        String string4 = sharedPreferences.getString("stt", null);
        if (string4 != null) {
            if (!C3233c6.o.contains(string4)) {
                string4 = null;
            }
        }
        string4 = "auto";
        String str5 = string4;
        boolean z2 = sharedPreferences.getBoolean("llm_think", false);
        boolean z3 = sharedPreferences.getBoolean("llm_vision", false);
        String string5 = sharedPreferences.getString("voice", null);
        int[] D = AbstractC8195vw.D(6);
        int length2 = D.length;
        int i6 = 0;
        while (true) {
            if (i6 >= length2) {
                i = 0;
                break;
            }
            i = D[i6];
            if (AbstractC4244g8.a(i).equals(string5)) {
                break;
            }
            i6++;
        }
        if (i == 0) {
            i = 1;
        }
        String a2 = AbstractC4244g8.a(i);
        EnumC0135Bh0 enumC0135Bh02 = EnumC0135Bh0.Q;
        String string6 = sharedPreferences.getString("gemini_tts_model", null);
        EnumC0135Bh0[] values = EnumC0135Bh0.values();
        int length3 = values.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length3) {
                enumC0135Bh0 = null;
                break;
            }
            enumC0135Bh0 = values[i7];
            if (TX2.b(enumC0135Bh0.N, string6) && enumC0135Bh0.O) {
                break;
            }
            i7++;
        }
        if (enumC0135Bh0 == null) {
            enumC0135Bh0 = EnumC0135Bh0.Q;
        }
        String str6 = enumC0135Bh0.N;
        String string7 = sharedPreferences.getString("openrouter_tts_model", null);
        int[] D2 = AbstractC8195vw.D(2);
        int length4 = D2.length;
        int i8 = 0;
        while (true) {
            if (i8 >= length4) {
                i2 = 0;
                break;
            }
            i2 = D2[i8];
            if (AbstractC1815Rl1.a(i2).equals(string7)) {
                break;
            }
            i8++;
        }
        if (i2 == 0) {
            i2 = AbstractC1815Rl1.a;
        }
        String a3 = AbstractC1815Rl1.a(i2);
        String string8 = sharedPreferences.getString("ultra_voice", null);
        EnumC7174rq2[] values2 = EnumC7174rq2.values();
        int length5 = values2.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length5) {
                enumC7174rq2 = null;
                break;
            }
            enumC7174rq2 = values2[i9];
            if (TX2.b(enumC7174rq2.N, string8)) {
                break;
            }
            i9++;
        }
        if (enumC7174rq2 == null) {
            enumC7174rq2 = EnumC7174rq2.CUTE;
        }
        String str7 = enumC7174rq2.N;
        String string9 = sharedPreferences.getString("openrouter_stt_model", null);
        if (string9 != null && (obj = AbstractC1564Pa2.s0(string9).toString()) != null) {
            if (obj.length() <= 0) {
                obj = null;
            }
            if (obj != null) {
                str2 = obj;
                String string10 = sharedPreferences.getString("llm_routing", null);
                int[] D3 = AbstractC8195vw.D(2);
                length = D3.length;
                i3 = 0;
                while (true) {
                    if (i3 < length) {
                        i4 = 1;
                        i5 = 0;
                        break;
                    }
                    int i10 = D3[i3];
                    if (YK1.a(i10).equals(string10)) {
                        i5 = i10;
                        i4 = 1;
                        break;
                    }
                    i3++;
                }
                if (i5 == 0) {
                    i5 = i4;
                }
                return new C3233c6(z, str3, str4, str5, z2, z3, "", a2, str6, a3, str7, str2, YK1.a(i5), true);
            }
        }
        str2 = c3233c6.l;
        String string102 = sharedPreferences.getString("llm_routing", null);
        int[] D32 = AbstractC8195vw.D(2);
        length = D32.length;
        i3 = 0;
        while (true) {
            if (i3 < length) {
            }
            i3++;
        }
        if (i5 == 0) {
        }
        return new C3233c6(z, str3, str4, str5, z2, z3, "", a2, str6, a3, str7, str2, YK1.a(i5), true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
    
        if (r4 == null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean f(Context context) {
        String str;
        String g = AbstractC8195vw.g(context, "maya_agentic", 0, "llm_base_url", null);
        if (g != null) {
            str = AbstractC2396Xa2.p(g) ^ true ? g : null;
        }
        new C3233c6();
        str = "maya-plan://agentic";
        return TX2.b(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str).toString(), '/'), "maya-plan://agentic");
    }

    public static C3443cw1 g(Context context) {
        int i;
        Long l;
        boolean z = false;
        String g = AbstractC8195vw.g(context, "maya_agentic", 0, "plan_seen", null);
        if (g == null) {
            g = "";
        }
        List d0 = AbstractC1564Pa2.d0(AbstractC1564Pa2.s0(g).toString(), new char[]{':'}, 0, 6);
        if (d0.size() != 3) {
            return null;
        }
        int[] D = AbstractC8195vw.D(3);
        int length = D.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i = 0;
                break;
            }
            i = D[i2];
            if (AbstractC1815Rl1.d(i).equals(d0.get(0))) {
                break;
            }
            i2++;
        }
        if (i == 0 || (l = AbstractC2292Wa2.l((String) d0.get(1))) == null) {
            return null;
        }
        if (l.longValue() < 0) {
            l = null;
        }
        if (l == null) {
            return null;
        }
        long longValue = l.longValue();
        String str = (String) d0.get(2);
        if (TX2.b(str, "1")) {
            z = true;
        } else if (!TX2.b(str, "0")) {
            return null;
        }
        return new C3443cw1(i, longValue, z);
    }

    public static final int h(EnumC4381gg0 enumC4381gg0) {
        int ordinal = enumC4381gg0.ordinal();
        if (ordinal == 0) {
            return R.string.settings_safety_photos_fail_permission;
        }
        if (ordinal == 1) {
            return R.string.settings_safety_photos_fail_model;
        }
        if (ordinal == 2) {
            return R.string.settings_safety_photos_fail_no_faces;
        }
        if (ordinal == 3) {
            return R.string.settings_safety_photos_fail_battery;
        }
        if (ordinal == 4) {
            return R.string.settings_safety_photos_fail_cancelled;
        }
        throw new RuntimeException();
    }

    public static void i(Context context, C3443cw1 c3443cw1) {
        String str;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_agentic", 0);
        if (c3443cw1 != null) {
            StringBuilder i = AbstractC1815Rl1.i(AbstractC1815Rl1.d(c3443cw1.a), ":");
            i.append(c3443cw1.b);
            i.append(":");
            i.append(c3443cw1.c ? 1 : 0);
            str = i.toString();
        } else {
            str = null;
        }
        if (TX2.b(sharedPreferences.getString("plan_seen", null), str)) {
            return;
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        if (str == null) {
            edit.remove("plan_seen");
        } else {
            edit.putString("plan_seen", str);
        }
        edit.apply();
    }
}
