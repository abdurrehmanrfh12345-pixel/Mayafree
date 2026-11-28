package defpackage;

import android.content.Context;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

/* renamed from: Ik0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0875Ik0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ boolean S = true;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0875Ik0(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0875Ik0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0875Ik0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C1727Qp1 c1727Qp1 = C0979Jk0.g;
        if (c1727Qp1 != null) {
            boolean z = this.S;
            long longValue = ((Number) c1727Qp1.N).longValue();
            List list = (List) c1727Qp1.O;
            if (!z && System.currentTimeMillis() - longValue < 600000) {
                return list;
            }
        }
        try {
            C0979Jk0 c0979Jk0 = C0979Jk0.a;
            C0868Ii1 c0868Ii1 = (C0868Ii1) C0979Jk0.b.getValue();
            OJ1 oj1 = new OJ1();
            oj1.f("https://getmaya.online/models/guardian/manifest.json");
            JK1 f = c0868Ii1.b(oj1.a()).f();
            try {
                if (!f.c()) {
                    throw new IOException("HTTP " + f.Q);
                }
                YE1 ye1 = f.T;
                String y = ye1 != null ? ye1.y() : null;
                if (y == null) {
                    y = "";
                }
                ArrayList a = C1083Kk0.a(y);
                C0979Jk0.g = new C1727Qp1(new Long(System.currentTimeMillis()), a);
                PZ2.s(f, null);
                return a;
            } finally {
            }
        } catch (Throwable th) {
            if (th instanceof CancellationException) {
                throw th;
            }
            th.getMessage();
            C0979Jk0 c0979Jk02 = C0979Jk0.a;
            return C0979Jk0.f(this.R);
        }
    }
}
