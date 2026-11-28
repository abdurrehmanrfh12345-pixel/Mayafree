package defpackage;

import android.bluetooth.le.BluetoothLeScanner;

/* renamed from: Mp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1309Mp extends DS {
    public BluetoothLeScanner Q;
    public QG1 R;
    public C1413Np S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C1621Pp U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1309Mp(C1621Pp c1621Pp, CS cs) {
        super(cs);
        this.U = c1621Pp;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return this.U.f(0L, null, this);
    }
}
