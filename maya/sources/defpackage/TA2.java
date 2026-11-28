package defpackage;

import java.io.Serializable;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class TA2 extends DS {
    public C3256cB2 Q;
    public Object R;
    public Serializable S;
    public Iterator T;
    public int U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ C3256cB2 X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TA2(C3256cB2 c3256cB2, CS cs) {
        super(cs);
        this.X = c3256cB2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.g(null, this);
    }
}
