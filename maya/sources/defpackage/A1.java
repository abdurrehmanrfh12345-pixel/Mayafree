package defpackage;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Canvas;
import android.hardware.biometrics.BiometricPrompt;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.view.DragEvent;
import androidx.compose.ui.focus.b;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class A1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A1(InterfaceC0439Ef0 interfaceC0439Ef0, Context context, InterfaceC0543Ff0 interfaceC0543Ff0) {
        super(1);
        this.O = 11;
        this.R = interfaceC0439Ef0;
        this.Q = context;
        this.P = interfaceC0543Ff0;
    }

    private final Object c(Object obj) {
        EF0 ef0;
        AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
        List list = (List) this.Q;
        int size = list.size();
        int i = 0;
        while (true) {
            ef0 = (EF0) this.P;
            if (i >= size) {
                break;
            }
            EF0 ef02 = (EF0) list.get(i);
            if (ef02 != ef0) {
                ef02.a(abstractC8443wv1);
            }
            i++;
        }
        if (ef0 != null) {
            ef0.a(abstractC8443wv1);
        }
        ((InterfaceC1367Nd1) this.R).getValue();
        return C0589Fq2.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        InterfaceC1974Sz0 interfaceC1974Sz0;
        boolean z;
        Intent intent;
        Uri data;
        Object rk1;
        BiometricPrompt.Builder title;
        BiometricPrompt.Builder subtitle;
        BiometricPrompt build;
        Executor mainExecutor;
        Object rk12;
        Object obj2;
        Object obj3;
        Object obj4;
        H30 h30;
        Object obj5;
        EnumC2447Xn1 enumC2447Xn1;
        Object obj6;
        H30 h302;
        boolean booleanValue;
        int i;
        int i2;
        int i3;
        C2893ak0 c2893ak0;
        Iterator it;
        int i4;
        int i5;
        C2893ak0 c2893ak02;
        int i6;
        int i7;
        int i8 = 7;
        int i9 = 2;
        int i10 = 3;
        M90 m90 = null;
        C3731e50 c3731e50 = null;
        r9 = null;
        C0269Co2 c0269Co2 = null;
        Object obj7 = null;
        Activity activity = null;
        int i11 = 0;
        switch (this.O) {
            case 0:
                int i12 = 0;
                C8717y1 c8717y1 = new C8717y1((InterfaceC0543Ff0) this.P, i12);
                InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) this.Q;
                interfaceC9036zI0.f().a(c8717y1);
                return new C8967z1((InterfaceC0439Ef0) this.R, interfaceC9036zI0, c8717y1, i12);
            case 1:
                String str = (String) obj;
                if (!((QG1) this.Q).N && ((interfaceC1974Sz0 = (InterfaceC1974Sz0) this.R) == null || interfaceC1974Sz0.c())) {
                    ((InterfaceC0543Ff0) this.P).l(str);
                }
                return C0589Fq2.a;
            case 2:
                InterfaceC2489Xy t = ((InterfaceC2712a10) obj).F().t();
                AbstractC0530Fc abstractC0530Fc = (AbstractC0530Fc) this.Q;
                if (abstractC0530Fc.getView().getVisibility() != 8) {
                    abstractC0530Fc.k0 = true;
                    InterfaceC1723Qo1 interfaceC1723Qo1 = ((UD0) this.P).V;
                    C4105fa c4105fa = interfaceC1723Qo1 instanceof C4105fa ? (C4105fa) interfaceC1723Qo1 : null;
                    if (c4105fa != null) {
                        Canvas canvas = I9.a;
                        Canvas canvas2 = ((H9) t).a;
                        c4105fa.getAndroidViewsHandler$ui_release().getClass();
                        ((AbstractC0530Fc) this.R).draw(canvas2);
                    }
                    abstractC0530Fc.k0 = false;
                }
                return C0589Fq2.a;
            case 3:
                return new C8967z1((C6986r52) this.Q, this.P, (C3115bd) this.R, 1);
            case 4:
                C3642dj1 c3642dj1 = (C3642dj1) this.P;
                InterfaceC9036zI0 interfaceC9036zI02 = (InterfaceC9036zI0) this.Q;
                C8409wn c8409wn = (C8409wn) this.R;
                c3642dj1.a(interfaceC9036zI02, c8409wn);
                return new O2(c8409wn, 4);
            case 5:
                C0669Gk2 c0669Gk2 = (C0669Gk2) obj;
                ((InterfaceC1367Nd1) this.Q).setValue(c0669Gk2);
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.R;
                boolean z2 = !TX2.b((String) interfaceC1367Nd1.getValue(), c0669Gk2.a.N);
                C9119zd c9119zd = c0669Gk2.a;
                interfaceC1367Nd1.setValue(c9119zd.N);
                if (z2) {
                    ((InterfaceC0543Ff0) this.P).l(c9119zd.N);
                }
                return C0589Fq2.a;
            case 6:
                C2916aq c2916aq = new C2916aq(0, (InterfaceC1367Nd1) this.P, (C2663Zp1) this.R);
                InterfaceC9036zI0 interfaceC9036zI03 = (InterfaceC9036zI0) this.Q;
                interfaceC9036zI03.f().a(c2916aq);
                return new C4215g1(interfaceC9036zI03, c2916aq, 1);
            case 7:
                Map map = (Map) obj;
                Collection values = map.values();
                boolean z3 = values instanceof Collection;
                InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.P;
                if (!z3 || !values.isEmpty()) {
                    Iterator it2 = values.iterator();
                    while (it2.hasNext()) {
                        if (!((Boolean) it2.next()).booleanValue()) {
                            Context context = (Context) this.Q;
                            while (true) {
                                if (context instanceof ContextWrapper) {
                                    if (context instanceof Activity) {
                                        activity = (Activity) context;
                                    } else {
                                        context = ((ContextWrapper) context).getBaseContext();
                                    }
                                }
                            }
                            if (activity != null) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                for (Map.Entry entry : map.entrySet()) {
                                    if (!((Boolean) entry.getValue()).booleanValue()) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                Set keySet = linkedHashMap.keySet();
                                if (!(keySet instanceof Collection) || !keySet.isEmpty()) {
                                    Iterator it3 = keySet.iterator();
                                    while (it3.hasNext()) {
                                        if (RQ2.e(activity, (String) it3.next())) {
                                        }
                                    }
                                }
                                z = true;
                                interfaceC1367Nd12.setValue(Boolean.valueOf(z));
                                AbstractC4244g8.o(1, (C2663Zp1) this.R);
                                return C0589Fq2.a;
                            }
                            z = false;
                            interfaceC1367Nd12.setValue(Boolean.valueOf(z));
                            AbstractC4244g8.o(1, (C2663Zp1) this.R);
                            return C0589Fq2.a;
                        }
                    }
                }
                interfaceC1367Nd12.setValue(Boolean.FALSE);
                AbstractC4244g8.o(1, (C2663Zp1) this.R);
                return C0589Fq2.a;
            case 8:
                R50 r50 = AbstractC4683ht.l;
                Object obj8 = this.Q;
                if (obj8 != r50) {
                    InterfaceC0543Ff0 interfaceC0543Ff0 = ((C4181ft) this.P).O;
                    InterfaceC5580lT interfaceC5580lT = ((MR1) ((NR1) this.R)).N;
                    TL a = UO2.a(interfaceC0543Ff0, obj8, null);
                    if (a != null) {
                        AbstractC5565lP0.c(interfaceC5580lT, a);
                    }
                }
                return C0589Fq2.a;
            case 9:
                int floatValue = (int) ((Number) ((C1569Pc) obj).d()).floatValue();
                SG1 sg1 = (SG1) this.Q;
                if (floatValue != sg1.N) {
                    if (((Set) this.P).contains(Integer.valueOf(floatValue))) {
                        sg1.N = floatValue;
                        ((C7447sw1) ((InterfaceC0259Cm0) this.R)).a(9);
                    }
                }
                return C0589Fq2.a;
            case 10:
                int intValue = ((Number) obj).intValue();
                ((InterfaceC1367Nd1) this.P).setValue(null);
                Iterator it4 = ((List) this.Q).iterator();
                while (true) {
                    if (it4.hasNext()) {
                        Object next = it4.next();
                        if (((((Number) next).intValue() >> 12) & 7) == intValue) {
                            obj7 = next;
                        }
                    }
                }
                Integer num = (Integer) obj7;
                if (num != null) {
                    ((InterfaceC0543Ff0) ((J92) this.R).getValue()).l(Integer.valueOf(num.intValue()));
                }
                return C0589Fq2.a;
            case 11:
                G2 g2 = (G2) obj;
                if (g2.N == -1 && (intent = g2.O) != null && (data = intent.getData()) != null) {
                    Context context2 = (Context) this.Q;
                    InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) this.P;
                    try {
                        Cursor query = context2.getContentResolver().query(data, new String[]{"display_name", "data1"}, null, null, null);
                        if (query != null) {
                            try {
                                if (query.moveToFirst()) {
                                    String string = query.getString(0);
                                    String obj9 = string != null ? AbstractC1564Pa2.s0(string).toString() : null;
                                    String str2 = "";
                                    if (obj9 == null) {
                                        obj9 = "";
                                    }
                                    String string2 = query.getString(1);
                                    String obj10 = string2 != null ? AbstractC1564Pa2.s0(string2).toString() : null;
                                    if (obj10 != null) {
                                        str2 = obj10;
                                    }
                                    if (str2.length() > 0) {
                                        interfaceC0543Ff02.l(Collections.singletonList(new C1851Ru1(obj9, K03.c(str2))));
                                    }
                                }
                                PZ2.s(query, null);
                            } finally {
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    ((InterfaceC0439Ef0) this.R).a();
                }
                return C0589Fq2.a;
            case 12:
                float floatValue2 = ((Number) obj).floatValue();
                C7321sR c7321sR = (C7321sR) this.Q;
                float f = c7321sR.c0 ? 1.0f : -1.0f;
                FQ1 fq1 = c7321sR.b0;
                long d = fq1.d(fq1.g(f * floatValue2));
                FQ1 fq12 = ((CQ1) this.R).a;
                float f2 = fq1.f(fq1.d(FQ1.a(fq12, fq12.h, d, 1))) * f;
                if (Math.abs(f2) < Math.abs(floatValue2)) {
                    CancellationException cancellationException = new CancellationException("Scroll animation cancelled because scroll was not consumed (" + f2 + " < " + floatValue2 + ')');
                    cancellationException.initCause(null);
                    ((InterfaceC1974Sz0) this.P).g(cancellationException);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                C7032rH0 c7032rH0 = (C7032rH0) this.Q;
                C2436Xk2 d2 = c7032rH0.d();
                if (d2 != null) {
                    InterfaceC2489Xy t2 = interfaceC2712a10.F().t();
                    long j = ((C4904il2) c7032rH0.x.getValue()).a;
                    long j2 = ((C4904il2) c7032rH0.y.getValue()).a;
                    long j3 = c7032rH0.w;
                    boolean b = C4904il2.b(j);
                    InterfaceC8641xi1 interfaceC8641xi1 = (InterfaceC8641xi1) this.R;
                    C2332Wk2 c2332Wk2 = d2.a;
                    C8861yb c8861yb = c7032rH0.v;
                    if (!b) {
                        c8861yb.l(j3);
                        int g = interfaceC8641xi1.g(C4904il2.e(j));
                        int g3 = interfaceC8641xi1.g(C4904il2.d(j));
                        if (g != g3) {
                            t2.i(c2332Wk2.k(g, g3), c8861yb);
                        }
                    } else if (C4904il2.b(j2)) {
                        C0669Gk2 c0669Gk22 = (C0669Gk2) this.P;
                        if (!C4904il2.b(c0669Gk22.b)) {
                            c8861yb.l(j3);
                            long j4 = c0669Gk22.b;
                            int g4 = interfaceC8641xi1.g(C4904il2.e(j4));
                            int g5 = interfaceC8641xi1.g(C4904il2.d(j4));
                            if (g4 != g5) {
                                t2.i(c2332Wk2.k(g4, g5), c8861yb);
                            }
                        }
                    } else {
                        long b2 = c2332Wk2.a.b.b();
                        ZK zk = b2 != 16 ? new ZK(b2) : null;
                        long j5 = zk != null ? zk.a : ZK.b;
                        c8861yb.l(ZK.b(ZK.d(j5) * 0.2f, j5));
                        int g6 = interfaceC8641xi1.g(C4904il2.e(j2));
                        int g7 = interfaceC8641xi1.g(C4904il2.d(j2));
                        if (g6 != g7) {
                            t2.i(c2332Wk2.k(g6, g7), c8861yb);
                        }
                    }
                    boolean d3 = c2332Wk2.d();
                    C2228Vk2 c2228Vk2 = c2332Wk2.a;
                    boolean z4 = d3 && !EO2.a(c2228Vk2.f, 3);
                    if (z4) {
                        long j6 = c2332Wk2.c;
                        WF1 a2 = XU2.a(0L, KZ2.a((int) (j6 >> 32), (int) (j6 & 4294967295L)));
                        t2.o();
                        InterfaceC2489Xy.n(t2, a2);
                    }
                    C7494t72 c7494t72 = c2228Vk2.b.a;
                    C2224Vj2 c2224Vj2 = c7494t72.m;
                    InterfaceC0981Jk2 interfaceC0981Jk2 = c7494t72.a;
                    if (c2224Vj2 == null) {
                        c2224Vj2 = C2224Vj2.b;
                    }
                    C2224Vj2 c2224Vj22 = c2224Vj2;
                    C4601hY1 c4601hY1 = c7494t72.n;
                    if (c4601hY1 == null) {
                        c4601hY1 = C4601hY1.d;
                    }
                    C4601hY1 c4601hY12 = c4601hY1;
                    AbstractC3213c10 abstractC3213c10 = c7494t72.p;
                    if (abstractC3213c10 == null) {
                        abstractC3213c10 = C1770Ra0.a;
                    }
                    AbstractC3213c10 abstractC3213c102 = abstractC3213c10;
                    try {
                        AbstractC1321Ms b3 = interfaceC0981Jk2.b();
                        C0877Ik2 c0877Ik2 = C0877Ik2.a;
                        if (b3 != null) {
                            c2332Wk2.b.i(t2, b3, interfaceC0981Jk2 != c0877Ik2 ? interfaceC0981Jk2.c() : 1.0f, c4601hY12, c2224Vj22, abstractC3213c102, 3);
                        } else {
                            C2091Uc1.h(c2332Wk2.b, t2, interfaceC0981Jk2 != c0877Ik2 ? interfaceC0981Jk2.a() : ZK.b, c4601hY12, c2224Vj22, abstractC3213c102, 0, 32);
                        }
                        if (z4) {
                            t2.k();
                        }
                    } catch (Throwable th) {
                        if (z4) {
                            t2.k();
                        }
                        throw th;
                    }
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                String name = ((File) this.P).getName();
                SG1 sg12 = (SG1) this.R;
                int i13 = sg12.N;
                sg12.N = i13 + 1;
                ((List) this.Q).add(new C9079zT(name, i13, (C7337sV) obj));
                return C0589Fq2.a;
            case 15:
                String str3 = (String) obj;
                Context context3 = (Context) this.Q;
                Object systemService = context3.getSystemService("keyguard");
                KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
                boolean z5 = keyguardManager != null && keyguardManager.isDeviceSecure();
                BX bx = BX.Q;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                J92 j92 = (J92) this.P;
                if (z5) {
                    int i14 = Build.VERSION.SDK_INT;
                    if (i14 >= 29) {
                        try {
                            R0.s();
                            title = R0.g(context3).setTitle(str3);
                            subtitle = title.setSubtitle(AbstractC8320wQ2.h(context3, R.string.settings_safety_lock_credential_subtitle, new Object[0]));
                            if (i14 >= 30) {
                                subtitle.setAllowedAuthenticators(33023);
                            } else {
                                subtitle.setDeviceCredentialAllowed(true);
                            }
                            build = subtitle.build();
                            CancellationSignal cancellationSignal = new CancellationSignal();
                            mainExecutor = context3.getMainExecutor();
                            build.authenticate(cancellationSignal, mainExecutor, new CX((InterfaceC1367Nd1) j92, 0));
                            rk1 = c0589Fq2;
                        } catch (Throwable th2) {
                            rk1 = new RK1(th2);
                        }
                        if (SK1.a(rk1) != null) {
                            ((InterfaceC0543Ff0) j92.getValue()).l(bx);
                        }
                    } else {
                        Object systemService2 = context3.getSystemService("keyguard");
                        KeyguardManager keyguardManager2 = systemService2 instanceof KeyguardManager ? (KeyguardManager) systemService2 : null;
                        Intent createConfirmDeviceCredentialIntent = keyguardManager2 != null ? keyguardManager2.createConfirmDeviceCredentialIntent(str3, AbstractC8320wQ2.h(context3, R.string.settings_safety_lock_credential_subtitle, new Object[0])) : null;
                        if (createConfirmDeviceCredentialIntent == null) {
                            ((InterfaceC0543Ff0) j92.getValue()).l(bx);
                        } else {
                            try {
                                ((C6315oP0) this.R).b(createConfirmDeviceCredentialIntent);
                                rk12 = c0589Fq2;
                            } catch (Throwable th3) {
                                rk12 = new RK1(th3);
                            }
                            if (SK1.a(rk12) != null) {
                                ((InterfaceC0543Ff0) j92.getValue()).l(bx);
                            }
                        }
                    }
                } else {
                    ((InterfaceC0543Ff0) j92.getValue()).l(bx);
                }
                return c0589Fq2;
            case 16:
                C6986r52 c6986r52 = (C6986r52) this.Q;
                C1995Te1 c1995Te1 = (C1995Te1) this.P;
                c6986r52.add(c1995Te1);
                return new C8967z1((C3846eY) this.R, c1995Te1, c6986r52, i9);
            case TYPE_SINT32_VALUE:
                InterfaceC2915ap2 interfaceC2915ap2 = (InterfaceC2915ap2) obj;
                C4462h00 c4462h00 = (C4462h00) interfaceC2915ap2;
                if (((ViewOnDragListenerC3960f00) ((C4105fa) AbstractC4793iJ2.h((C4462h00) this.P)).getDragAndDropManager()).b.contains(c4462h00)) {
                    DragEvent dragEvent = (DragEvent) ((C4804iM1) this.R).O;
                    if (AbstractC3292cK2.a(c4462h00, HO2.a(dragEvent.getX(), dragEvent.getY()))) {
                        ((UG1) this.Q).N = interfaceC2915ap2;
                        return EnumC2660Zo2.P;
                    }
                }
                return EnumC2660Zo2.N;
            case TYPE_SINT64_VALUE:
                AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
                boolean u = ((K61) this.Q).u();
                L00 l00 = (L00) this.P;
                float d4 = u ? l00.a0.f().d(((C2840aX) l00.a0.h).getValue()) : l00.a0.s();
                EnumC2135Un1 enumC2135Un1 = l00.c0;
                AbstractC8443wv1.d(abstractC8443wv1, (AbstractC8693xv1) this.R, AbstractC4078fT0.e(enumC2135Un1 == EnumC2135Un1.O ? d4 : 0.0f), AbstractC4078fT0.e(enumC2135Un1 == EnumC2135Un1.N ? d4 : 0.0f));
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new C8176vr0((Context) this.Q, (InterfaceC7666to2) obj, (InterfaceC0543Ff0) this.P, (List) this.R);
            case 20:
                TK1 tk1 = (TK1) obj;
                J92 j922 = (J92) this.Q;
                tk1.b(j922 != null ? ((Number) j922.getValue()).floatValue() : 1.0f);
                J92 j923 = (J92) this.P;
                tk1.h(j923 != null ? ((Number) j923.getValue()).floatValue() : 1.0f);
                tk1.i(j923 != null ? ((Number) j923.getValue()).floatValue() : 1.0f);
                J92 j924 = (J92) this.R;
                tk1.p(j924 != null ? ((C0269Co2) j924.getValue()).a : C0269Co2.b);
                return C0589Fq2.a;
            case 21:
                int ordinal = ((O40) obj).ordinal();
                W40 w40 = (W40) this.P;
                C6489p60 c6489p60 = (C6489p60) this.R;
                if (ordinal == 0) {
                    EN1 en1 = w40.a.d;
                    if (en1 != null) {
                        c0269Co2 = new C0269Co2(en1.b);
                    } else {
                        EN1 en12 = c6489p60.a.d;
                        if (en12 != null) {
                            c0269Co2 = new C0269Co2(en12.b);
                        }
                    }
                } else if (ordinal == 1) {
                    c0269Co2 = (C0269Co2) this.Q;
                } else {
                    if (ordinal != 2) {
                        throw new RuntimeException();
                    }
                    EN1 en13 = c6489p60.a.d;
                    if (en13 != null) {
                        c0269Co2 = new C0269Co2(en13.b);
                    } else {
                        EN1 en14 = w40.a.d;
                        if (en14 != null) {
                            c0269Co2 = new C0269Co2(en14.b);
                        }
                    }
                }
                return new C0269Co2(c0269Co2 != null ? c0269Co2.a : C0269Co2.b);
            case 22:
                String obj11 = AbstractC1564Pa2.s0((String) obj).toString();
                if (obj11.length() != 0) {
                    try {
                        obj2 = new JSONObject(obj11);
                    } catch (Throwable th4) {
                        obj2 = new RK1(th4);
                    }
                    boolean z6 = obj2 instanceof RK1;
                    Object obj12 = obj2;
                    if (z6) {
                        obj12 = null;
                    }
                    JSONObject jSONObject = (JSONObject) obj12;
                    if (jSONObject != null) {
                        if (jSONObject.has("patch")) {
                            ((ArrayList) this.P).add(jSONObject);
                        } else {
                            ((C5735m50) this.Q).getClass();
                            long optLong = jSONObject.optLong("id", 0L);
                            if (optLong != 0) {
                                JSONObject optJSONObject = jSONObject.optJSONObject("ctx");
                                if (optJSONObject == null) {
                                    optJSONObject = new JSONObject();
                                }
                                JSONObject jSONObject2 = optJSONObject;
                                long optLong2 = jSONObject.optLong("at", optLong);
                                String optString = jSONObject.optString("kind");
                                Object obj13 = EnumC4233g50.P;
                                try {
                                    obj3 = EnumC4233g50.valueOf(optString);
                                } catch (Throwable th5) {
                                    obj3 = new RK1(th5);
                                }
                                if (!(obj3 instanceof RK1)) {
                                    obj13 = obj3;
                                }
                                EnumC4233g50 enumC4233g50 = (Enum) obj13;
                                String optString2 = jSONObject.optString("summary");
                                String optString3 = jSONObject.optString("actor");
                                Object obj14 = R2.P;
                                try {
                                    obj4 = R2.valueOf(optString3);
                                } catch (Throwable th6) {
                                    obj4 = new RK1(th6);
                                }
                                if (!(obj4 instanceof RK1)) {
                                    obj14 = obj4;
                                }
                                R2 r2 = (Enum) obj14;
                                JSONArray optJSONArray = jSONObject.optJSONArray("tools");
                                H30 h303 = H30.N;
                                if (optJSONArray == null) {
                                    h30 = h303;
                                } else {
                                    C9204zy0 v = BU2.v(0, optJSONArray.length());
                                    ArrayList arrayList = new ArrayList(UK.t(v, 10));
                                    Iterator it5 = v.iterator();
                                    while (((C8954yy0) it5).hasNext()) {
                                        arrayList.add(optJSONArray.optString(((AbstractC7704ty0) it5).a()));
                                    }
                                    h30 = arrayList;
                                }
                                int optInt = jSONObject2.optInt("h");
                                int optInt2 = jSONObject2.optInt("d");
                                boolean optBoolean = jSONObject2.optBoolean("we");
                                boolean optBoolean2 = jSONObject2.optBoolean("chg");
                                String optString4 = jSONObject2.optString("net", "none");
                                boolean optBoolean3 = jSONObject2.optBoolean("hp");
                                boolean optBoolean4 = jSONObject2.optBoolean("scr");
                                String optString5 = jSONObject2.optString("fg");
                                String str4 = optString5.length() > 0 ? optString5 : null;
                                String optString6 = jSONObject2.optString("reg", "solo");
                                String optString7 = jSONObject2.optString("loc");
                                C3982f50 c3982f50 = new C3982f50(optInt, optInt2, optBoolean, optBoolean2, optString4, optBoolean3, optBoolean4, str4, optString6, optString7.length() > 0 ? optString7 : null);
                                String optString8 = jSONObject.optString("outcome");
                                if (optString8.length() <= 0) {
                                    optString8 = null;
                                }
                                if (optString8 != null) {
                                    try {
                                        obj5 = EnumC2447Xn1.valueOf(optString8);
                                    } catch (Throwable th7) {
                                        obj5 = new RK1(th7);
                                    }
                                    boolean z7 = obj5 instanceof RK1;
                                    Object obj15 = obj5;
                                    if (z7) {
                                        obj15 = null;
                                    }
                                    enumC2447Xn1 = (EnumC2447Xn1) obj15;
                                } else {
                                    enumC2447Xn1 = null;
                                }
                                String optString9 = jSONObject.optString("fail");
                                if (optString9.length() <= 0) {
                                    optString9 = null;
                                }
                                if (optString9 != null) {
                                    try {
                                        obj6 = M90.valueOf(optString9);
                                    } catch (Throwable th8) {
                                        obj6 = new RK1(th8);
                                    }
                                    m90 = (M90) (obj6 instanceof RK1 ? null : obj6);
                                }
                                M90 m902 = m90;
                                boolean optBoolean5 = jSONObject.optBoolean("consumed");
                                JSONArray optJSONArray2 = jSONObject.optJSONArray("links");
                                if (optJSONArray2 == null) {
                                    h302 = h303;
                                } else {
                                    C9204zy0 v2 = BU2.v(0, optJSONArray2.length());
                                    ArrayList arrayList2 = new ArrayList(UK.t(v2, 10));
                                    Iterator it6 = v2.iterator();
                                    while (((C8954yy0) it6).hasNext()) {
                                        arrayList2.add(Long.valueOf(optJSONArray2.optLong(((AbstractC7704ty0) it6).a())));
                                    }
                                    h302 = arrayList2;
                                }
                                c3731e50 = new C3731e50(optLong, optLong2, enumC4233g50, optString2, r2, h30, c3982f50, enumC2447Xn1, m902, optBoolean5, h302);
                            }
                            if (c3731e50 != null) {
                                ((LinkedHashMap) this.R).put(Long.valueOf(c3731e50.a), c3731e50);
                            }
                        }
                    }
                }
                return C0589Fq2.a;
            case 23:
                Boolean bool = (Boolean) obj;
                boolean booleanValue2 = bool.booleanValue();
                C7486t52 c7486t52 = (C7486t52) this.Q;
                EnumC6735q50 enumC6735q50 = (EnumC6735q50) this.P;
                c7486t52.put(enumC6735q50, bool);
                ((I50) this.R).a.edit().putBoolean(enumC6735q50.N, booleanValue2).apply();
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C1882Sc0 c1882Sc0 = (C1882Sc0) obj;
                if (TX2.b(c1882Sc0, (C1882Sc0) this.Q)) {
                    booleanValue = false;
                } else {
                    if (TX2.b(c1882Sc0, ((b) this.R).f)) {
                        throw new IllegalStateException("Focus search landed at the root.".toString());
                    }
                    booleanValue = ((Boolean) ((InterfaceC0543Ff0) this.P).l(c1882Sc0)).booleanValue();
                }
                return Boolean.valueOf(booleanValue);
            case 25:
                C9024zF0 c9024zF0 = (C9024zF0) obj;
                List list = (List) this.Q;
                int size = list.size();
                ArrayList arrayList3 = (ArrayList) list;
                c9024zF0.p(size, new C1457Oa(18, arrayList3), new C1457Oa(19, arrayList3), new C5802mM(new C2897al0(arrayList3, (InterfaceC0543Ff0) this.P, 1), true, -632812321));
                C9024zF0.o(c9024zF0, "gz_add", new C5802mM(new C8725y3((GU0) ((InterfaceC0439Ef0) this.R), i8), true, 1782351051), 2);
                return C0589Fq2.a;
            case 26:
                float[] fArr = (float[]) obj;
                C8176vr0 c8176vr0 = (C8176vr0) this.R;
                int i15 = c8176vr0.P;
                C2893ak0 c2893ak03 = new C2893ak0(c8176vr0, i10);
                int i16 = i15 + 1;
                C7768uD2 c7768uD2 = (C7768uD2) this.P;
                int i17 = c7768uD2.c;
                if (i17 != 0) {
                    if (i15 <= 0 || (i = c7768uD2.g) <= 0 || fArr.length == 0 || fArr.length % i16 != 0) {
                        i11 = i17;
                    } else {
                        int length = fArr.length / i16;
                        Iterator it7 = c7768uD2.a.iterator();
                        int i18 = 0;
                        int i19 = 0;
                        while (it7.hasNext()) {
                            C7518tD2 c7518tD2 = (C7518tD2) it7.next();
                            boolean z8 = c7518tD2.c;
                            int i20 = c7518tD2.b;
                            if (z8) {
                                C2893ak0 c2893ak04 = c2893ak03;
                                long j7 = length;
                                long j8 = i;
                                int i21 = (int) ((i19 * j7) / j8);
                                int i22 = (int) (((((i19 + i20) * j7) + j8) - 1) / j8);
                                int i23 = length;
                                if (i22 > i23) {
                                    i22 = i23;
                                }
                                if (i21 > 0) {
                                    int i24 = (i21 - 1) * i16;
                                    i5 = 0;
                                    for (int i25 = 1; i25 < i16; i25++) {
                                        if (fArr[i24 + i25] > fArr[i24 + i5]) {
                                            i5 = i25;
                                        }
                                    }
                                } else {
                                    i5 = -1;
                                }
                                double d5 = 0.0d;
                                it = it7;
                                int i26 = i21;
                                int i27 = 0;
                                int i28 = 0;
                                while (i26 < i22) {
                                    int i29 = i26 * i16;
                                    int i30 = i22;
                                    int i31 = i23;
                                    int i32 = 0;
                                    for (int i33 = 1; i33 < i16; i33++) {
                                        if (fArr[i29 + i33] > fArr[i29 + i32]) {
                                            i32 = i33;
                                        }
                                    }
                                    if (i32 == i15 || i32 == i5) {
                                        c2893ak02 = c2893ak04;
                                    } else {
                                        c2893ak02 = c2893ak04;
                                        int intValue2 = ((Number) c2893ak02.l(Integer.valueOf(i32))).intValue();
                                        if (intValue2 >= 0) {
                                            i6 = i16;
                                            float f3 = fArr[i29 + i32];
                                            i7 = i15;
                                            i27++;
                                            i28 += intValue2;
                                            d5 = Math.exp(f3) + d5;
                                            i26++;
                                            i16 = i6;
                                            c2893ak04 = c2893ak02;
                                            i5 = i32;
                                            i15 = i7;
                                            i22 = i30;
                                            i23 = i31;
                                        }
                                    }
                                    i6 = i16;
                                    i7 = i15;
                                    i26++;
                                    i16 = i6;
                                    c2893ak04 = c2893ak02;
                                    i5 = i32;
                                    i15 = i7;
                                    i22 = i30;
                                    i23 = i31;
                                }
                                c2893ak0 = c2893ak04;
                                i2 = i16;
                                i3 = i15;
                                i4 = i23;
                                float f4 = i27 == 0 ? 0.0f : (float) (d5 / i27);
                                if (i28 <= 0 || f4 < 0.55f || (i28 <= 3 && f4 < 0.75f)) {
                                    i18++;
                                }
                            } else {
                                i2 = i16;
                                i3 = i15;
                                c2893ak0 = c2893ak03;
                                it = it7;
                                i4 = length;
                            }
                            i19 += i20;
                            i16 = i2;
                            c2893ak03 = c2893ak0;
                            it7 = it;
                            i15 = i3;
                            length = i4;
                        }
                        i11 = i18;
                    }
                }
                ((SG1) this.Q).N = i11;
                return C0589Fq2.a;
            case 27:
                C7680ts0 c7680ts0 = (C7680ts0) this.Q;
                HashMap hashMap = c7680ts0.D;
                C2925as0 c2925as0 = (C2925as0) this.P;
                InterfaceC5592lW interfaceC5592lW = (InterfaceC5592lW) this.R;
                synchronized (hashMap) {
                    if (c7680ts0.D.get(c2925as0) == interfaceC5592lW) {
                        c7680ts0.D.remove(c2925as0);
                    }
                }
                return C0589Fq2.a;
            case 28:
                return c(obj);
            default:
                KX2.d((InterfaceC7329sT) this.Q, null, 0, new OG0((C6029nG0) this.P, (VF0) obj, (Context) this.R, null), 3);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A1(Context context, List list) {
        super(1);
        this.O = 19;
        P31 p31 = P31.U;
        this.Q = context;
        this.P = p31;
        this.R = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A1(Object obj, Object obj2, InterfaceC0543Ff0 interfaceC0543Ff0, int i) {
        super(1);
        this.O = i;
        this.Q = obj;
        this.R = obj2;
        this.P = interfaceC0543Ff0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A1(Object obj, Object obj2, Object obj3, int i) {
        super(1);
        this.O = i;
        this.Q = obj;
        this.P = obj2;
        this.R = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A1(Object obj, Object obj2, Object obj3, int i, boolean z) {
        super(1);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A1(ArrayList arrayList, EF0 ef0, boolean z, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(1);
        this.O = 28;
        this.Q = arrayList;
        this.P = ef0;
        this.R = interfaceC1367Nd1;
    }
}
