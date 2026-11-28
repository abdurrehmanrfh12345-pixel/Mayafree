package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Size;

/* renamed from: Pu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1643Pu1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ Uri T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1643Pu1(Context context, Uri uri, long j, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = uri;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1643Pu1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1643Pu1 c1643Pu1 = new C1643Pu1(this.S, this.T, this.U, cs);
        c1643Pu1.R = obj;
        return c1643Pu1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        Uri uri = this.T;
        long j = this.U;
        try {
            int i = Build.VERSION.SDK_INT;
            Context context = this.S;
            Bitmap loadThumbnail = i >= 29 ? context.getContentResolver().loadThumbnail(uri, new Size(320, 320), null) : MediaStore.Images.Thumbnails.getThumbnail(context.getContentResolver(), j, 1, null);
            rk1 = loadThumbnail != null ? new C4109fb(loadThumbnail) : null;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
