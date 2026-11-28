package defpackage;

import android.content.Context;
import java.io.File;

/* loaded from: classes.dex */
public final class T60 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T60(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((T60) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new T60(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean j;
        LX2.c(obj);
        Context context = this.R;
        synchronized (VJ2.a) {
            try {
                File file = new File(context.getApplicationContext().getFilesDir(), "face_lock");
                file.mkdirs();
                File file2 = new File(file, "photos");
                file2.mkdirs();
                File[] listFiles = file2.listFiles();
                if (listFiles != null) {
                    for (File file3 : listFiles) {
                        file3.delete();
                    }
                }
                File file4 = new File(context.getApplicationContext().getFilesDir(), "face_lock");
                file4.mkdirs();
                j = AbstractC4084fU2.j(new File(file4, "attempts.json"), VX2.b(H30.N));
            } catch (Throwable th) {
                throw th;
            }
        }
        return Boolean.valueOf(j);
    }
}
