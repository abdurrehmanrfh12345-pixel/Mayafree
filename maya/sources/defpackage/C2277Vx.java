package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.os.Build;
import android.provider.MediaStore;

/* renamed from: Vx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2277Vx extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C3699dy S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2277Vx(C3699dy c3699dy, String str, CS cs) {
        super(2, cs);
        this.S = c3699dy;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2277Vx) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2277Vx(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str = this.T;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C3699dy c3699dy = this.S;
        if (i == 0) {
            LX2.c(obj);
            if (c3699dy.b != null) {
                return new C1134Kx("Recording pehle se chal rahi hai — 'stop' bolo to save kar dun.", null, false);
            }
            this.R = 1;
            obj = C3699dy.a(c3699dy, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        EC1 ec1 = (EC1) obj;
        if (ec1 == null) {
            c3699dy.getClass();
            return new C1134Kx("Camera service nahi mil paayi — is phone pe camera abhi available nahi hai.", null, false);
        }
        C1237Lx c1237Lx = new C1237Lx(0);
        c1237Lx.O.g(EnumC6037nI0.R);
        C1961Sw c1961Sw = EF1.f0;
        C4526hF2 a = C7401sl.a();
        WW i2 = WW.i(C0254Cl.d);
        C2645Zl c2645Zl = (C2645Zl) a.O;
        if (c2645Zl == null) {
            throw new IllegalStateException("Property \"videoSpec\" has not been set");
        }
        C1476Oe2 c1476Oe2 = new C1476Oe2(6);
        c1476Oe2.O = c2645Zl.a;
        c1476Oe2.P = c2645Zl.b;
        c1476Oe2.Q = c2645Zl.c;
        c1476Oe2.R = Integer.valueOf(c2645Zl.d);
        c1476Oe2.O = i2;
        a.O = c1476Oe2.j();
        EF1 ef1 = new EF1(a.g(), c1961Sw, c1961Sw);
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
            c3699dy.e = null;
            c3699dy.f = false;
            c3699dy.c = c1237Lx;
            c3699dy.d = ec1;
            c3699dy.b = new C6484p5(context, ef1, n).C(RQ2.c(context), new C2173Ux(c3699dy, 0));
            return new C1134Kx(C3699dy.d(str).concat(" camera se video recording START 🎥 — 'recording stop karo' bologe tab save kar dungi."), null, true);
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
