package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.os.Build;
import android.provider.MediaStore;

/* renamed from: Xx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2485Xx extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3699dy R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2485Xx(C3699dy c3699dy, String str, CS cs) {
        super(2, cs);
        this.R = c3699dy;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2485Xx) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2485Xx(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C3699dy c3699dy = this.R;
        C0397Du2 c0397Du2 = c3699dy.k;
        if (c0397Du2 == null) {
            return new C1134Kx("Camera ready nahi hai.", null, false);
        }
        if (c3699dy.l != null) {
            return new C1134Kx("Recording pehle se chal rahi hai.", null, false);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", AT0.i("Maya_", C3699dy.c(c3699dy), "_", C3699dy.d(this.S), ".mp4"));
        contentValues.put("mime_type", "video/mp4");
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("relative_path", "Movies/Maya");
        }
        Context context = c3699dy.a;
        C2258Vs0 c2258Vs0 = new C2258Vs0(context.getContentResolver(), MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
        ((C6484p5) c2258Vs0.O).f = contentValues;
        C4744i71 n = c2258Vs0.n();
        c3699dy.m = null;
        c3699dy.n = false;
        EF1 ef1 = (EF1) c0397Du2.H();
        ef1.getClass();
        c3699dy.l = new C6484p5(context, ef1, n).C(RQ2.c(context), new C2173Ux(c3699dy, 1));
        return new C1134Kx("Recording start 🎥", null, true);
    }
}
