package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: hn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4661hn1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4911in1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4661hn1(C4911in1 c4911in1, CS cs) {
        super(2, cs);
        this.R = c4911in1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4661hn1 c4661hn1 = (C4661hn1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4661hn1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4661hn1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C4911in1 c4911in1 = this.R;
        LX2.c(obj);
        while (true) {
            try {
                String s = c4911in1.s(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
                if (s.length() == 0) {
                    break;
                }
                c4911in1.u(s);
            } finally {
                ((AtomicBoolean) c4911in1.e).set(false);
                if (!((ConcurrentLinkedQueue) c4911in1.c).isEmpty()) {
                    c4911in1.i();
                }
            }
        }
        return C0589Fq2.a;
    }
}
