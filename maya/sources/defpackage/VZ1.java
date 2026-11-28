package defpackage;

import android.content.Context;
import android.content.Intent;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public final class VZ1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VZ1(int i, Object obj, Object obj2) {
        super(0);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        Object rk1;
        long j;
        C2436Xk2 d;
        C7032rH0 c7032rH0;
        C2432Xj2 c2432Xj2;
        C9119zd c9119zd;
        C2432Xj2 c2432Xj22;
        H30 h30;
        C9119zd c9119zd2 = null;
        switch (this.O) {
            case 0:
                C9169zp1 c9169zp1 = AbstractC5466l02.a;
                ((InterfaceC1367Nd1) this.Q).setValue((C5856mZ1) this.P);
                return C0589Fq2.a;
            case 1:
                Object obj = C0589Fq2.a;
                Context context = (Context) this.P;
                try {
                    context.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", ((C8105vZ1) this.Q).b), AbstractC8320wQ2.h(context, R.string.toolsui_sites_share_link, new Object[0])).addFlags(268435456));
                    rk1 = obj;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (!(true ^ (rk1 instanceof RK1))) {
                    AbstractC5466l02.g(context, AbstractC8320wQ2.h(context, R.string.toolsui_sites_no_share, new Object[0]));
                }
                return obj;
            case 2:
                return new C8337wV((String) this.P, ((S82) this.Q).l);
            case 3:
                ((InterfaceC1367Nd1) this.Q).setValue((C4363gb2) this.P);
                return C0589Fq2.a;
            case 4:
                ((InterfaceC0543Ff0) this.P).l(Long.valueOf(((UJ0) this.Q).a));
                return C0589Fq2.a;
            case 5:
                long j2 = ((C0411Dy0) ((InterfaceC1367Nd1) this.Q).getValue()).a;
                C8900yk2 c8900yk2 = (C8900yk2) this.P;
                C7891ui1 i = c8900yk2.i();
                long j3 = 9205357640488583168L;
                if (i != null) {
                    C7032rH0 c7032rH02 = c8900yk2.d;
                    if (c7032rH02 != null && (c2432Xj22 = c7032rH02.a) != null) {
                        c9119zd2 = c2432Xj22.a;
                    }
                    if (c9119zd2 != null && c9119zd2.N.length() != 0) {
                        EnumC2230Vl0 enumC2230Vl0 = (EnumC2230Vl0) c8900yk2.p.getValue();
                        int i2 = enumC2230Vl0 == null ? -1 : AbstractC0149Bk2.a[enumC2230Vl0.ordinal()];
                        if (i2 != -1) {
                            if (i2 == 1 || i2 == 2) {
                                long j4 = c8900yk2.l().b;
                                int i3 = C4904il2.c;
                                j = j4 >> 32;
                            } else {
                                if (i2 != 3) {
                                    throw new RuntimeException();
                                }
                                long j5 = c8900yk2.l().b;
                                int i4 = C4904il2.c;
                                j = j5 & 4294967295L;
                            }
                            int i5 = (int) j;
                            C7032rH0 c7032rH03 = c8900yk2.d;
                            if (c7032rH03 != null && (d = c7032rH03.d()) != null && (c7032rH0 = c8900yk2.d) != null && (c2432Xj2 = c7032rH0.a) != null && (c9119zd = c2432Xj2.a) != null) {
                                int l = BU2.l(c8900yk2.b.g(i5), 0, c9119zd.N.length());
                                float e = C7891ui1.e(d.d(i.a));
                                C2332Wk2 c2332Wk2 = d.a;
                                int f = c2332Wk2.f(l);
                                float g = c2332Wk2.g(f);
                                float h = c2332Wk2.h(f);
                                float k = BU2.k(e, Math.min(g, h), Math.max(g, h));
                                if (C0411Dy0.a(j2, 0L) || Math.abs(e - k) <= ((int) (j2 >> 32)) / 2) {
                                    C2091Uc1 c2091Uc1 = c2332Wk2.b;
                                    float d2 = c2091Uc1.d(f);
                                    j3 = HO2.a(k, ((c2091Uc1.b(f) - d2) / 2) + d2);
                                }
                            }
                        }
                    }
                }
                return new C7891ui1(j3);
            case 6:
                C3419cq1 c3419cq1 = AbstractC4983j5.a;
                AbstractC4983j5.b((Context) this.P, (EnumC4655hm) this.Q);
                return C0589Fq2.a;
            case 7:
                C1589Ph c1589Ph = C1589Ph.a;
                C3419cq1 c3419cq12 = C1589Ph.b;
                O31 o31 = (O31) this.Q;
                c3419cq12.setValue(o31);
                C1589Ph.f((Context) this.P, "palette", o31.a);
                return C0589Fq2.a;
            case 8:
                C1589Ph c1589Ph2 = C1589Ph.a;
                C3419cq1 c3419cq13 = C1589Ph.c;
                SV0 sv0 = (SV0) this.Q;
                c3419cq13.setValue(sv0);
                C1589Ph.f((Context) this.P, "font", sv0.N);
                return C0589Fq2.a;
            case 9:
                C1589Ph c1589Ph3 = C1589Ph.a;
                C3419cq1 c3419cq14 = C1589Ph.d;
                Z51 z51 = (Z51) this.Q;
                c3419cq14.setValue(z51);
                C1589Ph.f((Context) this.P, "text_scale", z51.N);
                return C0589Fq2.a;
            case 10:
                C1589Ph c1589Ph4 = C1589Ph.a;
                C3419cq1 c3419cq15 = C1589Ph.f;
                Y51 y51 = (Y51) this.Q;
                c3419cq15.setValue(y51);
                C1589Ph.f((Context) this.P, "surface_style", y51.N);
                return C0589Fq2.a;
            case 11:
                C1589Ph c1589Ph5 = C1589Ph.a;
                C3419cq1 c3419cq16 = C1589Ph.e;
                PV0 pv0 = (PV0) this.Q;
                c3419cq16.setValue(pv0);
                C1589Ph.f((Context) this.P, "corners", pv0.N);
                return C0589Fq2.a;
            case 12:
                ((C0157Bm2) this.P).getClass();
                return new C8408wm2(C0157Bm2.d((List) this.Q));
            case TYPE_UINT32_VALUE:
                C0993Jn2 c0993Jn2 = (C0993Jn2) this.P;
                c0993Jn2.getClass();
                synchronized (C0993Jn2.d) {
                    h30 = H30.N;
                    c0993Jn2.i(h30);
                }
                ((InterfaceC1367Nd1) this.Q).setValue(h30);
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                ((C2360Wr2) this.P).i();
                ((InterfaceC0439Ef0) this.Q).a();
                return C0589Fq2.a;
            case 15:
                ((InterfaceC0543Ff0) this.P).l(((C3530dH1) this.Q).e);
                return C0589Fq2.a;
            case 16:
                ((L9) ((TG) this.P)).b(new C9119zd(6, ((C3530dH1) this.Q).e, null));
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                ((InterfaceC0543Ff0) this.P).l(((C6191nu2) this.Q).d);
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                ((InterfaceC0543Ff0) this.P).l((EnumC0392Dt1) this.Q);
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C5461kz2 h2 = C3706dz2.a.h((Context) this.P, false, C2955az2.P);
                C3706dz2.b.i(null);
                File file = W5.a;
                W5.c("WAKE health hint dismissed cause=" + ((EnumC4208fz2) this.Q).N + " n=" + h2.v);
                return C0589Fq2.a;
            case 20:
                ((InterfaceC1367Nd1) this.Q).setValue((DJ1) this.P);
                return C0589Fq2.a;
            case 21:
                ((InterfaceC1367Nd1) this.Q).setValue((VC1) this.P);
                return C0589Fq2.a;
            case 22:
                ((InterfaceC1367Nd1) this.Q).setValue((C4686ht2) this.P);
                return C0589Fq2.a;
            default:
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                String str = ((QO0) this.Q).b;
                Context context2 = (Context) this.P;
                C3160bo0.E(context2, new Intent(context2, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.PLAY_MACRO").putExtra("extra_text", str));
                return C0589Fq2.a;
        }
    }
}
