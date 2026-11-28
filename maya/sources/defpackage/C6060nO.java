package defpackage;

import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.concurrent.CancellationException;

/* renamed from: nO, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6060nO extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public static final C6060nO P = new C6060nO(2, 0);
    public static final C6060nO Q = new C6060nO(2, 1);
    public static final C6060nO R = new C6060nO(2, 2);
    public static final C6060nO S = new C6060nO(2, 3);
    public static final C6060nO T = new C6060nO(2, 4);
    public static final C6060nO U = new C6060nO(2, 5);
    public static final C6060nO V = new C6060nO(2, 6);
    public static final C6060nO W = new C6060nO(2, 7);
    public static final C6060nO X = new C6060nO(2, 8);
    public static final C6060nO Y = new C6060nO(2, 9);
    public static final C6060nO Z = new C6060nO(2, 10);
    public static final C6060nO a0 = new C6060nO(2, 11);
    public static final C6060nO b0 = new C6060nO(2, 12);
    public static final C6060nO c0 = new C6060nO(2, 13);
    public static final C6060nO d0 = new C6060nO(2, 14);
    public static final C6060nO e0 = new C6060nO(2, 15);
    public static final C6060nO f0 = new C6060nO(2, 16);
    public static final C6060nO g0 = new C6060nO(2, 17);
    public static final C6060nO h0 = new C6060nO(2, 18);
    public static final C6060nO i0 = new C6060nO(2, 19);
    public static final C6060nO j0 = new C6060nO(2, 20);
    public static final C6060nO k0 = new C6060nO(2, 21);
    public static final C6060nO l0 = new C6060nO(2, 22);
    public static final C6060nO m0 = new C6060nO(2, 23);
    public static final C6060nO n0 = new C6060nO(2, 24);
    public static final C6060nO o0 = new C6060nO(2, 25);
    public static final C6060nO p0 = new C6060nO(2, 26);
    public static final C6060nO q0 = new C6060nO(2, 27);
    public static final C6060nO r0 = new C6060nO(2, 28);
    public static final C6060nO s0 = new C6060nO(2, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6060nO(int i, int i2) {
        super(i);
        this.O = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r4v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r8v10, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        BL bl;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_voice_picker_title, to2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 0, 0, 131070);
                }
                return c0589Fq2;
            case 2:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_voice_picker_search, to3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131070);
                }
                return c0589Fq2;
            case 3:
                TO to4 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_voice_enroll_name_hint, to4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131070);
                }
                return c0589Fq2;
            case 4:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to5.F()) {
                    to5.V();
                } else {
                    C1854Rv0 E = M03.E();
                    String g = p13.g(R.string.settings_safety_common_remove, to5);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(E, g, null, C1589Ph.c().q, to5, 0, 4);
                }
                return c0589Fq2;
            case 5:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_wagroups_group_name_hint, to6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131070);
                }
                return c0589Fq2;
            case 6:
                TO to7 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to7.F()) {
                    to7.V();
                } else {
                    C1854Rv0 b = MN2.b();
                    String g2 = p13.g(R.string.settings_safety_common_edit, to7);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(b, g2, null, C1589Ph.c().q, to7, 0, 4);
                }
                return c0589Fq2;
            case 7:
                TO to8 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to8.F()) {
                    to8.V();
                } else {
                    C1854Rv0 E2 = M03.E();
                    String g3 = p13.g(R.string.settings_safety_common_delete, to8);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(E2, g3, null, C1589Ph.c().q, to8, 0, 4);
                }
                return c0589Fq2;
            case 8:
                TO to9 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to9.F()) {
                    to9.V();
                } else {
                    AbstractC2020Tk2.b("daily production report", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to9, 6, 0, 131070);
                }
                return c0589Fq2;
            case 9:
                TO to10 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to10.F()) {
                    to10.V();
                } else {
                    AbstractC2020Tk2.b("Daily Report {date}\nShift: {shift}\nProduction: {production} MT\nRemarks: {remarks}", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to10, 6, 0, 131070);
                }
                return c0589Fq2;
            case 10:
                TO to11 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to11.F()) {
                    to11.V();
                } else {
                    C1854Rv0 c1854Rv0 = OZ2.a;
                    if (c1854Rv0 == null) {
                        C1750Qv0 c1750Qv0 = new C1750Qv0("Filled.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i = AbstractC8936yt2.a;
                        L62 l62 = new L62(ZK.b);
                        C0622Fz d = AbstractC5894mj.d(19.0f, 6.41f, 17.59f, 5.0f);
                        d.j(12.0f, 10.59f);
                        d.j(6.41f, 5.0f);
                        d.j(5.0f, 6.41f);
                        d.j(10.59f, 12.0f);
                        d.j(5.0f, 17.59f);
                        d.j(6.41f, 19.0f);
                        d.j(12.0f, 13.41f);
                        d.j(17.59f, 19.0f);
                        d.j(19.0f, 17.59f);
                        d.j(13.41f, 12.0f);
                        d.e();
                        C1750Qv0.a(c1750Qv0, d.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                        c1854Rv0 = c1750Qv0.b();
                        OZ2.a = c1854Rv0;
                    }
                    AbstractC0699Gs0.a(c1854Rv0, p13.g(R.string.shell_study_close, to11), null, AbstractC6519pD2.c, to11, 3072, 4);
                }
                return c0589Fq2;
            case 11:
                TO to12 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to12.F()) {
                    to12.V();
                }
                return c0589Fq2;
            case 12:
                TO to13 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to13.F()) {
                    to13.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_yaad_edit_title, to13), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to13, 0, 0, 131070);
                }
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                TO to14 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to14.F()) {
                    to14.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_yaad_delete_title, to14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to14, 0, 0, 131070);
                }
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                TO to15 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to15.F()) {
                    to15.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.shell_yaad_delete_title, to15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to15, 0, 0, 131070);
                }
                return c0589Fq2;
            case 15:
                ((Number) obj2).intValue();
                ((KO) obj).getClass();
                return c0589Fq2;
            case 16:
                ((UD0) ((KO) obj)).a0((I61) obj2);
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                ((UD0) ((KO) obj)).b0((InterfaceC0216Cb1) obj2);
                return c0589Fq2;
            case TYPE_SINT64_VALUE:
                InterfaceC3059bP interfaceC3059bP = (InterfaceC3059bP) obj2;
                UD0 ud0 = (UD0) ((KO) obj);
                ud0.h0 = interfaceC3059bP;
                C3356ca2 c3356ca2 = AbstractC3560dP.f;
                C3181bt1 c3181bt1 = (C3181bt1) interfaceC3059bP;
                c3181bt1.getClass();
                ud0.X((PW) AbstractC8716y03.b(c3181bt1, c3356ca2));
                ud0.Y((HD0) AbstractC8716y03.b(c3181bt1, AbstractC3560dP.l));
                ud0.c0((InterfaceC5194jv2) AbstractC8716y03.b(c3181bt1, AbstractC3560dP.q));
                AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) ud0.j0.f;
                if ((abstractC0112Bb1.Q & 32768) != 0) {
                    while (abstractC0112Bb1 != null) {
                        if ((abstractC0112Bb1.P & 32768) != 0) {
                            AbstractC9091zW abstractC9091zW = abstractC0112Bb1;
                            ?? r8 = 0;
                            while (abstractC9091zW != 0) {
                                if (abstractC9091zW instanceof ZO) {
                                    AbstractC0112Bb1 abstractC0112Bb12 = ((AbstractC0112Bb1) ((ZO) abstractC9091zW)).N;
                                    if (abstractC0112Bb12.Z) {
                                        AbstractC9133zg1.d(abstractC0112Bb12);
                                    } else {
                                        abstractC0112Bb12.W = true;
                                    }
                                } else if ((abstractC9091zW.P & 32768) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                                    AbstractC0112Bb1 abstractC0112Bb13 = abstractC9091zW.b0;
                                    int i2 = 0;
                                    abstractC9091zW = abstractC9091zW;
                                    r8 = r8;
                                    while (abstractC0112Bb13 != null) {
                                        if ((abstractC0112Bb13.P & 32768) != 0) {
                                            i2++;
                                            r8 = r8;
                                            if (i2 == 1) {
                                                abstractC9091zW = abstractC0112Bb13;
                                            } else {
                                                if (r8 == 0) {
                                                    r8 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                }
                                                if (abstractC9091zW != 0) {
                                                    r8.c(abstractC9091zW);
                                                    abstractC9091zW = 0;
                                                }
                                                r8.c(abstractC0112Bb13);
                                            }
                                        }
                                        abstractC0112Bb13 = abstractC0112Bb13.S;
                                        abstractC9091zW = abstractC9091zW;
                                        r8 = r8;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                abstractC9091zW = AbstractC4793iJ2.b(r8);
                            }
                        }
                        if ((abstractC0112Bb1.Q & 32768) != 0) {
                            abstractC0112Bb1 = abstractC0112Bb1.S;
                        }
                    }
                }
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                InterfaceC5079jT interfaceC5079jT = (InterfaceC5079jT) obj2;
                InterfaceC5580lT f02 = ((InterfaceC5580lT) obj).f0(interfaceC5079jT.getKey());
                F30 f30 = F30.N;
                if (f02 == f30) {
                    return interfaceC5079jT;
                }
                C7363sb1 c7363sb1 = C7363sb1.f0;
                ES es = (ES) f02.P(c7363sb1);
                if (es == null) {
                    bl = new BL(f02, interfaceC5079jT);
                } else {
                    InterfaceC5580lT f03 = f02.f0(c7363sb1);
                    if (f03 == f30) {
                        return new BL(interfaceC5079jT, es);
                    }
                    bl = new BL(new BL(f03, interfaceC5079jT), es);
                }
                return bl;
            case 20:
                return ((InterfaceC5580lT) obj).I((InterfaceC5079jT) obj2);
            case 21:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 22:
                return 0;
            case 23:
                C6002n91 c6002n91 = (C6002n91) obj;
                Throwable th = (Throwable) obj2;
                if (th == null) {
                    th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                ((NL) c6002n91.b).t0(th);
                return c0589Fq2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return (EnumC5469l10) ((C3419cq1) ((C5218k10) obj2).a.g).getValue();
            case 25:
                long longValue = ((Number) obj).longValue();
                ((Number) obj2).longValue();
                M92 m92 = Y80.i;
                Q80 q80 = new Q80(longValue, 246892L);
                m92.getClass();
                m92.j(null, q80);
                return c0589Fq2;
            case 26:
                return Boolean.valueOf(TX2.b(obj, obj2));
            case 27:
                ((Number) obj2).intValue();
                return new C2430Xj0(AbstractC2851aZ2.a(1));
            case 28:
                QE0 qe0 = (QE0) obj2;
                return TK.m(Integer.valueOf(qe0.b.a()), Integer.valueOf(qe0.b.b()));
            default:
                JF0 jf0 = (JF0) obj2;
                return TK.m(Integer.valueOf(jf0.d.a()), Integer.valueOf(jf0.d.b()));
        }
    }
}
