package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import java.util.List;

/* renamed from: a31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2722a31 extends DS {
    public MayaForegroundService Q;
    public Context R;
    public C4911in1 S;
    public List T;
    public List U;
    public /* synthetic */ Object V;
    public final /* synthetic */ MayaForegroundService W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2722a31(MayaForegroundService mayaForegroundService, CS cs) {
        super(cs);
        this.W = mayaForegroundService;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return MayaForegroundService.j1(this.W, this);
    }
}
