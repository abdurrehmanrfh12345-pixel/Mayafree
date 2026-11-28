package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes2.dex */
public final class GT1 extends GR1 {
    public final /* synthetic */ AtomicReferenceArray R;

    public GT1(long j, GT1 gt1, int i) {
        super(j, gt1, i);
        this.R = new AtomicReferenceArray(FT1.f);
    }

    @Override // defpackage.GR1
    public final int g() {
        return FT1.f;
    }

    @Override // defpackage.GR1
    public final void h(int i, InterfaceC5580lT interfaceC5580lT) {
        this.R.set(i, FT1.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.P + ", hashCode=" + hashCode() + ']';
    }
}
