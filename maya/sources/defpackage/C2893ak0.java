package defpackage;

import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: ak0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2893ak0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2893ak0(AbstractC0024Af1 abstractC0024Af1, C6380of1 c6380of1) {
        super(1);
        this.O = 26;
        this.P = abstractC0024Af1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        GE0 ge0;
        int i;
        float f;
        int i2;
        String str;
        long r;
        List q0;
        int i3 = -1;
        float f2 = 0.0f;
        int i4 = 0;
        int i5 = 1;
        switch (this.O) {
            case 0:
                AbstractC5437kt2 abstractC5437kt2 = (AbstractC5437kt2) obj;
                C3144bk0 c3144bk0 = (C3144bk0) this.P;
                c3144bk0.g(abstractC5437kt2);
                InterfaceC0543Ff0 interfaceC0543Ff0 = c3144bk0.i;
                if (interfaceC0543Ff0 != null) {
                    interfaceC0543Ff0.l(abstractC5437kt2);
                }
                return C0589Fq2.a;
            case 1:
                return new C8454wy0(MX2.a(0, ((PW) obj).T(((C0255Cl0) this.P).a)));
            case 2:
                int i6 = GE2.l;
                return ((GE2) this.P).c(AbstractC4084fU2.c((String) obj));
            case 3:
                String str2 = (String) SK.N(((Number) obj).intValue(), ((C8176vr0) this.P).Q);
                if (str2 != null && (!AbstractC2396Xa2.u(str2, "<", false) || !AbstractC2396Xa2.m(str2, ">", false))) {
                    i3 = 0;
                    for (int i7 = 0; i7 < str2.length(); i7++) {
                        char charAt = str2.charAt(i7);
                        if (charAt != 9601 && !AbstractC5857mZ2.c(charAt)) {
                            i3++;
                        }
                    }
                }
                return Integer.valueOf(i3);
            case 4:
                C2670Zr0 c2670Zr0 = (C2670Zr0) ((C7680ts0) this.P).k.get(Long.valueOf(((Number) obj).longValue()));
                if (c2670Zr0 == null) {
                    return null;
                }
                Map map = AbstractC4403gl2.a;
                return SK.o0(AbstractC4403gl2.h(c2670Zr0.d));
            case 5:
                return Boolean.valueOf(((double[]) this.P)[((Number) obj).intValue()] > 0.0d);
            case 6:
                C2933au0 c2933au0 = (C2933au0) obj;
                ConcurrentHashMap.KeySetView keySetView = AbstractC3184bu0.a;
                List singletonList = Collections.singletonList((C2262Vt0) this.P);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : c2933au0.b) {
                    if (!TX2.b(((C2262Vt0) obj2).a, r2.a)) {
                        arrayList.add(obj2);
                    }
                }
                return C2933au0.a(c2933au0, SK.d0(arrayList, singletonList));
            case 7:
                InputConnectionC1487Oh1 inputConnectionC1487Oh1 = (InputConnectionC1487Oh1) obj;
                InputConnection inputConnection = inputConnectionC1487Oh1.b;
                if (inputConnection != null) {
                    inputConnectionC1487Oh1.a(inputConnection);
                    inputConnectionC1487Oh1.b = null;
                }
                C7950ux0 c7950ux0 = (C7950ux0) this.P;
                C2199Vd1 c2199Vd1 = c7950ux0.d;
                int i8 = c2199Vd1.P;
                if (i8 > 0) {
                    Object[] objArr = c2199Vd1.N;
                    int i9 = 0;
                    while (true) {
                        if (TX2.b((WeakReference) objArr[i9], inputConnectionC1487Oh1)) {
                            i3 = i9;
                        } else {
                            i9++;
                            if (i9 >= i8) {
                            }
                        }
                    }
                }
                C2199Vd1 c2199Vd12 = c7950ux0.d;
                if (i3 >= 0) {
                    c2199Vd12.o(i3);
                }
                if (c2199Vd12.l()) {
                    c7950ux0.b.a();
                }
                return C0589Fq2.a;
            case 8:
                C2480Xv2 c2480Xv2 = (C2480Xv2) obj;
                C4206fz0 c4206fz0 = (C4206fz0) this.P;
                c4206fz0.getClass();
                File file = W5.a;
                int i10 = c2480Xv2.a;
                W5.c("[intimacy] voice-age " + AbstractC2628Zg2.x(i10) + " median=" + ((int) c2480Xv2.b) + "Hz voiced=" + c2480Xv2.c);
                if (c2480Xv2.a == 1) {
                    c4206fz0.h++;
                    int i11 = c4206fz0.h;
                    int size = c4206fz0.g.size();
                    if (i11 >= 3 || (i11 >= 1 && size >= 1)) {
                        c4206fz0.a("VOICE_LIKELY_MINOR_x" + c4206fz0.h);
                    } else {
                        AbstractC8195vw.u("[intimacy] voice-age unconfirmed hits=", c4206fz0.h, " — confirming");
                        C2584Yv2 c2584Yv2 = c4206fz0.k;
                        c2584Yv2.l = true;
                        c2584Yv2.j = System.currentTimeMillis() + 45000;
                    }
                }
                return C0589Fq2.a;
            case 9:
                Throwable th = (Throwable) obj;
                C2702Zz0 c2702Zz0 = (C2702Zz0) this.P;
                if (th == null) {
                    if (!c2702Zz0.N.isDone()) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                } else if (th instanceof CancellationException) {
                    c2702Zz0.N.cancel(true);
                } else {
                    C8085vU1 c8085vU1 = c2702Zz0.N;
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        th = cause;
                    }
                    c8085vU1.k(th);
                }
                return C0589Fq2.a;
            case 10:
                float f3 = -((Number) obj).floatValue();
                QE0 qe0 = (QE0) this.P;
                if ((f3 >= 0.0f || qe0.c()) && (f3 <= 0.0f || qe0.a())) {
                    if (Math.abs(qe0.e) > 0.5f) {
                        throw new IllegalStateException(("entered drag with non-zero pending scroll: " + qe0.e).toString());
                    }
                    float f4 = qe0.e + f3;
                    qe0.e = f4;
                    if (Math.abs(f4) > 0.5f) {
                        EE0 ee0 = (EE0) qe0.c.getValue();
                        float f5 = qe0.e;
                        int e = AbstractC4078fT0.e(f5);
                        if (!ee0.e) {
                            List list = ee0.g;
                            if (!list.isEmpty() && (ge0 = ee0.a) != null && (i = ee0.b - e) >= 0 && i < ge0.h) {
                                FE0 fe0 = (FE0) SK.K(list);
                                FE0 fe02 = (FE0) SK.S(list);
                                fe0.getClass();
                                fe02.getClass();
                                int i12 = ee0.i;
                                int i13 = ee0.h;
                                EnumC2135Un1 enumC2135Un1 = ee0.k;
                                if (e >= 0 ? Math.min(i13 - ZY2.c(fe0, enumC2135Un1), i12 - ZY2.c(fe02, enumC2135Un1)) > e : Math.min((ZY2.c(fe0, enumC2135Un1) + fe0.n) - i13, (ZY2.c(fe02, enumC2135Un1) + fe02.n) - i12) > (-e)) {
                                    ee0.b -= e;
                                    int size2 = list.size();
                                    int i14 = 0;
                                    while (i14 < size2) {
                                        FE0 fe03 = (FE0) list.get(i14);
                                        fe03.getClass();
                                        long j = fe03.q;
                                        boolean z = fe03.c;
                                        if (z) {
                                            f = f5;
                                            i2 = (int) (j >> 32);
                                        } else {
                                            f = f5;
                                            i2 = ((int) (j >> 32)) + e;
                                        }
                                        fe03.q = MX2.a(i2, z ? ((int) (j & 4294967295L)) + e : (int) (j & 4294967295L));
                                        int size3 = fe03.g.size();
                                        for (int i15 = 0; i15 < size3; i15++) {
                                            fe03.j.a(i15, fe03.b);
                                        }
                                        i14++;
                                        f5 = f;
                                    }
                                    float f6 = f5;
                                    ee0.d = e;
                                    if (!ee0.c && e > 0) {
                                        ee0.c = true;
                                    }
                                    qe0.f(ee0, true);
                                    qe0.p.setValue(C0589Fq2.a);
                                    qe0.h(f6 - qe0.e, ee0);
                                }
                            }
                        }
                        UD0 ud0 = qe0.h;
                        if (ud0 != null) {
                            ud0.k();
                        }
                        qe0.h(f5 - qe0.e, qe0.g());
                    }
                    if (Math.abs(qe0.e) > 0.5f) {
                        f3 -= qe0.e;
                        qe0.e = 0.0f;
                    }
                    f2 = f3;
                }
                return Float.valueOf(-f2);
            case 11:
                return new O2((C3521dF0) this.P, 8);
            case 12:
                return new O2((C5525lF0) this.P, 10);
            case TYPE_UINT32_VALUE:
                float f7 = -((Number) obj).floatValue();
                JF0 jf0 = (JF0) this.P;
                if ((f7 >= 0.0f || jf0.c()) && (f7 <= 0.0f || jf0.a())) {
                    if (Math.abs(jf0.h) > 0.5f) {
                        throw new IllegalStateException(("entered drag with non-zero pending scroll: " + jf0.h).toString());
                    }
                    float f8 = jf0.h + f7;
                    jf0.h = f8;
                    if (Math.abs(f8) > 0.5f) {
                        DF0 df0 = (DF0) jf0.f.getValue();
                        float f9 = jf0.h;
                        int round = Math.round(f9);
                        DF0 df02 = jf0.c;
                        boolean f10 = df0.f(round, !jf0.b);
                        if (f10 && df02 != null) {
                            f10 = df02.f(round, true);
                        }
                        if (f10) {
                            jf0.g(df0, jf0.b, true);
                            jf0.v.setValue(C0589Fq2.a);
                            jf0.i(f9 - jf0.h, df0);
                        } else {
                            UD0 ud02 = jf0.k;
                            if (ud02 != null) {
                                ud02.k();
                            }
                            jf0.i(f9 - jf0.h, jf0.h());
                        }
                    }
                    if (Math.abs(jf0.h) > 0.5f) {
                        f7 -= jf0.h;
                        jf0.h = 0.0f;
                    }
                    f2 = f7;
                }
                return Float.valueOf(-f2);
            case TYPE_ENUM_VALUE:
                C8544xK0 c8544xK0 = C8544xK0.a;
                try {
                    ((JK1) this.P).close();
                } catch (Throwable unused) {
                }
                return C0589Fq2.a;
            case 15:
                ((C7044rK0) this.P).a(new C8294wK0((TE1) obj, i5));
                return C0589Fq2.a;
            case 16:
                int ordinal = ((C8060vO0) this.P).c(((Number) obj).intValue()).ordinal();
                if (ordinal == 0) {
                    return "laal";
                }
                if (ordinal == 1) {
                    return "hari";
                }
                if (ordinal == 2) {
                    return "peeli";
                }
                if (ordinal == 3) {
                    return "neeli";
                }
                throw new RuntimeException();
            case TYPE_SINT32_VALUE:
                C8683xt c8683xt = (C8683xt) obj;
                Long l = (Long) this.P;
                if (l != null) {
                    if (c8683xt.a == l.longValue()) {
                        str = " (active)";
                        return AbstractC6454oy.g(new StringBuilder(), c8683xt.b, str);
                    }
                }
                str = "";
                return AbstractC6454oy.g(new StringBuilder(), c8683xt.b, str);
            case TYPE_SINT64_VALUE:
                return ((C3326cT0) this.P).e(((Number) obj).intValue());
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                long j2 = ((C7891ui1) obj).a;
                ((RG1) this.P).N = 0.0f;
                return C0589Fq2.a;
            case 20:
                E61 e61 = (E61) this.P;
                KX2.d(e61.x, null, 0, new C61(e61, (SurfaceTexture) obj, null), 3);
                return C0589Fq2.a;
            case 21:
                return Boolean.valueOf(((HashSet) this.P).contains(Long.valueOf(((O71) obj).a)));
            case 22:
                return AbstractC3830eU.i(((Number) obj).longValue(), ((Z71) this.P).q);
            case 23:
                long longValue = ((Number) obj).longValue();
                G81 g81 = (G81) this.P;
                long r2 = g81.n.r();
                C2258Vs0 c2258Vs0 = g81.n;
                synchronized (c2258Vs0) {
                    if (longValue <= 0) {
                        r = c2258Vs0.r();
                    } else {
                        ((C3886ei) c2258Vs0.O).h(Long.valueOf(longValue));
                        while (true) {
                            C3886ei c3886ei = (C3886ei) c2258Vs0.O;
                            if (c3886ei.P > 5) {
                                c3886ei.o();
                            } else {
                                r = c2258Vs0.r();
                            }
                        }
                    }
                }
                try {
                    SharedPreferences.Editor edit = g81.a.getSharedPreferences("memory_v3", 0).edit();
                    C2258Vs0 c2258Vs02 = g81.n;
                    synchronized (c2258Vs02) {
                        q0 = SK.q0((C3886ei) c2258Vs02.O);
                    }
                    edit.putString("recall_embed_ms", SK.R(q0, ",", null, null, null, 62)).apply();
                } catch (Throwable unused2) {
                }
                if (r != r2) {
                    File file2 = W5.a;
                    StringBuilder f11 = AbstractC8232w42.f(r, "[memory] recall deadline_ms=", " was=");
                    f11.append(r2);
                    f11.append(" embed_ms=");
                    f11.append(longValue);
                    W5.c(f11.toString());
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                String str3 = (String) obj;
                C3375cf1 c3375cf1 = (C3375cf1) this.P;
                ArrayList arrayList2 = c3375cf1.b;
                Collection values = ((Map) c3375cf1.f.getValue()).values();
                ArrayList arrayList3 = new ArrayList();
                Iterator it = values.iterator();
                while (it.hasNext()) {
                    YK.w(((C2619Ze1) it.next()).b, arrayList3);
                }
                return Boolean.valueOf(!SK.d0((List) c3375cf1.i.getValue(), SK.d0(arrayList3, arrayList2)).contains(str3));
            case 25:
                float i16 = ((C5218k10) this.P).a.i();
                return new C8454wy0(Float.isNaN(i16) ? 0L : MX2.a(AbstractC4078fT0.e(i16), 0));
            case 26:
                C1995Te1 c1995Te1 = (C1995Te1) obj;
                AbstractC3876ef1 abstractC3876ef1 = c1995Te1.O;
                if (!(abstractC3876ef1 instanceof AbstractC3876ef1)) {
                    abstractC3876ef1 = null;
                }
                if (abstractC3876ef1 == null) {
                    return null;
                }
                c1995Te1.g();
                AbstractC0024Af1 abstractC0024Af1 = (AbstractC0024Af1) this.P;
                AbstractC3876ef1 c = abstractC0024Af1.c(abstractC3876ef1);
                if (c == null) {
                    return null;
                }
                if (c.equals(abstractC3876ef1)) {
                    return c1995Te1;
                }
                C2307We1 b = abstractC0024Af1.b();
                Bundle e2 = c.e(c1995Te1.g());
                C5129jf1 c5129jf1 = b.h;
                return C3160bo0.h(c5129jf1.a, c, e2, c5129jf1.g(), c5129jf1.p);
            case 27:
                return ((ResolveInfo) obj).loadLabel((PackageManager) this.P).toString();
            case 28:
                return ((C6675pq2) this.P).a(new Object[0], ((AU1) obj).c);
            default:
                List list2 = ((AK0) ((BK0) this.P)).a;
                int size4 = list2.size();
                ArrayList arrayList4 = (ArrayList) list2;
                ((C9024zF0) obj).p(size4, null, new MR0(9, arrayList4), new C5802mM(new C5157jm1(i4, arrayList4), true, -632812321));
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2893ak0(Object obj, int i) {
        super(1);
        this.O = i;
        this.P = obj;
    }
}
