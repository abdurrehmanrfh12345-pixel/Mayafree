package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: Om, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1505Om extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1505Om(CS cs, Context context, String str) {
        super(2, cs);
        this.S = context;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1505Om) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1505Om c1505Om = new C1505Om(cs, this.S, this.T);
        c1505Om.R = obj;
        return c1505Om;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        byte[] bArr;
        JK1 f;
        YE1 ye1;
        LX2.c(obj);
        ConcurrentHashMap concurrentHashMap = C1609Pm.a;
        File file = new File(this.S.getCacheDir(), "avatar_posters");
        StringBuilder sb = new StringBuilder();
        String str = this.T;
        File file2 = new File(file, AbstractC6454oy.g(sb, str, ".png"));
        C4109fb a = C1609Pm.a(file2);
        if (a != null) {
            C1609Pm.a.put(str, a);
            return a;
        }
        try {
            C0868Ii1 c0868Ii1 = (C0868Ii1) C1609Pm.c.getValue();
            OJ1 oj1 = new OJ1();
            oj1.f("https://getmaya.online/avatar/_posters/" + str + ".png");
            f = c0868Ii1.b(oj1.a()).f();
            try {
            } finally {
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (f.Q == 404) {
            C1609Pm.b.add(str);
        } else if (f.c() && (ye1 = f.T) != null) {
            rk1 = ye1.d();
            PZ2.s(f, null);
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            bArr = (byte[]) rk1;
            if (bArr != null) {
                return null;
            }
            try {
                File parentFile = file2.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                File file3 = new File(file2.getParentFile(), file2.getName() + ".tmp");
                AbstractC1250Ma0.n(file3, bArr);
                file3.renameTo(file2);
            } catch (Throwable unused) {
            }
            C4109fb a2 = C1609Pm.a(file2);
            if (a2 != null) {
                C1609Pm.a.put(str, a2);
                return a2;
            }
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            if (decodeByteArray == null) {
                return null;
            }
            C4109fb c4109fb = new C4109fb(decodeByteArray);
            C1609Pm.a.put(str, c4109fb);
            return c4109fb;
        }
        rk1 = null;
        PZ2.s(f, null);
        if (rk1 instanceof RK1) {
        }
        bArr = (byte[]) rk1;
        if (bArr != null) {
        }
    }
}
