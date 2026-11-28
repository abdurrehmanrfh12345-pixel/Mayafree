package defpackage;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.os.Build;
import java.nio.ByteBuffer;

/* renamed from: av0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2937av0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1438Nv0 R;
    public final /* synthetic */ byte[] S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2937av0(C1438Nv0 c1438Nv0, byte[] bArr, CS cs) {
        super(2, cs);
        this.R = c1438Nv0;
        this.S = bArr;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2937av0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2937av0(this.R, this.S, cs);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [ut0, java.lang.Object] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Bitmap c;
        C9184zt0 c9184zt0;
        ImageDecoder.Source createSource;
        LX2.c(obj);
        this.R.d.getClass();
        try {
            int i = Build.VERSION.SDK_INT;
            byte[] bArr = this.S;
            if (i >= 28) {
                createSource = ImageDecoder.createSource(ByteBuffer.wrap(bArr));
                c = ImageDecoder.decodeBitmap(createSource, new Object());
            } else {
                c = C0391Dt0.c(bArr);
            }
            if (c == null) {
                return null;
            }
            try {
                byte[] d = C0391Dt0.d(c);
                if (d != null) {
                    c.getWidth();
                    c.getHeight();
                    c9184zt0 = new C9184zt0(d);
                } else {
                    c9184zt0 = null;
                }
                c.recycle();
                return c9184zt0;
            } catch (Throwable th) {
                c.recycle();
                throw th;
            }
        } catch (Throwable unused) {
            return null;
        }
    }
}
