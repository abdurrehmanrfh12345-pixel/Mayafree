package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: Xz0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C2494Xz0 extends C5004jA0 implements OL {
    public final boolean P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        if (r1.S() == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
    
        r1 = (defpackage.JF) r6.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        if ((r1 instanceof defpackage.KF) == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        r1 = (defpackage.KF) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (r1 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        r1 = r1.Q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
    
        if (r1 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        if (r1 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0038, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        if (r1 == null) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2494Xz0(InterfaceC1974Sz0 interfaceC1974Sz0) {
        super(true);
        boolean z = true;
        a0(interfaceC1974Sz0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C5004jA0.O;
        JF jf = (JF) atomicReferenceFieldUpdater.get(this);
        KF kf = jf instanceof KF ? (KF) jf : null;
        if (kf != null) {
            C5004jA0 c5004jA0 = kf.Q;
            c5004jA0 = c5004jA0 == null ? null : c5004jA0;
        }
        z = false;
        this.P = z;
    }

    @Override // defpackage.C5004jA0
    public final boolean S() {
        return this.P;
    }

    @Override // defpackage.C5004jA0
    public final boolean T() {
        return true;
    }
}
