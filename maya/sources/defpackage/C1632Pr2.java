package defpackage;

import java.io.File;
import java.io.Serializable;

/* renamed from: Pr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1632Pr2 extends DS {
    public C2360Wr2 Q;
    public Object R;
    public File S;
    public Serializable T;
    public Throwable U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ C2360Wr2 X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1632Pr2(C2360Wr2 c2360Wr2, CS cs) {
        super(cs);
        this.X = c2360Wr2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return C2360Wr2.a(this.X, null, this);
    }
}
