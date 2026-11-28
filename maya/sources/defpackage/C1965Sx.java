package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.os.Build;
import android.provider.MediaStore;

/* renamed from: Sx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1965Sx extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public Object S;
    public C1237Lx T;
    public NL U;
    public HF1 V;
    public UG1 W;
    public int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ C3699dy Z;
    public final /* synthetic */ String a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1965Sx(int i, C3699dy c3699dy, String str, CS cs) {
        super(2, cs);
        this.Y = i;
        this.Z = c3699dy;
        this.a0 = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1965Sx) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1965Sx(this.Y, this.Z, this.a0, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0186 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object, UG1] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        int l;
        Object a;
        EC1 ec1;
        C1237Lx c1237Lx;
        NL a2;
        HF1 C;
        UG1 ug1;
        C0652Gg1 c0652Gg1;
        C1861Rx c1861Rx;
        UG1 ug12;
        C0652Gg1 c0652Gg12;
        C1861Rx c1861Rx2;
        int i;
        UG1 ug13;
        C1748Qu2 c1748Qu2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.X;
        String str = this.a0;
        C3699dy c3699dy = this.Z;
        if (i2 == 0) {
            LX2.c(obj);
            l = BU2.l(this.Y, 1, 60);
            this.R = l;
            this.X = 1;
            a = C3699dy.a(c3699dy, this);
            if (a == enumC7579tT) {
                return enumC7579tT;
            }
        } else if (i2 == 1) {
            l = this.R;
            LX2.c(obj);
            a = obj;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th = (Throwable) this.S;
                    LX2.c(obj);
                    throw th;
                }
                i = this.R;
                ug13 = (UG1) this.S;
                LX2.c(obj);
                c1748Qu2 = (C1748Qu2) ug13.N;
                if (c1748Qu2 != null) {
                    return new C1134Kx("Video save hua ya nahi, confirm nahi kar paayi — gallery me dekh lo.", null, false);
                }
                if (c1748Qu2.c != 0) {
                    return new C1134Kx("Video record karte waqt kuch gadbad ho gayi.", null, false);
                }
                c3699dy.getClass();
                return new C1134Kx(IB0.g(i, C3699dy.d(str), " camera se ", " second ka video record karke gallery (Movies/Maya) me save kar diya 🎥"), c1748Qu2.b.a.toString(), true);
            }
            l = this.R;
            UG1 ug14 = this.W;
            C = this.V;
            a2 = this.U;
            c1237Lx = this.T;
            ec1 = (EC1) this.S;
            try {
                LX2.c(obj);
                ug12 = ug14;
                HF1 hf1 = C;
                NL nl = a2;
                C1237Lx c1237Lx2 = c1237Lx;
                EC1 ec12 = ec1;
                c0652Gg12 = C0652Gg1.O;
                c1861Rx2 = new C1861Rx(hf1, ug12, this.Z, ec12, c1237Lx2, nl, null);
                this.S = ug12;
                this.T = null;
                this.U = null;
                this.V = null;
                this.W = null;
                this.R = l;
                this.X = 3;
                if (KX2.h(c0652Gg12, c1861Rx2, this) != enumC7579tT) {
                    return enumC7579tT;
                }
                i = l;
                ug13 = ug12;
                c1748Qu2 = (C1748Qu2) ug13.N;
                if (c1748Qu2 != null) {
                }
            } catch (Throwable th2) {
                th = th2;
                ug1 = ug14;
                HF1 hf12 = C;
                NL nl2 = a2;
                C1237Lx c1237Lx3 = c1237Lx;
                EC1 ec13 = ec1;
                c0652Gg1 = C0652Gg1.O;
                c1861Rx = new C1861Rx(hf12, ug1, this.Z, ec13, c1237Lx3, nl2, null);
                this.S = th;
                this.T = null;
                this.U = null;
                this.V = null;
                this.W = null;
                this.X = 4;
                if (KX2.h(c0652Gg1, c1861Rx, this) != enumC7579tT) {
                    return enumC7579tT;
                }
                throw th;
            }
        }
        ec1 = (EC1) a;
        if (ec1 == null) {
            c3699dy.getClass();
            return new C1134Kx("Camera service nahi mil paayi — is phone pe camera abhi available nahi hai.", null, false);
        }
        c1237Lx = new C1237Lx(0);
        c1237Lx.O.g(EnumC6037nI0.R);
        C1961Sw c1961Sw = EF1.f0;
        C4526hF2 a3 = C7401sl.a();
        WW i3 = WW.i(C0254Cl.d);
        C2645Zl c2645Zl = (C2645Zl) a3.O;
        if (c2645Zl == null) {
            throw new IllegalStateException("Property \"videoSpec\" has not been set");
        }
        C1476Oe2 c1476Oe2 = new C1476Oe2(6);
        c1476Oe2.O = c2645Zl.a;
        c1476Oe2.P = c2645Zl.b;
        c1476Oe2.Q = c2645Zl.c;
        c1476Oe2.R = Integer.valueOf(c2645Zl.d);
        c1476Oe2.O = i3;
        a3.O = c1476Oe2.j();
        EF1 ef1 = new EF1(a3.g(), c1961Sw, c1961Sw);
        C0397Du2 K = C0397Du2.K(ef1);
        try {
            ec1.e();
            ec1.a(c1237Lx, C3699dy.b(c3699dy, str), K);
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", AT0.i("Maya_", C3699dy.c(c3699dy), "_", C3699dy.d(str), ".mp4"));
            contentValues.put("mime_type", "video/mp4");
            if (Build.VERSION.SDK_INT >= 29) {
                contentValues.put("relative_path", "Movies/Maya");
            }
            Context context = c3699dy.a;
            C2258Vs0 c2258Vs0 = new C2258Vs0(context.getContentResolver(), MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
            ((C6484p5) c2258Vs0.O).f = contentValues;
            C4744i71 n = c2258Vs0.n();
            a2 = AbstractC6717q03.a();
            C = new C6484p5(context, ef1, n).C(RQ2.c(context), new C1653Px(a2, 0));
            ?? obj2 = new Object();
            long j = l * 1000;
            try {
                this.S = ec1;
                this.T = c1237Lx;
                this.U = a2;
                this.V = C;
                this.W = obj2;
                this.R = l;
                this.X = 2;
                ug12 = obj2;
                if (AbstractC4040fJ2.d(j, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                HF1 hf13 = C;
                NL nl3 = a2;
                C1237Lx c1237Lx22 = c1237Lx;
                EC1 ec122 = ec1;
                c0652Gg12 = C0652Gg1.O;
                c1861Rx2 = new C1861Rx(hf13, ug12, this.Z, ec122, c1237Lx22, nl3, null);
                this.S = ug12;
                this.T = null;
                this.U = null;
                this.V = null;
                this.W = null;
                this.R = l;
                this.X = 3;
                if (KX2.h(c0652Gg12, c1861Rx2, this) != enumC7579tT) {
                }
            } catch (Throwable th3) {
                th = th3;
                ug1 = obj2;
                HF1 hf122 = C;
                NL nl22 = a2;
                C1237Lx c1237Lx32 = c1237Lx;
                EC1 ec132 = ec1;
                c0652Gg1 = C0652Gg1.O;
                c1861Rx = new C1861Rx(hf122, ug1, this.Z, ec132, c1237Lx32, nl22, null);
                this.S = th;
                this.T = null;
                this.U = null;
                this.V = null;
                this.W = null;
                this.X = 4;
                if (KX2.h(c0652Gg1, c1861Rx, this) != enumC7579tT) {
                }
            }
        } catch (Exception e) {
            c1237Lx.c();
            c3699dy.getClass();
            String d = C3699dy.d(str);
            String message = e.getMessage();
            if (message == null) {
                message = "unknown";
            }
            return new C1134Kx(AbstractC2628Zg2.l(d, " camera khul nahi paya (", message, ")."), null, false);
        }
    }
}
