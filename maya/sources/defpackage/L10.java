package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class L10 extends DS {
    public M10 Q;
    public Iterator R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ M10 U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L10(M10 m10, CS cs) {
        super(cs);
        this.U = m10;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return this.U.c(0, this, null);
    }
}
