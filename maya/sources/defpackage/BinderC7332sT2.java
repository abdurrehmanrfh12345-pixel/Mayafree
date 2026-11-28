package defpackage;

import java.util.Arrays;

/* renamed from: sT2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC7332sT2 extends AbstractBinderC3825eS2 {
    public final byte[] c;

    public BinderC7332sT2(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override // defpackage.AbstractBinderC3825eS2
    public final byte[] i() {
        return this.c;
    }
}
