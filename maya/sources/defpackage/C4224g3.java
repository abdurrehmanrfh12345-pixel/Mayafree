package defpackage;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* renamed from: g3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4224g3 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4224g3(TO to, C4511hC c4511hC, C5971n12 c5971n12, AbstractC0324Dc1 abstractC0324Dc1) {
        super(0);
        this.O = 14;
        this.P = to;
        this.Q = c4511hC;
        this.R = c5971n12;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2;
        I62 i62;
        int i = 0;
        switch (this.O) {
            case 0:
                ((InterfaceC0439Ef0) this.P).a();
                if (((EnumC7975v3) this.Q) == EnumC7975v3.O) {
                    ((InterfaceC0543Ff0) this.R).l(EnumC7725u3.O);
                }
                return C0589Fq2.a;
            case 1:
                try {
                    SecretKey a = C2740a8.a((C2740a8) this.P);
                    if (a == null) {
                        return null;
                    }
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher.init(1, a);
                    cipher.updateAAD((byte[]) this.Q);
                    byte[] doFinal = cipher.doFinal(((String) this.R).getBytes(GC.a));
                    byte[] iv = cipher.getIV();
                    if (iv != null && iv.length == 12) {
                        return Base64.encodeToString(AbstractC6140ni.D(iv, doFinal), 2);
                    }
                    return null;
                } catch (Exception unused) {
                    return null;
                }
            case 2:
                C2663Zp1 c2663Zp1 = (C2663Zp1) this.Q;
                if (c2663Zp1.h() <= 1 || ((Boolean) ((InterfaceC1367Nd1) this.R).getValue()).booleanValue()) {
                    ((InterfaceC0439Ef0) this.P).a();
                } else {
                    AbstractC4244g8.o(-1, c2663Zp1);
                }
                return C0589Fq2.a;
            case 3:
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.R;
                EnumC6148nk enumC6148nk = (EnumC6148nk) interfaceC1367Nd1.getValue();
                EnumC6148nk enumC6148nk2 = (EnumC6148nk) this.P;
                if (enumC6148nk != enumC6148nk2) {
                    interfaceC1367Nd1.setValue(enumC6148nk2);
                    ((C6648pk) this.Q).a.edit().putString("volume", enumC6148nk2.N).apply();
                }
                return C0589Fq2.a;
            case 4:
                C6648pk c6648pk = (C6648pk) this.P;
                c6648pk.a.edit().remove("log").apply();
                ((InterfaceC1367Nd1) this.Q).setValue(c6648pk.i());
                c6648pk.m();
                ((InterfaceC1367Nd1) this.R).setValue(Integer.valueOf(c6648pk.a.getInt("total_today", 0)));
                return C0589Fq2.a;
            case 5:
                InterfaceC5352kY1 interfaceC5352kY1 = ((C0262Cn) this.Q).d0;
                WD0 wd0 = (WD0) this.R;
                ((UG1) this.P).N = interfaceC5352kY1.j(wd0.N.d(), wd0.getLayoutDirection(), wd0);
                return C0589Fq2.a;
            case 6:
                C3425cs c3425cs = (C3425cs) this.Q;
                WF1 Q0 = C3425cs.Q0(c3425cs, (GD0) this.R, (InterfaceC0439Ef0) this.P);
                if (Q0 == null) {
                    return null;
                }
                C7321sR c7321sR = c3425cs.a0;
                if (!C0411Dy0.a(c7321sR.i0, 0L)) {
                    return Q0.l(c7321sR.U0(Q0, c7321sR.i0) ^ (-9223372034707292160L));
                }
                throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.".toString());
            case 7:
                Set set = BrowserActivity.p0;
                Boolean bool = Boolean.FALSE;
                ((InterfaceC1367Nd1) this.Q).setValue(bool);
                ((InterfaceC1367Nd1) this.R).setValue(bool);
                I62 i622 = (I62) this.P;
                if (i622 != null) {
                    ((BW) i622).a();
                }
                return C0589Fq2.a;
            case 8:
                Set set2 = BrowserActivity.p0;
                ((BrowserActivity) this.Q).x((C8679xs) this.R);
                ((InterfaceC0439Ef0) this.P).a();
                return C0589Fq2.a;
            case 9:
                AbstractC4606hZ2 abstractC4606hZ2 = ((C2756aC) this.P).b;
                List list = (List) this.Q;
                if (abstractC4606hZ2 != null) {
                    list = abstractC4606hZ2.b((String) this.R, list);
                }
                ArrayList arrayList = new ArrayList(UK.t(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((X509Certificate) ((Certificate) it.next()));
                }
                return arrayList;
            case 10:
                ((InterfaceC1367Nd1) this.Q).setValue((FS) this.P);
                ((InterfaceC1367Nd1) this.R).setValue(Boolean.FALSE);
                return C0589Fq2.a;
            case 11:
                J92 j92 = (J92) this.P;
                if (((CD) j92.getValue()).b || ((CD) j92.getValue()).o != null) {
                    GZ2.m(1, (C2663Zp1) this.Q);
                } else {
                    ((InterfaceC1367Nd1) this.R).setValue(Boolean.TRUE);
                }
                return C0589Fq2.a;
            case 12:
                OH oh = (OH) this.P;
                String str = ((FI) ((InterfaceC1367Nd1) this.Q).getValue()).a;
                oh.getClass();
                try {
                    C3841eW2 c3841eW2 = OH.d;
                    C3841eW2.o(oh.a, str).delete();
                } catch (Throwable unused2) {
                }
                OH.f++;
                ((C2663Zp1) this.R).i(((C2663Zp1) this.R).h() + 1);
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                FI fi = (FI) ((InterfaceC1367Nd1) this.R).getValue();
                OH oh2 = (OH) this.P;
                InterfaceC0959Jf0 interfaceC0959Jf0 = oh2.c;
                if (interfaceC0959Jf0 != null) {
                    String str2 = fi.a;
                    String str3 = (String) this.Q;
                    interfaceC0959Jf0.j(str2, str3);
                    OH.d.B(oh2.a, str2, AbstractC1815Rl1.g("Theek hai - build shuru kar di: \"", AbstractC1564Pa2.p0(120, str3), "\". Live tab dekho."));
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                TO to = (TO) this.P;
                PO po = to.L;
                C4511hC c4511hC = (C4511hC) this.Q;
                C5971n12 c5971n12 = (C5971n12) this.R;
                C4511hC c4511hC2 = po.b;
                try {
                    po.b = c4511hC;
                    C5971n12 c5971n122 = to.F;
                    int[] iArr = to.n;
                    C0123Be0 c0123Be0 = to.u;
                    to.n = null;
                    to.u = null;
                    try {
                        to.F = c5971n12;
                        boolean z = po.e;
                        try {
                            po.e = false;
                            throw null;
                        } catch (Throwable th) {
                            po.e = z;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        to.F = c5971n122;
                        to.n = iArr;
                        to.u = c0123Be0;
                        throw th2;
                    }
                } catch (Throwable th3) {
                    po.b = c4511hC2;
                    throw th3;
                }
            case 15:
                String str4 = ((YP) this.R).a;
                ((WP) this.Q).a.f(str4);
                File file = W5.a;
                AbstractC8195vw.v("CONNECTOR ", str4, " disconnected");
                ((InterfaceC0439Ef0) this.P).a();
                return C0589Fq2.a;
            case 16:
                C7321sR c7321sR2 = (C7321sR) this.P;
                C2253Vr c2253Vr = c7321sR2.e0;
                while (true) {
                    boolean m = c2253Vr.a.m();
                    c0589Fq2 = C0589Fq2.a;
                    if (m) {
                        C2199Vd1 c2199Vd1 = c2253Vr.a;
                        if (c2199Vd1.l()) {
                            throw new NoSuchElementException("MutableVector is empty.");
                        }
                        WF1 wf1 = (WF1) ((C6572pR) c2199Vd1.N[c2199Vd1.P - 1]).a.a();
                        if (wf1 == null ? true : c7321sR2.S0(wf1, c7321sR2.i0)) {
                            ((C6572pR) c2199Vd1.o(c2199Vd1.P - 1)).b.k(c0589Fq2);
                        }
                    }
                }
                if (c7321sR2.h0) {
                    WF1 R0 = c7321sR2.R0();
                    if (R0 != null && c7321sR2.S0(R0, c7321sR2.i0)) {
                        c7321sR2.h0 = false;
                    }
                }
                ((C0385Dr2) this.Q).e = C7321sR.Q0(c7321sR2, (InterfaceC4428gs) this.R);
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                ((InterfaceC0439Ef0) this.P).a();
                if (TX2.b((String) this.Q, "PrimaryEditable") && (i62 = (I62) this.R) != null) {
                    ((BW) i62).b();
                }
                return Boolean.TRUE;
            case TYPE_SINT64_VALUE:
                C7996v80 c7996v80 = (C7996v80) this.P;
                EnumC7246s80 enumC7246s80 = (EnumC7246s80) this.Q;
                c7996v80.a.edit().putBoolean("lock_" + enumC7246s80.N, true).apply();
                C8246w80 c8246w80 = C8246w80.a;
                String str5 = enumC7246s80.N;
                synchronized (c8246w80) {
                    C8246w80.e(Long.MAX_VALUE, str5);
                }
                synchronized (c8246w80) {
                    C8246w80.e(Long.MAX_VALUE, "settings");
                }
                C2663Zp1 c2663Zp12 = (C2663Zp1) this.R;
                HP2.d(c2663Zp12.h() + 1, c2663Zp12);
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7996v80 c7996v802 = (C7996v80) this.P;
                AbstractC4244g8.p(c7996v802.a, "app_lock_on", true);
                synchronized (C8246w80.a) {
                    C8246w80.e(Long.MAX_VALUE, "settings");
                }
                C2663Zp1 c2663Zp13 = (C2663Zp1) this.Q;
                HP2.d(c2663Zp13.h() + 1, c2663Zp13);
                if (c7996v802.a().isEmpty()) {
                    ((InterfaceC1367Nd1) this.R).setValue(Boolean.TRUE);
                }
                return C0589Fq2.a;
            case 20:
                try {
                    ((Context) this.Q).startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", (String) this.P), (String) this.R).addFlags(268435456));
                } catch (Throwable unused3) {
                }
                return C0589Fq2.a;
            case 21:
                ZD0 zd0 = (ZD0) this.P;
                C3016bE0 c3016bE0 = zd0.l0;
                c3016bE0.j = 0;
                C2199Vd1 v = c3016bE0.a.v();
                int i2 = v.P;
                if (i2 > 0) {
                    Object[] objArr = v.N;
                    int i3 = 0;
                    do {
                        ZD0 zd02 = ((UD0) objArr[i3]).k0.s;
                        zd02.T = zd02.U;
                        zd02.U = Reader.READ_DONE;
                        if (zd02.V == 2) {
                            zd02.V = 3;
                        }
                        i3++;
                    } while (i3 < i2);
                }
                C3016bE0 c3016bE02 = zd0.l0;
                C2199Vd1 v2 = c3016bE02.a.v();
                int i4 = v2.P;
                if (i4 > 0) {
                    Object[] objArr2 = v2.N;
                    int i5 = 0;
                    do {
                        ((UD0) objArr2[i5]).k0.s.e0.d = false;
                        i5++;
                    } while (i5 < i4);
                }
                AbstractC8552xM0 abstractC8552xM0 = zd0.l().z0;
                C3016bE0 c3016bE03 = (C3016bE0) this.R;
                if (abstractC8552xM0 != null) {
                    boolean z2 = abstractC8552xM0.U;
                    List n = c3016bE03.a.n();
                    int size = n.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        AbstractC8552xM0 X0 = ((AbstractC8883yg1) ((UD0) n.get(i6)).j0.d).X0();
                        if (X0 != null) {
                            X0.U = z2;
                        }
                    }
                }
                ((AbstractC8552xM0) this.Q).I0().d();
                if (zd0.l().z0 != null) {
                    List n2 = c3016bE03.a.n();
                    int size2 = n2.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        AbstractC8552xM0 X02 = ((AbstractC8883yg1) ((UD0) n2.get(i7)).j0.d).X0();
                        if (X02 != null) {
                            X02.U = false;
                        }
                    }
                }
                UD0 ud0 = c3016bE02.a;
                C2199Vd1 v3 = ud0.v();
                int i8 = v3.P;
                if (i8 > 0) {
                    Object[] objArr3 = v3.N;
                    int i9 = 0;
                    do {
                        ZD0 zd03 = ((UD0) objArr3[i9]).k0.s;
                        int i10 = zd03.T;
                        int i11 = zd03.U;
                        if (i10 != i11 && i11 == Integer.MAX_VALUE) {
                            zd03.x0();
                        }
                        i9++;
                    } while (i9 < i8);
                }
                C2199Vd1 v4 = ud0.v();
                int i12 = v4.P;
                if (i12 > 0) {
                    Object[] objArr4 = v4.N;
                    do {
                        VD0 vd0 = ((UD0) objArr4[i]).k0.s.e0;
                        vd0.e = vd0.d;
                        i++;
                    } while (i < i12);
                }
                return C0589Fq2.a;
            case 22:
                C9024zF0 c9024zF0 = (C9024zF0) ((J92) this.P).getValue();
                JF0 jf0 = (JF0) this.Q;
                return new AF0(jf0, c9024zF0, (TE0) this.R, new C3874ef((C9204zy0) jf0.d.f.getValue(), c9024zF0));
            case 23:
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                C3160bo0.C((Context) this.Q, AbstractC5894mj.j(((VF0) this.R).c, " ke liye follow-up message likho"));
                ((InterfaceC0439Ef0) this.P).a();
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                Boolean bool2 = Boolean.TRUE;
                InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.Q;
                interfaceC1367Nd12.setValue(bool2);
                KX2.d((InterfaceC7329sT) this.P, null, 0, new CH0((C4536hI0) this.R, interfaceC1367Nd12, null), 3);
                return C0589Fq2.a;
            case 25:
                C4628hf0 c4628hf0 = (C4628hf0) this.Q;
                String str6 = c4628hf0.a;
                C7486t52 c7486t52 = (C7486t52) this.P;
                Object obj = c7486t52.get(str6);
                Boolean bool3 = Boolean.TRUE;
                if (!TX2.b(obj, bool3)) {
                    c7486t52.put(c4628hf0.a, bool3);
                    ((InterfaceC0543Ff0) this.R).l(c4628hf0);
                }
                return C0589Fq2.a;
            case 26:
                KX2.d((InterfaceC7329sT) this.P, null, 0, new JK0((C0204By1) this.Q, (C0623Fz0) this.R, null), 3);
                return C0589Fq2.a;
            case 27:
                ((InterfaceC0959Jf0) this.P).j(Integer.valueOf(((C2663Zp1) this.R).h()), (PM0) this.Q);
                return C0589Fq2.a;
            case 28:
                ((InterfaceC1367Nd1) this.Q).setValue((String) this.P);
                ((InterfaceC1367Nd1) this.R).setValue(null);
                return C0589Fq2.a;
            default:
                KX2.d((InterfaceC7329sT) this.P, null, 0, new DR0((C1221Lt) this.Q, (C8683xt) this.R, null), 3);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4224g3(C2824aT c2824aT, I62 i62) {
        super(0);
        this.O = 17;
        this.P = c2824aT;
        this.Q = "PrimaryNotEditable";
        this.R = i62;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4224g3(Object obj, Object obj2, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(0);
        this.O = i;
        this.Q = obj;
        this.R = obj2;
        this.P = interfaceC0439Ef0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4224g3(Object obj, Object obj2, Object obj3, int i) {
        super(0);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
    }
}
