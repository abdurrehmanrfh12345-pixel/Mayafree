package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.WindowManager;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Set;

/* loaded from: classes.dex */
public final class K extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K(Object obj, int i) {
        super(2);
        this.O = i;
        this.P = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:225:0x0660, code lost:
    
        if (r0 != 3) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x020f, code lost:
    
        if (r2.containsKey(r3) != false) goto L84;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v26, types: [TO] */
    @Override // defpackage.InterfaceC0959Jf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Object obj, Object obj2) {
        InterfaceC1761Qy interfaceC1761Qy;
        ?? r2;
        int i;
        int i2;
        int i3;
        InterfaceC1761Qy interfaceC1761Qy2 = null;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    ((L) this.P).a(0, to);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    EnumC3704dz0 enumC3704dz0 = (EnumC3704dz0) this.P;
                    if (enumC3704dz0 != null) {
                        switch (enumC3704dz0.ordinal()) {
                            case 0:
                                interfaceC1761Qy = "This needs an active Maya licence. Settings → License to activate one.";
                                break;
                            case 1:
                                interfaceC1761Qy = "Answer the age question first — this mode is 18+.";
                                break;
                            case 2:
                                interfaceC1761Qy = "Read the screen that explains what changes, then confirm.";
                                break;
                            case 3:
                                interfaceC1761Qy = "A safety check switched 18+ off. If you are an adult, turn it on again here.";
                                break;
                            case 4:
                                interfaceC1761Qy = "Consent wasn't saved. Turn it on again so the record can be written.";
                                break;
                            case 5:
                                interfaceC1761Qy = "What this mode does has changed. Read it once more and confirm.";
                                break;
                            case 6:
                                interfaceC1761Qy = "Not available on this device.";
                                break;
                            default:
                                throw new RuntimeException();
                        }
                        interfaceC1761Qy2 = interfaceC1761Qy;
                    }
                    to2.b0(-1956042117);
                    Object g = interfaceC1761Qy2 == null ? p13.g(R.string.settings_core_adult_not_available, to2) : interfaceC1761Qy2;
                    to2.r(false);
                    C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case 2:
                ?? r3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && r3.F()) {
                    r3.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    InterfaceC0216Cb1 e = FY2.e(d.h(c9113zb1, 0.0f, 420, 1), FY2.d(0, r3, 0, 1));
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, r3, 0);
                    int i4 = r3.P;
                    InterfaceC3431ct1 n = r3.n();
                    InterfaceC0216Cb1 h = CP0.h(r3, e);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(r3.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    r3.f0();
                    if (r3.O) {
                        r3.m(c0995Jo0);
                    } else {
                        r3.o0();
                    }
                    YQ2.c(r3, JO.f, a);
                    YQ2.c(r3, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (r3.O || !TX2.b(r3.Q(), Integer.valueOf(i4))) {
                        AbstractC4244g8.n(i4, r3, i4, c6060nO);
                    }
                    YQ2.c(r3, JO.d, h);
                    EnumC7975v3 enumC7975v3 = EnumC7975v3.O;
                    EnumC7975v3 enumC7975v32 = (EnumC7975v3) this.P;
                    String m = enumC7975v32 == enumC7975v3 ? AT0.m(r3, 38919282, R.string.settings_core_adult_terms_rated_intro, r3, false) : AT0.m(r3, 38922863, R.string.settings_core_adult_terms_gf_intro, r3, false);
                    C6655pl2 I2 = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(m, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, r3, 0, 0, 65530);
                    AbstractC8216w03.a(r3, d.f(c9113zb1, 14));
                    r3.b0(38938744);
                    if (enumC7975v32 == enumC7975v3) {
                        r2 = 0;
                        AbstractC5325kR2.g(0, r3, p13.h(R.string.settings_core_adult_terms_age_bullet, new Object[]{"18"}, r3));
                    } else {
                        r2 = 0;
                    }
                    r3.r(r2);
                    AbstractC5325kR2.g(r2, r3, p13.g(R.string.settings_core_adult_terms_software, r3));
                    AbstractC5325kR2.g(r2, r3, p13.g(R.string.settings_core_adult_terms_not_doctor, r3));
                    AbstractC5325kR2.g(r2, r3, p13.g(R.string.settings_core_adult_terms_memory, r3));
                    AbstractC5325kR2.g(r2, r3, p13.g(R.string.settings_core_adult_terms_switch_off, r3));
                    r3.r(true);
                }
                return C0589Fq2.a;
            case 3:
                int intValue = ((Number) obj).intValue();
                long longValue = ((Number) obj2).longValue();
                Y4 y4 = (Y4) this.P;
                y4.getClass();
                if (intValue != 1 && intValue != 2) {
                    i = 3;
                    break;
                } else {
                    i = 3;
                }
                y4.v.a(intValue == i);
                Z4 z4 = Z4.D;
                if (intValue == i) {
                    y4.k0 = Math.max(y4.k0, z4.o);
                } else if (intValue == 4) {
                    y4.k0 = Math.max(y4.k0, z4.p);
                } else if (intValue == 5) {
                    y4.E = Long.MIN_VALUE;
                    y4.F = Long.MIN_VALUE;
                    y4.d();
                    y4.Q = false;
                    y4.S = 0;
                    AbstractC6140ni.r(y4.W, 0.0f);
                    y4.X = 0;
                    y4.c0 = false;
                    y4.d0.c();
                    y4.e0.c();
                    y4.i0 = 0;
                    y4.h0 = 0;
                    y4.t = Float.NaN;
                    y4.u = Float.NaN;
                    y4.k0 = z4.n;
                    y4.l0 = Long.MIN_VALUE;
                    y4.m0 = 0;
                    y4.j = Float.NaN;
                    y4.k = Float.NaN;
                    y4.l = Float.NaN;
                    y4.J = true;
                    y4.K = -2305843009213693952L;
                    y4.L = 0;
                    y4.M = Long.MIN_VALUE;
                    C6723q20 c6723q20 = y4.v;
                    c6723q20.a(false);
                    c6723q20.t = 0;
                    c6723q20.v = Float.NaN;
                    c6723q20.g = Long.MIN_VALUE;
                    c6723q20.h = 0;
                    c6723q20.n = false;
                    c6723q20.f = 0;
                    AbstractC6140ni.u(c6723q20.e);
                    AbstractC6140ni.r(c6723q20.c, -100.0f);
                    AbstractC6140ni.r(c6723q20.d, -100.0f);
                    c6723q20.m = -2305843009213693952L;
                    AbstractC6140ni.s(c6723q20.y, 0L);
                    y4.w = 0;
                    y4.x = Float.NaN;
                    y4.y = Float.NaN;
                    AbstractC6140ni.s(y4.C, Long.MIN_VALUE);
                } else if (intValue == 6) {
                    int i5 = y4.O;
                    int i6 = (int) longValue;
                    y4.O = i6;
                    y4.h = i6;
                    if (z4.C && i5 != (i2 = y4.O)) {
                        C6723q20 c6723q202 = y4.v;
                        c6723q202.x = i2;
                        if (i5 != i2) {
                            if (Float.isNaN(c6723q202.v)) {
                                int i7 = c6723q202.t;
                                if (i7 != 0) {
                                    i3 = i5 + i7;
                                }
                            } else {
                                i3 = AbstractC4078fT0.e(c6723q202.v);
                            }
                            int l = BU2.l(i3 - i2, (-340) - i2, 790 - i2);
                            if (Math.abs(l) <= 12) {
                                l = 0;
                            }
                            if (l != c6723q202.t) {
                                c6723q202.t = l;
                                c6723q202.w++;
                            }
                        }
                        y4.w = y4.v.t;
                    }
                    int i8 = y4.O;
                    int i9 = z4.j;
                    int max = i9 == -2 ? Math.max(0, i8 - z4.i) : Math.max(-1, i9);
                    if (max != y4.P) {
                        y4.P = max;
                        InterfaceC6223o20 interfaceC6223o20 = y4.N;
                        if (interfaceC6223o20 != null) {
                            interfaceC6223o20.a(max);
                        }
                    }
                }
                return C0589Fq2.a;
            case 4:
                int intValue2 = ((Number) obj).intValue();
                int intValue3 = ((Number) obj2).intValue();
                C6484p5 c6484p5 = (C6484p5) this.P;
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) c6484p5.e;
                if (layoutParams != null) {
                    layoutParams.x += intValue2;
                    layoutParams.y += intValue3;
                    c6484p5.i();
                }
                return C0589Fq2.a;
            case 5:
                return Boolean.valueOf(((C3229c5) this.P).f(VU2.i((RectF) obj), VU2.i((RectF) obj2)));
            case 6:
                O40 o40 = (O40) obj;
                O40 o402 = (O40) obj2;
                O40 o403 = O40.P;
                return Boolean.valueOf(o40 == o403 && o402 == o403 && !((C6489p60) this.P).a.e);
            case 7:
                long longValue2 = ((Number) obj2).longValue();
                if (ES1.a((CS1) this.P, longValue2)) {
                    return Long.valueOf(longValue2);
                }
                return null;
            case 8:
                KX2.d((InterfaceC7329sT) this.P, null, 0, new C4005fB((EnumC2999bA) obj, ((Boolean) obj2).booleanValue(), null), 3);
                return C0589Fq2.a;
            case 9:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    GZ2.s((CD) this.P, to3, 8);
                }
                return C0589Fq2.a;
            case 10:
                InterfaceC0216Cb1 interfaceC0216Cb1 = (InterfaceC0216Cb1) obj;
                InterfaceC0216Cb1 interfaceC0216Cb12 = (InterfaceC0008Ab1) obj2;
                if (interfaceC0216Cb12 instanceof NO) {
                    InterfaceC1063Kf0 interfaceC1063Kf0 = ((NO) interfaceC0216Cb12).b;
                    AbstractC1416Np2.h(3, interfaceC1063Kf0);
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    TO to4 = (TO) this.P;
                    interfaceC0216Cb12 = CP0.g(to4, (InterfaceC0216Cb1) interfaceC1063Kf0.i(c9113zb12, to4, 0));
                }
                return interfaceC0216Cb1.k(interfaceC0216Cb12);
            case 11:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) != 2) {
                    throw null;
                }
                if (!to5.F()) {
                    throw null;
                }
                to5.V();
                return C0589Fq2.a;
            case 12:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC2020Tk2.b(p13.h(R.string.settings_safety_docs_delete_body, new Object[]{((File) this.P).getName()}, to6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                float floatValue = ((Number) obj2).floatValue();
                ((OA1) obj).a();
                ((RG1) this.P).N = floatValue;
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                TO to7 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to7.F()) {
                    to7.V();
                } else {
                    to7.b0(-1396306212);
                    String a2 = ((L20) this.P).a();
                    if (AbstractC2396Xa2.p(a2)) {
                        a2 = p13.g(R.string.settings_safety_email_sender_placeholder, to7);
                    }
                    to7.r(false);
                    AbstractC2020Tk2.b(a2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to7, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 15:
                TO to8 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to8.F()) {
                    to8.V();
                } else if (((C4109fb) this.P) != null) {
                    to8.b0(1585586705);
                    AbstractC4088fV2.b((C4109fb) this.P, null, d.d(C9113zb1.b, 1.0f), JR.c, to8, 25016, 232);
                    to8.r(false);
                } else {
                    to8.b0(1585589957);
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_attempts_photo_failed, to8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to8, 0, 0, 131070);
                    to8.r(false);
                }
                return C0589Fq2.a;
            case 16:
                TO to9 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to9.F()) {
                    to9.V();
                } else {
                    AbstractC2020Tk2.b(AbstractC1815Rl1.f(AbstractC3953ey2.a(((C1942Sr0) this.P).e), "The voice pack is ", " MB. This phone is on mobile data or a metered connection right now, so the download may come out of your data plan."), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to9, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                TO to10 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to10.F()) {
                    to10.V();
                } else {
                    AbstractC2020Tk2.b(((C4437gu0) this.P).a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to10, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                ((Number) obj2).intValue();
                return new C2430Xj0(((C2430Xj0) ((InterfaceC0543Ff0) this.P).l((KE0) obj)).a);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((InterfaceC2640Zj2) this.P).e(((C7891ui1) obj2).a);
                return C0589Fq2.a;
            case 20:
                TO to11 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to11.F()) {
                    to11.V();
                } else {
                    AbstractC2020Tk2.b(p13.h(R.string.toolsui_mkt_delete_q, new Object[]{((C8683xt) this.P).b}, to11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to11, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 21:
                TO to12 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to12.F()) {
                    to12.V();
                } else {
                    AbstractC2020Tk2.b(p13.h(R.string.shell_app_update_ready_title, new Object[]{((C0801Hr2) this.P).b}, to12), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to12, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 22:
                TO to13 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to13.F()) {
                    to13.V();
                } else {
                    AbstractC2020Tk2.b(AbstractC1815Rl1.g("\"", ((R31) this.P).b, "\""), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to13, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 23:
                long j = ((C0411Dy0) obj).a;
                float h2 = JQ.h(((JQ) obj2).a);
                IY1 iy1 = (IY1) this.P;
                C1191Ll0 c1191Ll0 = new C1191Ll0(h2, j, iy1);
                K00 k00 = new K00();
                c1191Ll0.l(k00);
                LinkedHashMap linkedHashMap = k00.a;
                C8064vP0 c8064vP0 = new C8064vP0(linkedHashMap);
                int ordinal = ((JY1) ((C2840aX) iy1.c.h).getValue()).ordinal();
                JY1 jy1 = JY1.N;
                if (ordinal != 0) {
                    if (ordinal != 1 && ordinal != 2) {
                        throw new RuntimeException();
                    }
                    JY1 jy12 = JY1.P;
                    if (!linkedHashMap.containsKey(jy12)) {
                        jy12 = JY1.O;
                        break;
                    }
                    jy1 = jy12;
                }
                return new C1727Qp1(c8064vP0, jy1);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                InterfaceC2489Xy interfaceC2489Xy = (InterfaceC2489Xy) obj;
                C1183Lj0 c1183Lj0 = (C1183Lj0) obj2;
                AbstractC8883yg1 abstractC8883yg1 = (AbstractC8883yg1) this.P;
                if (abstractC8883yg1.Y.F()) {
                    C2914ap1 snapshotObserver = ((C4105fa) XD0.a(abstractC8883yg1.Y)).getSnapshotObserver();
                    TK1 tk1 = AbstractC8883yg1.t0;
                    snapshotObserver.a(abstractC8883yg1, C0644Ge1.c0, new GR0(abstractC8883yg1, interfaceC2489Xy, c1183Lj0, 9));
                    abstractC8883yg1.q0 = false;
                } else {
                    abstractC8883yg1.q0 = true;
                }
                return C0589Fq2.a;
            case 25:
                TO to14 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to14.F()) {
                    to14.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(AbstractC2111Uh1.e((XC0) this.P), to14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to14, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 26:
                ((ByteArrayOutputStream) this.P).write((byte[]) obj, 0, ((Number) obj2).intValue());
                return Boolean.TRUE;
            case 27:
                int intValue4 = ((Number) obj).intValue();
                ((Number) obj2).longValue();
                if (intValue4 == 5) {
                    C2239Vn1 c2239Vn1 = (C2239Vn1) this.P;
                    Arrays.fill(c2239Vn1.r, 0.0f);
                    for (boolean[] zArr : c2239Vn1.s) {
                        Arrays.fill(zArr, false);
                    }
                    Arrays.fill(c2239Vn1.t, 0);
                    Arrays.fill(c2239Vn1.w, false);
                    c2239Vn1.C = Long.MIN_VALUE;
                }
                return C0589Fq2.a;
            case 28:
                float floatValue2 = ((Number) obj2).floatValue();
                Paint paint = (Paint) this.P;
                paint.setTextSize(floatValue2);
                return Float.valueOf(paint.measureText((String) obj));
            default:
                Set set = (Set) obj;
                C7025rF1 c7025rF1 = (C7025rF1) this.P;
                synchronized (c7025rF1.b) {
                    try {
                        if (((EnumC5526lF1) c7025rF1.r.getValue()).compareTo(EnumC5526lF1.R) >= 0) {
                            C1056Kd1 c1056Kd1 = c7025rF1.g;
                            if (set instanceof ZN1) {
                                C1056Kd1 c1056Kd12 = ((ZN1) set).N;
                                Object[] objArr = c1056Kd12.b;
                                long[] jArr = c1056Kd12.a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i10 = 0;
                                    while (true) {
                                        long j2 = jArr[i10];
                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                                            for (int i12 = 0; i12 < i11; i12++) {
                                                if ((j2 & 255) < 128) {
                                                    Object obj3 = objArr[(i10 << 3) + i12];
                                                    if (!(obj3 instanceof T92) || ((T92) obj3).c(1)) {
                                                        c1056Kd1.a(obj3);
                                                    }
                                                }
                                                j2 >>= 8;
                                            }
                                            if (i11 != 8) {
                                            }
                                        }
                                        if (i10 != length) {
                                            i10++;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj4 : set) {
                                    if (!(obj4 instanceof T92) || ((T92) obj4).c(1)) {
                                        c1056Kd1.a(obj4);
                                    }
                                }
                            }
                            interfaceC1761Qy2 = c7025rF1.u();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (interfaceC1761Qy2 != null) {
                    interfaceC1761Qy2.k(C0589Fq2.a);
                }
                return C0589Fq2.a;
        }
    }
}
