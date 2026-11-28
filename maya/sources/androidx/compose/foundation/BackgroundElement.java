package androidx.compose.foundation;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC1321Ms;
import defpackage.AbstractC3830eU;
import defpackage.AbstractC4099fY1;
import defpackage.C0262Cn;
import defpackage.InterfaceC5352kY1;
import defpackage.TX2;
import defpackage.ZK;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/BackgroundElement;", "LIb1;", "LCn;", "foundation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class BackgroundElement extends AbstractC0840Ib1 {
    public final long b;
    public final AbstractC1321Ms c;
    public final float d;
    public final InterfaceC5352kY1 e;

    public BackgroundElement(long j, AbstractC4099fY1 abstractC4099fY1, float f, InterfaceC5352kY1 interfaceC5352kY1, int i) {
        j = (i & 1) != 0 ? ZK.h : j;
        abstractC4099fY1 = (i & 2) != 0 ? null : abstractC4099fY1;
        this.b = j;
        this.c = abstractC4099fY1;
        this.d = f;
        this.e = interfaceC5352kY1;
    }

    public final boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && ZK.c(this.b, backgroundElement.b) && TX2.b(this.c, backgroundElement.c) && this.d == backgroundElement.d && TX2.b(this.e, backgroundElement.e);
    }

    public final int hashCode() {
        int i = ZK.i;
        int hashCode = Long.hashCode(this.b) * 31;
        AbstractC1321Ms abstractC1321Ms = this.c;
        return this.e.hashCode() + AbstractC3830eU.g(this.d, (hashCode + (abstractC1321Ms != null ? abstractC1321Ms.hashCode() : 0)) * 31, 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, Cn] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.a0 = this.b;
        abstractC0112Bb1.b0 = this.c;
        abstractC0112Bb1.c0 = this.d;
        abstractC0112Bb1.d0 = this.e;
        abstractC0112Bb1.e0 = 9205357640488583168L;
        return abstractC0112Bb1;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C0262Cn c0262Cn = (C0262Cn) abstractC0112Bb1;
        c0262Cn.a0 = this.b;
        c0262Cn.b0 = this.c;
        c0262Cn.c0 = this.d;
        c0262Cn.d0 = this.e;
    }
}
