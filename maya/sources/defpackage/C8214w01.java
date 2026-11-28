package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: w01, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8214w01 extends DS {
    public Object Q;
    public Object R;
    public Object S;
    public Object T;
    public InterfaceC3872ee1 U;
    public boolean V;
    public long W;
    public /* synthetic */ Object X;
    public final /* synthetic */ MayaForegroundService Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8214w01(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.Y = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        return this.Y.A2(null, false, 0L, this);
    }
}
