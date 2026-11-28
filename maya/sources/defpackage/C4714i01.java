package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.List;

/* renamed from: i01, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4714i01 extends DS {
    public MayaForegroundService Q;
    public String R;
    public C5251k90 S;
    public List T;
    public boolean U;
    public /* synthetic */ Object V;
    public final /* synthetic */ MayaForegroundService W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4714i01(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.W = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return MayaForegroundService.i0(this, this.W, null);
    }
}
