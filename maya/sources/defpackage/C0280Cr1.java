package defpackage;

import java.util.Iterator;

/* renamed from: Cr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0280Cr1 extends DS {
    public C1631Pr1 Q;
    public Iterator R;
    public boolean S;
    public long T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C1631Pr1 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0280Cr1(C1631Pr1 c1631Pr1, CS cs) {
        super(cs);
        this.V = c1631Pr1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return C1631Pr1.d(this.V, false, this);
    }
}
