package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: m31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5728m31 extends DS {
    public MayaForegroundService Q;
    public String R;
    public String S;
    public JS1 T;
    public Object U;
    public long V;
    public long W;
    public long X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ MayaForegroundService Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5728m31(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.Z = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        return MayaForegroundService.m1(this.Z, 0L, null, null, this);
    }
}
