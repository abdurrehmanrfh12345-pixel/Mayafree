package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.os.Build;
import android.provider.MediaStore;

/* renamed from: Tx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2069Tx extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C3699dy S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2069Tx(C3699dy c3699dy, String str, CS cs) {
        super(2, cs);
        this.S = c3699dy;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2069Tx) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2069Tx(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C3699dy c3699dy = this.S;
            C3680dt0 c3680dt0 = c3699dy.j;
            if (c3680dt0 == null) {
                return new C1134Kx("Camera ready nahi hai.", null, false);
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", AT0.i("Maya_", C3699dy.c(c3699dy), "_", C3699dy.d(this.T), ".jpg"));
            contentValues.put("mime_type", "image/jpeg");
            if (Build.VERSION.SDK_INT >= 29) {
                contentValues.put("relative_path", "Pictures/Maya");
            }
            Context context = c3699dy.a;
            C1476Oe2 c1476Oe2 = new C1476Oe2(context.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            this.R = 1;
            C1865Ry c1865Ry = new C1865Ry(1, UX2.b(this));
            c1865Ry.w();
            c3680dt0.H(c1476Oe2, RQ2.c(context), new C4804iM1(c1865Ry, 14));
            obj = c1865Ry.u();
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
