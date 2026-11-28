package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* renamed from: l4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5480l4 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5480l4(C4006fB0 c4006fB0, Context context, String str, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(1);
        this.O = 14;
        this.P = c4006fB0;
        this.S = context;
        this.R = str;
        this.Q = interfaceC1367Nd1;
    }

    private final Object c(Object obj) {
        InterfaceC5721m12 interfaceC5721m12 = (InterfaceC5721m12) ((C1955Su1) this.P).b.get((String) obj);
        if (interfaceC5721m12 == null) {
            return null;
        }
        boolean z = interfaceC5721m12 instanceof C4720i12;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.S;
        InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.R;
        UG1 ug1 = (UG1) this.Q;
        if (z) {
            return AbstractC4251g92.d(ug1, interfaceC0543Ff0, linkedHashMap, ((C4720i12) interfaceC5721m12).a, true);
        }
        if (interfaceC5721m12 instanceof C5220k12) {
            return AbstractC4251g92.d(ug1, interfaceC0543Ff0, linkedHashMap, ((C5220k12) interfaceC5721m12).a, false);
        }
        if (interfaceC5721m12 instanceof C5471l12) {
            return (String) C8502x92.Z.get(((C5471l12) interfaceC5721m12).a);
        }
        if (!(interfaceC5721m12 instanceof C4969j12)) {
            throw new RuntimeException();
        }
        int i = ((C4969j12) interfaceC5721m12).a;
        if (i < 0) {
            return null;
        }
        return AbstractC7160rn0.r(i, true);
    }

    /* JADX WARN: Type inference failed for: r0v31, types: [java.lang.Object, UG1] */
    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String str;
        boolean z;
        String str2;
        float f;
        float f2;
        str = "";
        float f3 = 0.0f;
        float f4 = 0.5f;
        int i = 2;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj2 = this.S;
        Object obj3 = this.R;
        Object obj4 = this.Q;
        Object obj5 = this.P;
        switch (this.O) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                ((InterfaceC1367Nd1) obj4).setValue(bool);
                ((InterfaceC1367Nd1) obj3).setValue(bool);
                KX2.d((InterfaceC7329sT) obj5, null, 0, new C5230k4(null, (Context) obj2, booleanValue), 3);
                return c0589Fq2;
            case 1:
                C6120nd c6120nd = (C6120nd) obj;
                C1569Pc c1569Pc = (C1569Pc) obj5;
                AbstractC1416Np2.r(c6120nd, c1569Pc.c);
                C3419cq1 c3419cq1 = c6120nd.e;
                Object a = C1569Pc.a(c1569Pc, c3419cq1.getValue());
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) obj3;
                if (!TX2.b(a, c3419cq1.getValue())) {
                    c1569Pc.c.O.setValue(a);
                    ((C6620pd) obj4).O.setValue(a);
                    if (interfaceC0543Ff0 != null) {
                        interfaceC0543Ff0.l(c1569Pc);
                    }
                    c6120nd.a();
                    ((QG1) obj2).N = true;
                } else if (interfaceC0543Ff0 != null) {
                    interfaceC0543Ff0.l(c1569Pc);
                }
                return c0589Fq2;
            case 2:
                EnumC5112jb0 enumC5112jb0 = (EnumC5112jb0) obj;
                if (enumC5112jb0 == EnumC5112jb0.N) {
                    AbstractC4244g8.p(((C2313Wg) obj5).a, "fingerprint", true);
                    ((InterfaceC0439Ef0) obj3).a();
                } else if (enumC5112jb0 != EnumC5112jb0.O) {
                    ((InterfaceC1367Nd1) obj4).setValue(AbstractC8320wQ2.h((Context) obj2, R.string.settings_safety_applock_finger_unavailable, new Object[0]));
                }
                return c0589Fq2;
            case 3:
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj4;
                C6648pk c6648pk = (C6648pk) obj5;
                if (!((Boolean) obj).booleanValue()) {
                    interfaceC1367Nd1.setValue(Boolean.FALSE);
                    AbstractC4244g8.p(c6648pk.a, "support_enabled", false);
                } else if (c6648pk.a.getBoolean("support_setup_done", false)) {
                    interfaceC1367Nd1.setValue(Boolean.TRUE);
                    SharedPreferences sharedPreferences = c6648pk.a;
                    sharedPreferences.edit().putBoolean("support_setup_done", true).apply();
                    sharedPreferences.edit().putBoolean("support_enabled", true).apply();
                    C5496l8.i((Context) obj2);
                } else {
                    ((InterfaceC1367Nd1) obj3).setValue(Boolean.TRUE);
                }
                return c0589Fq2;
            case 4:
                J92 j92 = (J92) obj5;
                C9024zF0.q((C9024zF0) obj, ((List) j92.getValue()).size(), null, new C5802mM(new HU0((InterfaceC1367Nd1) j92, (InterfaceC1367Nd1) obj4, (InterfaceC1367Nd1) obj3, (OC) obj2, 5), true, -2113586427), 6);
                return c0589Fq2;
            case 5:
                C7032rH0 c7032rH0 = (C7032rH0) obj5;
                if (c7032rH0.b()) {
                    ?? obj6 = new Object();
                    C3721e22 c3721e22 = new C3721e22(c7032rH0.d, c7032rH0.t, (Object) obj6, 5);
                    C1292Mk2 c1292Mk2 = (C1292Mk2) obj4;
                    InterfaceC1132Kw1 interfaceC1132Kw1 = c1292Mk2.a;
                    interfaceC1132Kw1.a((C0669Gk2) obj3, (C2478Xv0) obj2, c3721e22, c7032rH0.u);
                    C1708Qk2 c1708Qk2 = new C1708Qk2(c1292Mk2, interfaceC1132Kw1);
                    c1292Mk2.b.set(c1708Qk2);
                    obj6.N = c1708Qk2;
                    c7032rH0.e = c1708Qk2;
                }
                return new C1565Pb(2);
            case 6:
                C6120nd c6120nd2 = (C6120nd) obj;
                RG1 rg1 = (RG1) obj5;
                float floatValue = ((Number) c6120nd2.e.getValue()).floatValue() - rg1.N;
                float a2 = ((ZP1) obj4).a(floatValue);
                rg1.N = ((Number) c6120nd2.e.getValue()).floatValue();
                ((RG1) obj3).N = ((Number) c6120nd2.a.b.l(c6120nd2.f)).floatValue();
                if (Math.abs(floatValue - a2) > 0.5f) {
                    c6120nd2.a();
                }
                ((GV) obj2).getClass();
                return c0589Fq2;
            case 7:
                C8103vZ.f((C8103vZ) obj5, (String) obj4, (File) obj, (String) obj3, (String) ((UG1) obj2).N);
                return c0589Fq2;
            case 8:
                File file = (File) obj;
                String str3 = (String) obj4;
                if (TX2.b(str3, "excel")) {
                    String name = ((File) obj3).getName();
                    str = AbstractC1564Pa2.s0(AbstractC1564Pa2.n0(name, '.', name).replace('-', ' ')).toString();
                }
                C8103vZ.f((C8103vZ) obj5, str3, file, str, (String) obj2);
                return c0589Fq2;
            case 9:
                C3233c6 c3233c6 = (C3233c6) obj4;
                return new C3403cm1((String) obj5, c3233c6.b, c3233c6.l, (List) obj3, (W7) obj2, (InterfaceC7666to2) obj);
            case 10:
                EnumC7246s80 enumC7246s80 = (EnumC7246s80) obj3;
                C7996v80 c7996v80 = (C7996v80) obj5;
                C2663Zp1 c2663Zp1 = (C2663Zp1) obj2;
                if (((Boolean) obj).booleanValue()) {
                    ((InterfaceC1367Nd1) obj4).setValue(new C4224g3(c7996v80, enumC7246s80, c2663Zp1, 18));
                } else {
                    c7996v80.a.edit().putBoolean("lock_" + enumC7246s80.N, false).apply();
                    HP2.d(c2663Zp1.h() + 1, c2663Zp1);
                }
                return c0589Fq2;
            case 11:
                C7996v80 c7996v802 = (C7996v80) obj5;
                C2663Zp1 c2663Zp12 = (C2663Zp1) obj2;
                if (((Boolean) obj).booleanValue()) {
                    ((InterfaceC1367Nd1) obj3).setValue(new C4224g3(c7996v802, c2663Zp12, (InterfaceC1367Nd1) obj4, 19));
                } else {
                    AbstractC4244g8.p(c7996v802.a, "app_lock_on", false);
                    HP2.d(c2663Zp12.h() + 1, c2663Zp12);
                }
                return c0589Fq2;
            case 12:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                AbstractC4833iT2.i(interfaceC2712a10, 1.0f, 1.0f, 76.0f, 76.0f, 8.0f, C0651Gg0.Q);
                InterfaceC2712a10.O(interfaceC2712a10, (InterfaceC5424kq1) obj5, C0651Gg0.R, new C2500Ya2(1.5f, 0.0f, 0, 0, null, 30), 52);
                long j = C0651Gg0.S;
                AbstractC4833iT2.g(interfaceC2712a10, (C0526Fb) ((InterfaceC5424kq1) obj4), j, 4.0f);
                AbstractC4833iT2.g(interfaceC2712a10, (C0526Fb) ((InterfaceC5424kq1) obj3), j, 3.0f);
                long j2 = C0651Gg0.T;
                AbstractC4833iT2.g(interfaceC2712a10, (C0526Fb) ((InterfaceC5424kq1) obj2), j2, 7.0f);
                AbstractC4833iT2.k(interfaceC2712a10, 62.0f, 10.0f, 5.5f, j2);
                AbstractC4833iT2.k(interfaceC2712a10, 63.5f, 8.5f, 1.3f, C0651Gg0.U);
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                long longValue = ((Number) obj).longValue();
                J92 j922 = (J92) ((InterfaceC1367Nd1) obj4).getValue();
                long longValue2 = j922 != null ? ((Number) j922.getValue()).longValue() : longValue;
                C3696dx0 c3696dx0 = (C3696dx0) obj3;
                long j3 = c3696dx0.c;
                C2199Vd1 c2199Vd1 = c3696dx0.a;
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) obj5;
                RG1 rg12 = (RG1) obj2;
                if (j3 == Long.MIN_VALUE || rg12.N != AbstractC1416Np2.m(interfaceC7329sT.i())) {
                    c3696dx0.c = longValue;
                    int i2 = c2199Vd1.P;
                    if (i2 > 0) {
                        Object[] objArr = c2199Vd1.N;
                        int i3 = 0;
                        do {
                            ((C2945ax0) objArr[i3]).T = true;
                            i3++;
                        } while (i3 < i2);
                    }
                    rg12.N = AbstractC1416Np2.m(interfaceC7329sT.i());
                }
                float f5 = rg12.N;
                if (f5 == 0.0f) {
                    int i4 = c2199Vd1.P;
                    if (i4 > 0) {
                        Object[] objArr2 = c2199Vd1.N;
                        int i5 = 0;
                        do {
                            C2945ax0 c2945ax0 = (C2945ax0) objArr2[i5];
                            c2945ax0.Q.setValue(c2945ax0.R.c);
                            c2945ax0.T = true;
                            i5++;
                        } while (i5 < i4);
                    }
                } else {
                    long j4 = ((float) (longValue2 - c3696dx0.c)) / f5;
                    int i6 = c2199Vd1.P;
                    if (i6 > 0) {
                        Object[] objArr3 = c2199Vd1.N;
                        int i7 = 0;
                        z = true;
                        do {
                            C2945ax0 c2945ax02 = (C2945ax0) objArr3[i7];
                            if (!c2945ax02.S) {
                                c2945ax02.V.b.setValue(Boolean.FALSE);
                                if (c2945ax02.T) {
                                    c2945ax02.T = false;
                                    c2945ax02.U = j4;
                                }
                                long j5 = j4 - c2945ax02.U;
                                c2945ax02.Q.setValue(c2945ax02.R.b(j5));
                                c2945ax02.S = c2945ax02.R.g(j5);
                            }
                            if (!c2945ax02.S) {
                                z = false;
                            }
                            i7++;
                        } while (i7 < i6);
                    } else {
                        z = true;
                    }
                    c3696dx0.d.setValue(Boolean.valueOf(!z));
                }
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                String str4 = (String) obj;
                C4006fB0 c4006fB0 = (C4006fB0) obj5;
                if (str4.length() - c4006fB0.c().length() >= 10) {
                    AS as = AbstractC2102Uf0.a;
                    if (AbstractC2396Xa2.p(str4)) {
                        str2 = "empty";
                    } else {
                        IW1.g.getClass();
                        str2 = UU1.b(str4) == null ? "key" : "not_a_key";
                    }
                    StringBuilder g = AbstractC8232w42.g("KEYGUIDE pasted via=field shape=", str2, " from=");
                    g.append((String) obj3);
                    AbstractC2102Uf0.b((Context) obj2, g.toString());
                }
                ((InterfaceC1367Nd1) obj4).setValue(Boolean.FALSE);
                c4006fB0.a.setValue(str4);
                return c0589Fq2;
            case 15:
                C6525pF0 c6525pF0 = (C6525pF0) obj5;
                c6525pF0.c = new C0556Fi1((C3771eF0) obj4, (C1049Kb2) obj3, (FB1) obj2, 1);
                return new O2(c6525pF0, 9);
            case 16:
                JK1 jk1 = (JK1) obj;
                boolean c = jk1.c();
                YE1 ye1 = jk1.T;
                if (c) {
                    return C8544xK0.a.a((String) obj5, ye1.w(), (C7562tO2) obj4, (InterfaceC1974Sz0) obj3, (C7044rK0) obj2);
                }
                C8544xK0 c8544xK0 = C8544xK0.a;
                String d = jk1.S.d("Retry-After");
                if (d == null) {
                    d = null;
                }
                String y = ye1 != null ? ye1.y() : null;
                return C8544xK0.d(jk1.Q, (String) obj5, d, y != null ? y : "");
            case TYPE_SINT32_VALUE:
                String str5 = ((C8970z12) obj3).a;
                int i8 = ((C8720y12) obj2).b;
                C2723a32 c2723a32 = (C2723a32) obj5;
                c2723a32.getClass();
                c2723a32.b.g(new C1447Nx1(i8, (String) obj, 5), str5);
                c2723a32.I();
                ((InterfaceC1367Nd1) obj4).setValue(null);
                return c0589Fq2;
            case TYPE_SINT64_VALUE:
                for (C7420sp2 c7420sp2 : (List) obj) {
                    int intValue = ((Number) c7420sp2.N).intValue();
                    boolean booleanValue2 = ((Boolean) c7420sp2.O).booleanValue();
                    String str6 = (String) c7420sp2.P;
                    C8970z12 c8970z12 = (C8970z12) obj3;
                    String str7 = c8970z12.a;
                    C2723a32 c2723a322 = (C2723a32) obj5;
                    c2723a322.getClass();
                    T22 t22 = new T22(intValue, booleanValue2);
                    C3455cz1 c3455cz1 = c2723a322.b;
                    c3455cz1.g(t22, str7);
                    c2723a322.I();
                    c3455cz1.g(new C1447Nx1(intValue, str6, 5), c8970z12.a);
                    c2723a322.I();
                }
                ((InterfaceC1367Nd1) obj4).setValue(null);
                Context context = (Context) obj2;
                L03.h(context, AbstractC8320wQ2.h(context, R.string.toolsui_home_channels_updated, new Object[0]));
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                String str8 = (String) obj;
                R31 r31 = (R31) obj3;
                CM1.f((CM1) obj5, r31.a, str8, null, 4);
                C6986r52 c6986r52 = (C6986r52) obj2;
                ListIterator listIterator = c6986r52.listIterator();
                int i9 = 0;
                while (true) {
                    C7910un0 c7910un0 = (C7910un0) listIterator;
                    if (!c7910un0.hasNext()) {
                        i9 = -1;
                    } else if (((R31) c7910un0.next()).a != r31.a) {
                        i9++;
                    }
                }
                if (i9 >= 0) {
                    c6986r52.set(i9, R31.a((R31) c6986r52.get(i9), 0L, str8, false, 13));
                }
                ((InterfaceC1367Nd1) obj4).setValue(null);
                return c0589Fq2;
            case 20:
                if (!((Boolean) obj).booleanValue()) {
                    InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) obj4;
                    AbstractC5285kH2.d((Context) obj2, (InterfaceC1367Nd1) obj3, interfaceC1367Nd12, AbstractC7835uU1.d((Set) interfaceC1367Nd12.getValue(), ((C9127zf) obj5).a));
                }
                return c0589Fq2;
            case 21:
                C8270wE0 c8270wE0 = (C8270wE0) obj;
                C8270wE0.o(c8270wE0, C3995f81.l0, new C5802mM(new C3726e4(15, (InterfaceC1367Nd1) obj4, (C2663Zp1) obj2), true, 2124355772));
                List list = (List) obj5;
                if (list == null) {
                    C8270wE0.o(c8270wE0, C3995f81.m0, AN.b);
                } else if (list.isEmpty()) {
                    C8270wE0.o(c8270wE0, C3995f81.n0, AN.c);
                } else {
                    c8270wE0.p(list.size(), new MR0(5, list), new MR0(6, list), new C5802mM(new D80(list, (InterfaceC1367Nd1) obj3, 1), true, 699646206));
                }
                return c0589Fq2;
            case 22:
                ((QG1) obj5).N = true;
                ((C5129jf1) obj4).a((AbstractC3876ef1) obj3, (Bundle) obj2, (C1995Te1) obj, H30.N);
                return c0589Fq2;
            case 23:
                InterfaceC2712a10 interfaceC2712a102 = (InterfaceC2712a10) obj;
                C2945ax0 c2945ax03 = (C2945ax0) ((J92) obj3);
                ZK zk = new ZK(ZK.b((((Number) c2945ax03.Q.getValue()).floatValue() * 0.12f) + 0.1f, AbstractC5216k03.d(4282219519L)));
                long j6 = ZK.g;
                InterfaceC2712a10.u0(interfaceC2712a102, UG.T(TK.m(zk, new ZK(j6)), HO2.a(C5716m02.d(interfaceC2712a102.d()) * 0.5f, C5716m02.b(interfaceC2712a102.d()) * 0.92f), C5716m02.d(interfaceC2712a102.d()) * 0.9f, 8), 0L, 0L, 0.0f, null, 126);
                float f6 = 1.0f;
                InterfaceC2712a10.u0(interfaceC2712a102, UG.T(TK.m(new ZK(ZK.b(((1.0f - ((Number) c2945ax03.Q.getValue()).floatValue()) * 0.08f) + 0.06f, AbstractC5216k03.d(4294922200L))), new ZK(j6)), HO2.a(C5716m02.d(interfaceC2712a102.d()) * 0.45f, C5716m02.b(interfaceC2712a102.d()) * 0.18f), C5716m02.d(interfaceC2712a102.d()) * 0.7f, 8), 0L, 0L, 0.0f, null, 126);
                InterfaceC2712a10.u0(interfaceC2712a102, UG.h0(new C1727Qp1[]{new C1727Qp1(Float.valueOf(0.0f), new ZK(AbstractC5216k03.d(2567375646L))), new C1727Qp1(Float.valueOf(0.12f), new ZK(j6)), new C1727Qp1(Float.valueOf(0.62f), new ZK(j6)), new C1727Qp1(Float.valueOf(1.0f), new ZK(AbstractC5216k03.d(4060547870L)))}, 0.0f, 14), 0L, 0L, 0.0f, null, 126);
                Iterator it = ((List) obj5).iterator();
                while (true) {
                    float f7 = 0.25f;
                    float f8 = 0.75f;
                    float f9 = 2.0f;
                    J92 j923 = (J92) obj2;
                    if (!it.hasNext()) {
                        for (C2546Ym0 c2546Ym0 : (List) obj4) {
                            float floatValue2 = ((Number) ((C2945ax0) j923).Q.getValue()).floatValue();
                            float f10 = c2546Ym0.c;
                            J92 j924 = j923;
                            long j7 = c2546Ym0.f;
                            float f11 = ((floatValue2 * f10) + c2546Ym0.d) % f6;
                            float b = (0.78f - (f11 * 0.62f)) * C5716m02.b(interfaceC2712a102.d());
                            C0589Fq2 c0589Fq22 = c0589Fq2;
                            double d2 = f11 * f9 * 3.141592653589793d;
                            float B = (interfaceC2712a102.B(c2546Ym0.e) * ((float) Math.sin((float) ((1.3f * d2) + (r6 * 6.0f))))) + (C5716m02.d(interfaceC2712a102.d()) * c2546Ym0.a);
                            if (f11 < 0.15f) {
                                f2 = f11 / 0.15f;
                                f = 1.0f;
                            } else if (f11 > f8) {
                                f = 1.0f;
                                f2 = (1.0f - f11) / f7;
                            } else {
                                f = 1.0f;
                                f2 = 1.0f;
                            }
                            float k = BU2.k(f2, 0.0f, f);
                            float q = AbstractC4244g8.q(f11, 0.3f, 0.8f, interfaceC2712a102.B(c2546Ym0.b));
                            long a3 = HO2.a(B, b);
                            C0526Fb a4 = TS2.a();
                            float f12 = q * 0.92f;
                            float f13 = 0.42f * f12;
                            a4.i(C7891ui1.e(a3), C7891ui1.f(a3) + f13);
                            float f14 = q * 0.62f;
                            float f15 = 0.02f * f12;
                            float f16 = q * 0.55f;
                            float f17 = 0.52f * f12;
                            a4.f(C7891ui1.e(a3) - f14, C7891ui1.f(a3) + f15, C7891ui1.e(a3) - f16, C7891ui1.f(a3) - f17, C7891ui1.e(a3), C7891ui1.f(a3) - (f12 * 0.22f));
                            a4.f(C7891ui1.e(a3) + f16, C7891ui1.f(a3) - f17, C7891ui1.e(a3) + f14, C7891ui1.f(a3) + f15, C7891ui1.e(a3), C7891ui1.f(a3) + f13);
                            a4.e();
                            float sin = ((float) Math.sin((float) d2)) * 12.0f;
                            long a5 = HO2.a(B, b);
                            C4526hF2 F = interfaceC2712a102.F();
                            long C = F.C();
                            F.t().o();
                            try {
                                ((CP) F.O).A(sin, a5);
                                InterfaceC2712a10.O(interfaceC2712a102, a4, ZK.b(0.16f * k, j7), new C2500Ya2(f16, 0.0f, 1, 0, null, 26), 52);
                                InterfaceC2712a10.O(interfaceC2712a102, a4, ZK.b(k * 0.35f, j7), new C2500Ya2(q * 0.28f, 0.0f, 1, 0, null, 26), 52);
                                InterfaceC2712a10.O(interfaceC2712a102, a4, ZK.b(0.95f * k, j7), new C2500Ya2(q * 0.12f, 0.0f, 1, 0, null, 26), 52);
                                InterfaceC2712a10.O(interfaceC2712a102, a4, ZK.b(k * 0.7f, ZK.d), new C2500Ya2(q * 0.04f, 0.0f, 1, 0, null, 26), 52);
                                AbstractC5894mj.r(F, C);
                                j923 = j924;
                                c0589Fq2 = c0589Fq22;
                                f7 = 0.25f;
                                f8 = 0.75f;
                                f6 = 1.0f;
                                f9 = 2.0f;
                            } catch (Throwable th) {
                                AbstractC5894mj.r(F, C);
                                throw th;
                            }
                        }
                        C0589Fq2 c0589Fq23 = c0589Fq2;
                        float f18 = 0.3f;
                        float floatValue3 = ((Number) ((C2945ax0) j923).Q.getValue()).floatValue();
                        long a6 = HO2.a(C5716m02.d(interfaceC2712a102.d()) * 0.66f, C5716m02.b(interfaceC2712a102.d()) * 0.4f);
                        int i10 = 0;
                        while (i10 < 3) {
                            float f19 = f18;
                            float f20 = ((i10 / 3.0f) + (1.4f * floatValue3)) % 1.0f;
                            float k2 = BU2.k(f20 < 0.2f ? f20 / 0.2f : f20 > 0.7f ? (1.0f - f20) / f19 : 1.0f, 0.0f, 1.0f);
                            float B2 = interfaceC2712a102.B((f20 * 7.0f) + 9.0f);
                            long a7 = HO2.a((interfaceC2712a102.B(6) * ((float) Math.sin(f20 * 6.0f))) + (C5716m02.d(interfaceC2712a102.d()) * f20 * 0.12f) + C7891ui1.e(a6), C7891ui1.f(a6) - ((C5716m02.b(interfaceC2712a102.d()) * f20) * 0.16f));
                            C0526Fb a8 = TS2.a();
                            float f21 = B2 / 2;
                            a8.i(C7891ui1.e(a7) - f21, C7891ui1.f(a7) - f21);
                            a8.h(C7891ui1.e(a7) + f21, C7891ui1.f(a7) - f21);
                            a8.h(C7891ui1.e(a7) - f21, C7891ui1.f(a7) + f21);
                            a8.h(C7891ui1.e(a7) + f21, C7891ui1.f(a7) + f21);
                            long d3 = AbstractC5216k03.d(4290369535L);
                            InterfaceC2712a10.O(interfaceC2712a102, a8, ZK.b(k2 * 0.22f, d3), new C2500Ya2(B2 * 0.32f, 0.0f, 1, 0, null, 26), 52);
                            InterfaceC2712a10.O(interfaceC2712a102, a8, ZK.b(k2 * 0.95f, d3), new C2500Ya2(B2 * 0.12f, 0.0f, 1, 0, null, 26), 52);
                            i10++;
                            f18 = f19;
                        }
                        return c0589Fq23;
                    }
                    C8752y92 c8752y92 = (C8752y92) it.next();
                    float k3 = BU2.k((((float) Math.sin((float) (((((Number) ((C2945ax0) j923).Q.getValue()).floatValue() * 3.0f) + c8752y92.d) * 2.0f * 3.141592653589793d))) * f4) + f4, f3, 1.0f);
                    long a9 = HO2.a(C5716m02.d(interfaceC2712a102.d()) * c8752y92.a, C5716m02.b(interfaceC2712a102.d()) * c8752y92.b);
                    float q2 = AbstractC4244g8.q(k3, 0.8f, 0.6f, interfaceC2712a102.B(c8752y92.c));
                    long b2 = ZK.b((k3 * 0.75f) + 0.25f, AbstractC5216k03.d(4292733183L));
                    interfaceC2712a102.D(ZK.b(ZK.d(b2) * 0.25f, b2), q2 * 1.8f, (r19 & 4) != 0 ? interfaceC2712a102.Y() : a9, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                    float f22 = 0.35f * q2;
                    interfaceC2712a102.w(b2, HO2.a(C7891ui1.e(a9) - q2, C7891ui1.f(a9)), HO2.a(C7891ui1.e(a9) + q2, C7891ui1.f(a9)), f22, (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
                    interfaceC2712a102.w(b2, HO2.a(C7891ui1.e(a9), C7891ui1.f(a9) - q2), HO2.a(C7891ui1.e(a9), C7891ui1.f(a9) + q2), f22, (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
                    f3 = 0.0f;
                    f4 = 0.5f;
                }
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                Boolean bool2 = (Boolean) obj;
                boolean booleanValue3 = bool2.booleanValue();
                ((InterfaceC1367Nd1) obj4).setValue(bool2);
                KX2.d((InterfaceC7329sT) obj5, null, 0, new C1795Rg1((IW1) obj3, booleanValue3, (Context) obj2, null), 3);
                return c0589Fq2;
            case 25:
                AbstractC7102rY2.h((C0692Gq1) obj5, (C6986r52) obj2, (InterfaceC1367Nd1) obj4, (InterfaceC1367Nd1) obj3, ((C7891ui1) obj).a);
                return c0589Fq2;
            case 26:
                C9024zF0 c9024zF0 = (C9024zF0) obj;
                C9024zF0.o(c9024zF0, "suggested", new C5802mM(new C6963r00(i, (C5926mr) ((InterfaceC0543Ff0) obj4)), true, 942399174), 2);
                List list2 = (List) obj5;
                if (!list2.isEmpty()) {
                    C9024zF0.o(c9024zF0, "recent_head", new C5802mM(new C8725y3((GR0) ((InterfaceC0439Ef0) obj3), 13), true, -910254325), 2);
                    c9024zF0.p(list2.size(), new MR0(23, list2), new MR0(24, list2), new C5802mM(new C2897al0(list2, (InterfaceC0543Ff0) obj2, 4), true, -632812321));
                }
                return c0589Fq2;
            case 27:
                return c(obj);
            default:
                DJ1 dj1 = (DJ1) obj;
                C6534pH1 c6534pH1 = AbstractC8791yJ1.a;
                CJ1 cj1 = (CJ1) obj5;
                cj1.g(DJ1.a(dj1, AbstractC8791yJ1.f(dj1.b), null, null, null, null, 0L, null, 254));
                ((InterfaceC1367Nd1) obj4).setValue(cj1.h());
                ((InterfaceC1367Nd1) obj3).setValue(cj1.c());
                ((InterfaceC1367Nd1) obj2).setValue(null);
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5480l4(InterfaceC1367Nd1 interfaceC1367Nd1, C3696dx0 c3696dx0, RG1 rg1, InterfaceC7329sT interfaceC7329sT) {
        super(1);
        this.O = 13;
        this.Q = interfaceC1367Nd1;
        this.R = c3696dx0;
        this.S = rg1;
        this.P = interfaceC7329sT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5480l4(Context context, C2723a32 c2723a32, C8970z12 c8970z12, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(1);
        this.O = 18;
        this.S = context;
        this.P = c2723a32;
        this.R = c8970z12;
        this.Q = interfaceC1367Nd1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5480l4(Object obj, InterfaceC1367Nd1 interfaceC1367Nd1, Object obj2, InterfaceC1367Nd1 interfaceC1367Nd12, int i) {
        super(1);
        this.O = i;
        this.P = obj;
        this.Q = interfaceC1367Nd1;
        this.S = obj2;
        this.R = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5480l4(Object obj, Object obj2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, int i) {
        super(1);
        this.O = i;
        this.P = obj;
        this.S = obj2;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5480l4(Object obj, Object obj2, Object obj3, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(1);
        this.O = i;
        this.P = obj;
        this.R = obj2;
        this.S = obj3;
        this.Q = interfaceC1367Nd1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5480l4(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(1);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
        this.S = obj4;
    }
}
