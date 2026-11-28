package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import com.getmaya.android.R;
import java.io.File;
import java.security.KeyStore;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: Ig, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0858Ig extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ Context R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0858Ig(C2313Wg c2313Wg, InterfaceC0439Ef0 interfaceC0439Ef0, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, String str, String str2, String str3) {
        super(1);
        this.O = 1;
        this.S = c2313Wg;
        this.T = interfaceC0439Ef0;
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.R = context;
        this.U = str;
        this.V = str2;
        this.W = str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0110  */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        Object obj2;
        String j;
        Object rk1;
        String str;
        int i = 4;
        Context context = this.R;
        int i2 = 3;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj3 = this.U;
        Object obj4 = this.P;
        Object obj5 = this.W;
        Object obj6 = this.T;
        Object obj7 = this.S;
        Object obj8 = this.V;
        switch (this.O) {
            case 0:
                int ordinal = ((EnumC5112jb0) obj).ordinal();
                if (ordinal != 0) {
                    InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) obj5;
                    if (ordinal == 2) {
                        interfaceC1367Nd12.setValue(AbstractC8320wQ2.h(context, R.string.settings_safety_applock_finger_lockout, new Object[0]));
                    } else if (ordinal == 3) {
                        ((InterfaceC1367Nd1) obj8).setValue(Boolean.TRUE);
                        interfaceC1367Nd12.setValue(AbstractC8320wQ2.h(context, R.string.settings_safety_applock_finger_new, new Object[0]));
                    } else if (ordinal == 4) {
                        interfaceC1367Nd12.setValue(AbstractC8320wQ2.h(context, R.string.settings_safety_applock_finger_unavailable, new Object[0]));
                    }
                } else {
                    FT2.h((InterfaceC0259Cm0) obj6, (AS) ((InterfaceC7329sT) obj4), (InterfaceC0543Ff0) obj3, this.Q, (Context) obj7, (InterfaceC1367Nd1) obj8, "finger");
                }
                return c0589Fq2;
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                interfaceC1367Nd1.setValue(null);
                if (booleanValue) {
                    KX2.d((InterfaceC7329sT) obj4, null, 0, new C7635th(this.R, (String) obj3, (String) obj8, (String) obj5, this.Q, (C2313Wg) obj7, (InterfaceC0439Ef0) obj6, null), 3);
                } else {
                    AbstractC4244g8.p(((C2313Wg) obj7).a, "fingerprint", false);
                    try {
                        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                        keyStore.load(null);
                        keyStore.deleteEntry("maya_applock_finger_v1");
                    } catch (Throwable unused) {
                    }
                    ((InterfaceC0439Ef0) obj6).a();
                }
                return c0589Fq2;
            case 2:
                Uri uri = (Uri) obj;
                if (uri != null && ((Integer) interfaceC1367Nd1.getValue()) == null) {
                    interfaceC1367Nd1.setValue(Integer.valueOf(R.string.settings_safety_backup_restoring));
                    InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) obj4;
                    KX2.d(interfaceC7329sT, null, 0, new C1717Qn(this.R, uri, this.Q, (InterfaceC1367Nd1) obj8, (InterfaceC1367Nd1) obj5, (AS) interfaceC7329sT, (InterfaceC1367Nd1) obj7, (InterfaceC1367Nd1) obj6, (InterfaceC1367Nd1) obj3, null), 3);
                }
                return c0589Fq2;
            case 3:
                L03.n((AS) ((InterfaceC7329sT) obj4), (InterfaceC1367Nd1) obj5, (InterfaceC1367Nd1) obj3, new C8229w4((C2723a32) obj7, (C6100nY) obj6, (String) obj, null, 5), new SC(i2, interfaceC1367Nd1, (InterfaceC1367Nd1) obj8, context));
                return c0589Fq2;
            case 4:
                L03.n((AS) ((InterfaceC7329sT) obj4), (InterfaceC1367Nd1) obj5, (InterfaceC1367Nd1) obj3, new C8229w4((C2723a32) obj7, (C8970z12) obj6, (String) obj, null, 6), new SC(i, interfaceC1367Nd1, (InterfaceC1367Nd1) obj8, context));
                return c0589Fq2;
            case 5:
                Iterator it = ((List) obj).iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj2 = it.next();
                        C3910eo c3910eo = (C3910eo) obj2;
                        if (c3910eo.a.k() != 7 && c3910eo.a.j() == null) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                C3910eo c3910eo2 = (C3910eo) obj2;
                if (c3910eo2 != null && (j = c3910eo2.a.j()) != null) {
                    InterfaceC1367Nd1 interfaceC1367Nd13 = this.Q;
                    if (!((Boolean) interfaceC1367Nd13.getValue()).booleanValue() && !AbstractC2396Xa2.p(j)) {
                        try {
                            rk1 = new JSONObject(j);
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (rk1 instanceof RK1) {
                            rk1 = null;
                        }
                        JSONObject jSONObject = (JSONObject) rk1;
                        if (jSONObject != null && jSONObject.optInt("maya_link", 0) == 1) {
                            String k = AbstractC8195vw.k("server", jSONObject);
                            String k2 = AbstractC8195vw.k("code", jSONObject);
                            Boolean bool = Boolean.TRUE;
                            interfaceC1367Nd13.setValue(bool);
                            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) obj8;
                            interfaceC1367Nd14.setValue(bool);
                            Context context2 = this.R;
                            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) obj5;
                            interfaceC1367Nd15.setValue(AbstractC8320wQ2.h(context2, R.string.toolsui_pc_linking, new Object[0]));
                            KX2.d((InterfaceC7329sT) obj4, null, 0, new C4019fE1((C4971j2) obj7, k, k2, context2, (C8584xU0) ((InterfaceC0439Ef0) obj6), interfaceC1367Nd14, interfaceC1367Nd15, (InterfaceC1367Nd1) obj3, interfaceC1367Nd13, null), 3);
                        }
                    }
                }
                return c0589Fq2;
            case 6:
                List list = (List) obj;
                List list2 = (List) interfaceC1367Nd1.getValue();
                String c = AbstractC8312wO2.c(list);
                InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) obj8;
                InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) obj5;
                if (c != null) {
                    AbstractC7102rY2.c(interfaceC1367Nd16, interfaceC1367Nd17, c, EnumC2685Zv.O);
                } else if (list2 == null) {
                    interfaceC1367Nd1.setValue(list);
                    AbstractC7102rY2.c(interfaceC1367Nd16, interfaceC1367Nd17, AbstractC8320wQ2.h(context, R.string.settings_safety_screenlock_note_confirm, new Object[0]), EnumC2685Zv.N);
                } else {
                    boolean equals = list2.equals(list);
                    EnumC2685Zv enumC2685Zv = EnumC2685Zv.P;
                    if (equals) {
                        C0900Iq1 c0900Iq1 = C0900Iq1.a;
                        String c2 = AbstractC8312wO2.c(list);
                        if (c2 == null) {
                            SharedPreferences r = c0900Iq1.r(context);
                            if (r == null) {
                                c2 = "This phone can't store the credential securely (its keystore isn't working), so the feature is off. Keeping a pattern or PIN unencrypted is not a trade worth making.";
                            } else {
                                r.edit().putString("pattern", SK.R(list, "-", null, null, C0892Io1.Y, 30)).putInt("fails", 0).apply();
                                C0900Iq1.t(context, true);
                                File file = W5.a;
                                AbstractC8195vw.u("PATTERN saved (", list.size(), " dots)");
                                str = null;
                                if (str == null) {
                                    AbstractC7102rY2.c(interfaceC1367Nd16, interfaceC1367Nd17, str, enumC2685Zv);
                                } else {
                                    ((InterfaceC1367Nd1) obj7).setValue(list);
                                    interfaceC1367Nd1.setValue(null);
                                    ((InterfaceC1367Nd1) obj6).setValue(Boolean.FALSE);
                                    ((InterfaceC1367Nd1) obj4).setValue(null);
                                    AbstractC7102rY2.c(interfaceC1367Nd16, interfaceC1367Nd17, AbstractC8320wQ2.h(context, R.string.settings_safety_screenlock_note_pattern_saved, new Object[0]), EnumC2685Zv.N);
                                }
                            }
                        }
                        str = c2;
                        if (str == null) {
                        }
                    } else {
                        interfaceC1367Nd1.setValue(null);
                        AbstractC7102rY2.c(interfaceC1367Nd16, interfaceC1367Nd17, AbstractC8320wQ2.h(context, R.string.settings_safety_screenlock_note_mismatch, new Object[0]), enumC2685Zv);
                    }
                }
                InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) obj3;
                interfaceC1367Nd18.setValue(Integer.valueOf(((Number) interfaceC1367Nd18.getValue()).intValue() + 1));
                return c0589Fq2;
            default:
                List list3 = (List) obj;
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                if (list3.size() == 1) {
                    ((InterfaceC1367Nd1) obj8).setValue(new C1727Qp1(((C1851Ru1) list3.get(0)).a, ((C1851Ru1) list3.get(0)).b));
                    ((InterfaceC1367Nd1) obj5).setValue(Boolean.TRUE);
                } else if (true ^ list3.isEmpty()) {
                    InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) obj4;
                    KX2.d(interfaceC7329sT2, null, 0, new C3741e72(list3, this.R, (C3354ca0) obj7, (InterfaceC1367Nd1) obj6, (AS) interfaceC7329sT2, (C6986r52) obj3, null), 3);
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0858Ig(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, Context context) {
        super(1);
        this.O = 2;
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.R = context;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
        this.S = interfaceC1367Nd14;
        this.T = interfaceC1367Nd15;
        this.U = interfaceC1367Nd16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0858Ig(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context, C3354ca0 c3354ca0, InterfaceC1367Nd1 interfaceC1367Nd14, C6986r52 c6986r52) {
        super(1);
        this.O = 7;
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
        this.R = context;
        this.S = c3354ca0;
        this.T = interfaceC1367Nd14;
        this.U = c6986r52;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0858Ig(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, Context context) {
        super(1);
        this.O = 6;
        this.R = context;
        this.Q = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
        this.S = interfaceC1367Nd14;
        this.T = interfaceC1367Nd15;
        this.P = interfaceC1367Nd16;
        this.U = interfaceC1367Nd17;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0858Ig(C2723a32 c2723a32, Object obj, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, InterfaceC1367Nd1 interfaceC1367Nd12, AS as, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, int i) {
        super(1);
        this.O = i;
        this.S = c2723a32;
        this.T = obj;
        this.Q = interfaceC1367Nd1;
        this.R = context;
        this.V = interfaceC1367Nd12;
        this.P = as;
        this.W = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0858Ig(Context context, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, C4971j2 c4971j2, C8584xU0 c8584xU0, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(1);
        this.O = 5;
        this.R = context;
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
        this.S = c4971j2;
        this.T = c8584xU0;
        this.U = interfaceC1367Nd14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0858Ig(Context context, InterfaceC0259Cm0 interfaceC0259Cm0, AS as, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC1367Nd1 interfaceC1367Nd1, Context context2, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(1);
        this.O = 0;
        this.R = context;
        this.T = interfaceC0259Cm0;
        this.P = as;
        this.U = interfaceC0543Ff0;
        this.Q = interfaceC1367Nd1;
        this.S = context2;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
    }
}
