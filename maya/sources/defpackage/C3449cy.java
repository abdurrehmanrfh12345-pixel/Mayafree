package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.os.Build;
import android.provider.MediaStore;

/* renamed from: cy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3449cy extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public EC1 R;
    public C1237Lx S;
    public int T;
    public final /* synthetic */ C3699dy U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3449cy(C3699dy c3699dy, String str, CS cs) {
        super(2, cs);
        this.U = c3699dy;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3449cy) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3449cy(this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EC1 ec1;
        C1237Lx c1237Lx;
        String str = this.V;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        C3699dy c3699dy = this.U;
        if (i == 0) {
            LX2.c(obj);
            this.T = 1;
            obj = C3699dy.a(c3699dy, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c1237Lx = this.S;
                ec1 = this.R;
                LX2.c(obj);
                C1134Kx c1134Kx = (C1134Kx) obj;
                ec1.e();
                c1237Lx.c();
                return c1134Kx;
            }
            LX2.c(obj);
        }
        EC1 ec12 = (EC1) obj;
        if (ec12 == null) {
            c3699dy.getClass();
            return new C1134Kx("Camera service nahi mil paayi — is phone pe camera abhi available nahi hai.", null, false);
        }
        C1237Lx c1237Lx2 = new C1237Lx(0);
        c1237Lx2.O.g(EnumC6037nI0.R);
        C1322Ms0 c1322Ms0 = new C1322Ms0(1);
        c1322Ms0.b.p(C3931et0.O, 1);
        C3680dt0 d = c1322Ms0.d();
        try {
            ec12.e();
            ec12.a(c1237Lx2, C3699dy.b(c3699dy, str), d);
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", AT0.i("Maya_", C3699dy.c(c3699dy), "_", C3699dy.d(str), ".jpg"));
            contentValues.put("mime_type", "image/jpeg");
            if (Build.VERSION.SDK_INT >= 29) {
                contentValues.put("relative_path", "Pictures/Maya");
            }
            Context context = c3699dy.a;
            C1476Oe2 c1476Oe2 = new C1476Oe2(context.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            this.R = ec12;
            this.S = c1237Lx2;
            this.T = 2;
            C1865Ry c1865Ry = new C1865Ry(1, UX2.b(this));
            c1865Ry.w();
            d.H(c1476Oe2, RQ2.c(context), new C4526hF2(c1865Ry, c3699dy, str, 11));
            Object u = c1865Ry.u();
            if (u == enumC7579tT) {
                return enumC7579tT;
            }
            ec1 = ec12;
            obj = u;
            c1237Lx = c1237Lx2;
            C1134Kx c1134Kx2 = (C1134Kx) obj;
            ec1.e();
            c1237Lx.c();
            return c1134Kx2;
        } catch (Exception e) {
            c1237Lx2.c();
            c3699dy.getClass();
            String d2 = C3699dy.d(str);
            String message = e.getMessage();
            if (message == null) {
                message = "unknown";
            }
            return new C1134Kx(AbstractC2628Zg2.l(d2, " camera khul nahi paya (", message, ")."), null, false);
        }
    }
}
