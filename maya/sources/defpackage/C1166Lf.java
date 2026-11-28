package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;

/* renamed from: Lf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1166Lf extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ byte[] S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1166Lf(Context context, byte[] bArr, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = bArr;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1166Lf) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1166Lf(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        C1581Pf c1581Pf = C1581Pf.a;
        Context context = this.R;
        byte[] bArr = this.S;
        try {
            File file = new File(context.getCacheDir(), "share");
            file.mkdirs();
            long currentTimeMillis = System.currentTimeMillis();
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (currentTimeMillis - file2.lastModified() > 3600000) {
                        try {
                            file2.delete();
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
            File file3 = new File(file, "edit_" + currentTimeMillis + "_" + C1581Pf.c.incrementAndGet() + ".jpg");
            AbstractC1250Ma0.n(file3, bArr);
            String packageName = context.getPackageName();
            StringBuilder sb = new StringBuilder();
            sb.append(packageName);
            sb.append(".fileprovider");
            rk1 = FileProvider.d(context, sb.toString(), file3);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        return (Uri) rk1;
    }
}
