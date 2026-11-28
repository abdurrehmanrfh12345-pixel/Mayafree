package defpackage;

import android.content.Context;
import java.util.List;

/* renamed from: x21, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8473x21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8473x21(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8473x21 c8473x21 = (C8473x21) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8473x21.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8473x21(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        int[] iArr = C0723Gy0.a;
        Context context = this.R;
        if (TX2.b(context.getPackageName(), "com.getmaya.android")) {
            List<byte[]> e = C0723Gy0.e(context);
            if (!e.isEmpty()) {
                if (!e.isEmpty()) {
                    for (byte[] bArr : e) {
                        int[] iArr2 = C0723Gy0.a;
                        if (C0723Gy0.f(C0723Gy0.c(bArr)).equalsIgnoreCase((String) C0723Gy0.b.getValue())) {
                            break;
                        }
                    }
                }
                C0723Gy0.c = true;
            }
        } else {
            C0723Gy0.c = true;
        }
        int[] iArr3 = C0723Gy0.a;
        C0723Gy0.b(this.R);
        return C0589Fq2.a;
    }
}
