package defpackage;

import java.io.Serializable;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ZP0 extends DS {
    public C5068jQ0 Q;
    public String R;
    public Object S;
    public Object T;
    public Object U;
    public Serializable V;
    public Iterator W;
    public /* synthetic */ Object X;
    public final /* synthetic */ C5068jQ0 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZP0(C5068jQ0 c5068jQ0, CS cs) {
        super(cs);
        this.Y = c5068jQ0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.c(null, null, null, this);
    }
}
