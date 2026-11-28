package defpackage;

import java.io.Serializable;

/* renamed from: fo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4164fo2 extends DS {
    public C5166jo2 Q;
    public String R;
    public Object S;
    public Object T;
    public Serializable U;
    public boolean V;
    public /* synthetic */ Object W;
    public final /* synthetic */ C5166jo2 X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4164fo2(C5166jo2 c5166jo2, CS cs) {
        super(cs);
        this.X = c5166jo2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return C5166jo2.b(this.X, null, false, this);
    }
}
