package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;

/* renamed from: pe1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6626pe1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6626pe1(CS cs, Context context, String str) {
        super(2, cs);
        this.R = context;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6626pe1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6626pe1(cs, this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        Context context = this.R;
        String str = this.S;
        try {
            if (AbstractC2396Xa2.u(str, "content://", false)) {
                rk1 = Uri.parse(str);
            } else {
                File file = new File(str);
                if (file.isFile()) {
                    File file2 = new File(context.getCacheDir(), "backups");
                    file2.mkdirs();
                    File file3 = new File(file2, "picture_" + file.getName());
                    AbstractC1250Ma0.e(file, file3, true);
                    rk1 = FileProvider.d(context, context.getPackageName() + ".fileprovider", file3);
                } else {
                    rk1 = null;
                }
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (Uri) (rk1 instanceof RK1 ? null : rk1);
    }
}
