package defpackage;

import android.os.Build;
import android.os.Environment;
import java.io.File;
import java.util.List;

/* renamed from: bJ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3035bJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C5540lJ S;
    public final /* synthetic */ FI T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3035bJ(C5540lJ c5540lJ, FI fi, CS cs) {
        super(2, cs);
        this.S = c5540lJ;
        this.T = fi;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3035bJ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3035bJ c3035bJ = new C3035bJ(this.S, this.T, cs);
        c3035bJ.R = obj;
        return c3035bJ;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        boolean isFile;
        LX2.c(obj);
        C5540lJ c5540lJ = this.S;
        JK jk = c5540lJ.b;
        FI fi = this.T;
        List<String> h = JK.h(jk, fi.a);
        if (h.isEmpty()) {
            return new OI("", 0, false);
        }
        StringBuilder sb = new StringBuilder("Maya Code/");
        String str = fi.a;
        sb.append(str);
        String sb2 = sb.toString();
        int i = 0;
        for (String str2 : h) {
            File file = new File(c5540lJ.b.d(str), str2);
            if (file.isFile()) {
                try {
                    if (Build.VERSION.SDK_INT >= 29) {
                        isFile = C5540lJ.c(c5540lJ, sb2, str2, file);
                    } else {
                        File file2 = new File(new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), sb2), str2);
                        File parentFile = file2.getParentFile();
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                        AbstractC1250Ma0.e(file, file2, true);
                        isFile = file2.isFile();
                    }
                    rk1 = Boolean.valueOf(isFile);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Object obj2 = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj2;
                }
                if (((Boolean) rk1).booleanValue()) {
                    i++;
                }
            }
        }
        return new OI(AbstractC5894mj.s("Documents/", sb2), i, i > 0);
    }
}
