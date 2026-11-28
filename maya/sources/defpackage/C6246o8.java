package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.widget.Toast;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: o8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6246o8 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6246o8(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        super(0);
        this.O = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.P = obj4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x024b, code lost:
    
        if (defpackage.TX2.b(r11.P, r0.O) == false) goto L80;
     */
    @Override // defpackage.InterfaceC0439Ef0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        String str;
        InterfaceC1160Ld1 i;
        int i2 = 6;
        int i3 = 0;
        CS cs = null;
        switch (this.O) {
            case 0:
                Context context = (Context) this.Q;
                EnumC8867yc1 enumC8867yc1 = (EnumC8867yc1) this.R;
                SharedPreferences.Editor e = AbstractC8195vw.e(0, context, "maya_agentic");
                e.putString("live_voice_model", enumC8867yc1.N);
                e.apply();
                B7.d.a();
                EnumC8867yc1 enumC8867yc12 = AbstractC9117zc1.a;
                AbstractC9117zc1.a = enumC8867yc1;
                ((InterfaceC1367Nd1) this.S).setValue((EnumC8867yc1) this.R);
                ((InterfaceC0439Ef0) this.P).a();
                return C0589Fq2.a;
            case 1:
                ((DialogC4850iY) this.Q).h((InterfaceC0439Ef0) this.P, (C4097fY) this.R, (HD0) this.S);
                return C0589Fq2.a;
            case 2:
                ((InterfaceC1367Nd1) this.S).setValue(Boolean.FALSE);
                ((InterfaceC1367Nd1) this.P).setValue(Boolean.TRUE);
                C6648pk c6648pk = (C6648pk) this.R;
                AbstractC4244g8.p(c6648pk.a, "support_setup_done", true);
                AbstractC4244g8.p(c6648pk.a, "support_enabled", true);
                C5496l8.i((Context) this.Q);
                return C0589Fq2.a;
            case 3:
                KX2.d((InterfaceC7329sT) this.R, null, 0, new C4157fn((C6675pq2) this.P, (Context) this.Q, (InterfaceC1367Nd1) this.S, null), 3);
                return C0589Fq2.a;
            case 4:
                C6013nC0 c6013nC0 = AbstractC4925ir.a;
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.S;
                String str2 = (String) interfaceC1367Nd1.getValue();
                InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.R;
                ((InterfaceC1367Nd1) this.P).setValue(new C1727Qp1(str2, (String) interfaceC1367Nd12.getValue()));
                ((InterfaceC0959Jf0) this.Q).j((String) interfaceC1367Nd1.getValue(), (String) interfaceC1367Nd12.getValue());
                return C0589Fq2.a;
            case 5:
                if (((C5105jZ1) this.Q) != null) {
                    str = "";
                } else {
                    Set set = BrowserActivity.p0;
                    str = ((C8838yV0) ((J92) this.R).getValue()).a;
                }
                Set set2 = BrowserActivity.p0;
                ((InterfaceC1367Nd1) this.S).setValue(str);
                ((InterfaceC1367Nd1) this.P).setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case 6:
                ((InterfaceC1367Nd1) this.S).setValue((FI) this.Q);
                ((InterfaceC1367Nd1) this.R).setValue(Boolean.FALSE);
                ((InterfaceC1367Nd1) this.P).setValue(H30.N);
                return C0589Fq2.a;
            case 7:
                C6536pI c6536pI = (C6536pI) this.R;
                String str3 = ((C6036nI) this.P).b;
                synchronized (c6536pI) {
                    try {
                        C6286oI b = c6536pI.b();
                        List list = b.a;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            if (!TX2.b(((C6036nI) obj).b, str3)) {
                                arrayList.add(obj);
                            }
                        }
                        if (arrayList.size() != b.a.size()) {
                            c6536pI.e(C6286oI.b(b, arrayList, null, 2));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Context context2 = (Context) this.Q;
                Toast.makeText(context2, AbstractC8320wQ2.h(context2, R.string.toolsui_code_forgotten, new Object[0]), 0).show();
                AbstractC2961b03.b(((C2663Zp1) this.S).h() + 1, (C2663Zp1) this.S);
                return C0589Fq2.a;
            case 8:
                AbstractC1250Ma0.f(((JK) this.Q).d(((FI) this.R).a));
                ((InterfaceC1367Nd1) this.S).setValue(null);
                C2663Zp1 c2663Zp1 = (C2663Zp1) this.P;
                AbstractC2961b03.b(c2663Zp1.h() + 1, c2663Zp1);
                return C0589Fq2.a;
            case 9:
                List list2 = (List) ((InterfaceC1367Nd1) this.S).getValue();
                int e2 = CP0.e(UK.t(list2, 10));
                if (e2 < 16) {
                    e2 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(e2);
                for (Object obj2 : list2) {
                    C3067bR c3067bR = (C3067bR) obj2;
                    linkedHashMap.put(c3067bR.a + c3067bR.b, obj2);
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = ((C6986r52) this.R).iterator();
                while (true) {
                    C7910un0 c7910un0 = (C7910un0) it;
                    if (!c7910un0.hasNext()) {
                        ((InterfaceC0543Ff0) this.Q).l(arrayList2);
                        ((InterfaceC0439Ef0) this.P).a();
                        return C0589Fq2.a;
                    }
                    C3067bR c3067bR2 = (C3067bR) linkedHashMap.get((String) c7910un0.next());
                    C1851Ru1 c1851Ru1 = c3067bR2 != null ? new C1851Ru1(c3067bR2.a, K03.c(c3067bR2.b)) : null;
                    if (c1851Ru1 != null) {
                        arrayList2.add(c1851Ru1);
                    }
                }
            case 10:
                if (!((C7032rH0) this.Q).b()) {
                    ((C1466Oc0) this.R).b();
                }
                C2478Xv0 c2478Xv0 = (C2478Xv0) this.P;
                if (!C6263oC0.a(c2478Xv0.d, 7) && !C6263oC0.a(c2478Xv0.d, 8) && (i = ((C7111rb) this.S).i()) != null) {
                    ((C8601xY1) i).o(C0589Fq2.a);
                }
                return Boolean.TRUE;
            case 11:
                C2848aZ c2848aZ = (C2848aZ) this.R;
                c2848aZ.getClass();
                File file = (File) this.P;
                Intent addFlags = new Intent("android.intent.action.EDIT").setDataAndType(c2848aZ.j(file), C2848aZ.d(file)).addFlags(268435459);
                Context context3 = (Context) this.Q;
                if (addFlags.resolveActivity(context3.getPackageManager()) != null) {
                    try {
                        context3.startActivity(addFlags);
                    } catch (Throwable unused) {
                    }
                } else {
                    ((InterfaceC1367Nd1) this.S).setValue(file);
                    Toast.makeText(context3, AbstractC8320wQ2.h(context3, R.string.settings_safety_docs_no_editor, new Object[0]), 1).show();
                }
                return C0589Fq2.a;
            case 12:
                ((C2848aZ) this.Q).getClass();
                File file2 = (File) this.R;
                if (file2.exists()) {
                    file2.delete();
                }
                ((InterfaceC1367Nd1) this.S).setValue(null);
                AbstractC4244g8.o(1, (C2663Zp1) this.P);
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                KX2.d((InterfaceC7329sT) this.R, null, 0, new S60((Context) this.Q, (C7958uz0) this.P, (C2663Zp1) this.S, null), 3);
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                C8610xa2 c8610xa2 = (C8610xa2) this.Q;
                I90.d((KU0) ((InterfaceC0439Ef0) this.P), (InterfaceC1367Nd1) this.S, (InterfaceC1367Nd1) this.R, new C2737a70(1, TX2.b(c8610xa2.c, "boss") ? "" : c8610xa2.b, c8610xa2.c, true));
                return C0589Fq2.a;
            case 15:
                C5756mA1 c5756mA1 = (C5756mA1) this.Q;
                AbstractC7574tR2.d((InterfaceC7329sT) this.P, (InterfaceC1367Nd1) this.S, AbstractC5894mj.s("unblock:", c5756mA1.a), new Z6((C0204By1) this.R, c5756mA1, cs, i2));
                return C0589Fq2.a;
            case 16:
                OJ1 oj1 = new OJ1();
                oj1.f(((String) this.R) + ((String) this.P));
                ((C2909ao0) this.Q).getClass();
                String str4 = (String) this.S;
                if (!AbstractC2396Xa2.p(str4)) {
                    oj1.c.p("X-Maya-Key", str4);
                }
                oj1.b();
                return oj1.a();
            case TYPE_SINT32_VALUE:
                InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) this.S;
                String obj3 = AbstractC1564Pa2.s0((String) interfaceC1367Nd13.getValue()).toString();
                InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) this.P;
                Uri uri = (Uri) interfaceC1367Nd14.getValue();
                if (uri != null) {
                    ((InterfaceC0959Jf0) this.Q).j(uri, obj3);
                } else if (obj3.length() > 0) {
                    ((InterfaceC0543Ff0) this.R).l(obj3);
                }
                interfaceC1367Nd13.setValue("");
                interfaceC1367Nd14.setValue(null);
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                EnumC2254Vr0 enumC2254Vr0 = EnumC2254Vr0.N;
                C2150Ur0 c2150Ur0 = (C2150Ur0) this.R;
                if (c2150Ur0.a == enumC2254Vr0) {
                    SharedPreferences.Editor edit = ((Context) this.Q).getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
                    edit.putString("voice", "hunter_local");
                    edit.apply();
                    B7.d.a();
                    ((InterfaceC0439Ef0) this.P).a();
                } else if (c2150Ur0.c == 9) {
                    ((InterfaceC1367Nd1) this.S).setValue(Boolean.TRUE);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C1080Kj1 c1080Kj1 = C1080Kj1.a;
                GA1.a.a(this.Q);
                InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) ((InterfaceC1367Nd1) this.S).getValue();
                if (interfaceC1974Sz0 != null) {
                    interfaceC1974Sz0.g(null);
                }
                ((InterfaceC1367Nd1) this.R).setValue(Boolean.FALSE);
                ((InterfaceC1367Nd1) this.P).setValue(new C2327Wj1("cancelled", null));
                return C0589Fq2.a;
            case 20:
                C2945ax0 c2945ax0 = (C2945ax0) this.R;
                if (TX2.b(this.Q, c2945ax0.N)) {
                    break;
                }
                Object obj4 = this.Q;
                c2945ax0.N = obj4;
                Object obj5 = this.P;
                c2945ax0.O = obj5;
                c2945ax0.R = new C4884ig2((C2690Zw0) this.S, c2945ax0.P, obj4, obj5, null);
                c2945ax0.V.b.setValue(Boolean.TRUE);
                c2945ax0.S = false;
                c2945ax0.T = true;
                return C0589Fq2.a;
            case 21:
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                String jSONObject = ((JSONObject) this.R).toString();
                Context context4 = (Context) this.Q;
                Intent putExtra = new Intent(context4, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.SHARED_AUDIO").putExtra("extra_audio_items", jSONObject).putExtra("extra_text", (String) this.P);
                String str5 = (String) this.S;
                if (str5 == null) {
                    str5 = "";
                }
                C3160bo0.E(context4, putExtra.putExtra("extra_source_pkg", str5));
                return C0589Fq2.a;
            case 22:
                InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) this.S;
                Double j = AbstractC2188Va2.j((String) interfaceC1367Nd15.getValue());
                if (j != null) {
                    InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) this.R;
                    Double j2 = AbstractC2188Va2.j((String) interfaceC1367Nd16.getValue());
                    if (j2 != null) {
                        InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) this.P;
                        ((InterfaceC1063Kf0) this.Q).i(AbstractC1564Pa2.s0((String) interfaceC1367Nd17.getValue()).toString(), j, j2);
                        interfaceC1367Nd17.setValue("");
                        interfaceC1367Nd15.setValue("");
                        interfaceC1367Nd16.setValue("");
                    }
                }
                return C0589Fq2.a;
            case 23:
                C8683xt c8683xt = (C8683xt) this.Q;
                for (Object obj6 : (List) this.R) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        TK.s();
                        throw null;
                    }
                    String str6 = (String) ((C1727Qp1) obj6).N;
                    String str7 = (String) ((InterfaceC1367Nd1) ((List) this.S).get(i3)).getValue();
                    OX2 b2 = PX2.b(c8683xt, str6, str7, AbstractC2396Xa2.p(str7) ? 3 : 1);
                    C7183rt c7183rt = b2 instanceof C7183rt ? (C7183rt) b2 : null;
                    if (c7183rt != null) {
                        c8683xt = c7183rt.a;
                    }
                    i3 = i4;
                }
                ((InterfaceC0543Ff0) this.P).l(c8683xt);
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                List<C8720y12> list3 = (List) this.R;
                ArrayList arrayList3 = new ArrayList(UK.t(list3, 10));
                for (C8720y12 c8720y12 : list3) {
                    Integer valueOf = Integer.valueOf(c8720y12.b);
                    int i5 = c8720y12.b;
                    Boolean bool = (Boolean) ((C7486t52) this.P).get(Integer.valueOf(i5));
                    Boolean valueOf2 = Boolean.valueOf(bool != null ? bool.booleanValue() : c8720y12.g);
                    String str8 = (String) ((C7486t52) this.S).get(Integer.valueOf(i5));
                    if (str8 == null) {
                        str8 = c8720y12.d;
                    }
                    arrayList3.add(new C7420sp2(valueOf, valueOf2, str8));
                }
                ((InterfaceC0543Ff0) this.Q).l(arrayList3);
                return C0589Fq2.a;
            case 25:
                ((InterfaceC1367Nd1) this.S).setValue(null);
                ((InterfaceC1367Nd1) this.R).setValue(null);
                ((InterfaceC1367Nd1) this.P).setValue((C8970z12) this.Q);
                return C0589Fq2.a;
            case 26:
                KX2.d((InterfaceC7329sT) this.R, null, 0, new E31((C2723a32) this.P, (C8970z12) this.S, (Context) this.Q, null), 3);
                return C0589Fq2.a;
            case 27:
                CM1 cm1 = (CM1) this.Q;
                long j3 = ((R31) this.R).a;
                synchronized (cm1.b) {
                    List d = cm1.d();
                    if (YK.y(d, new C0938Ja(14, j3))) {
                        cm1.e(d);
                    }
                }
                YK.y((C6986r52) this.P, new V31((R31) this.R, 0));
                ((InterfaceC1367Nd1) this.S).setValue(null);
                return C0589Fq2.a;
            case 28:
                return new C0031Ah0((String) this.Q, ((C3233c6) this.R).i, (String) this.P, (String) this.S);
            default:
                IY1 iy1 = (IY1) this.Q;
                JY1 jy1 = (JY1) ((C3419cq1) iy1.c.g).getValue();
                JY1 jy12 = JY1.O;
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.R;
                if (jy1 == jy12) {
                    if (iy1.c.f().a.containsKey(JY1.P)) {
                        KX2.d(interfaceC7329sT, null, 0, new C2395Xa1((C1569Pc) this.S, null), 3);
                        KX2.d(interfaceC7329sT, null, 0, new C2499Ya1(iy1, null), 3);
                        return C0589Fq2.a;
                    }
                }
                KX2.d(interfaceC7329sT, null, 0, new C2603Za1(iy1, null), 3).V(new C7741u7((InterfaceC0439Ef0) this.P, i2));
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6246o8(AS as, C2723a32 c2723a32, C8970z12 c8970z12, Context context) {
        super(0);
        this.O = 26;
        this.R = as;
        this.P = c2723a32;
        this.S = c8970z12;
        this.Q = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6246o8(DialogC4850iY dialogC4850iY, InterfaceC0439Ef0 interfaceC0439Ef0, C4097fY c4097fY, HD0 hd0) {
        super(0);
        this.O = 1;
        this.Q = dialogC4850iY;
        this.P = interfaceC0439Ef0;
        this.R = c4097fY;
        this.S = hd0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6246o8(InterfaceC1367Nd1 interfaceC1367Nd1, C6648pk c6648pk, Context context, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(0);
        this.O = 2;
        this.S = interfaceC1367Nd1;
        this.R = c6648pk;
        this.Q = context;
        this.P = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6246o8(C8610xa2 c8610xa2, KU0 ku0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(0);
        this.O = 14;
        this.Q = c8610xa2;
        this.P = ku0;
        this.S = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6246o8(Object obj, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, int i) {
        super(0);
        this.O = i;
        this.Q = obj;
        this.S = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.P = interfaceC1367Nd13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6246o8(Object obj, Context context, Object obj2, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.R = obj;
        this.Q = context;
        this.P = obj2;
        this.S = interfaceC1367Nd1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6246o8(Object obj, Object obj2, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.R = obj;
        this.P = obj2;
        this.Q = context;
        this.S = interfaceC1367Nd1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6246o8(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(0);
        this.O = i;
        this.Q = obj;
        this.R = obj2;
        this.P = obj3;
        this.S = obj4;
    }
}
